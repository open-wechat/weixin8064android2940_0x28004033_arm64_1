package com.tencent.kinda.framework.module.impl;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KindaWalletMixManager;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oq4.l;
import wq4.hq;
import wq4.st6;

/* loaded from: classes10.dex */
public class KindaWalletMixManagerImpl implements KindaWalletMixManager {
    private static final String TAG = "KindaWalletMixManagerImpl";
    private VoidCallback mCancelCallback;
    private VoidITransmitKvDataCallback mSuccessCallback;
    private IListener<WalletPayResultEvent> mWalletPayResultEventIListener = new IListener<WalletPayResultEvent>(b0.f50648d) { // from class: com.tencent.kinda.framework.module.impl.KindaWalletMixManagerImpl.1
        {
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(WalletPayResultEvent walletPayResultEvent) {
            int i16 = walletPayResultEvent.f52306g.f213971c;
            if (i16 == 0) {
                if (KindaWalletMixManagerImpl.this.mCancelCallback != null) {
                    KindaWalletMixManagerImpl.this.mWalletPayResultEventIListener.dead();
                    KindaWalletMixManagerImpl.this.mCancelCallback.call();
                }
            } else if (i16 == -1 && KindaWalletMixManagerImpl.this.mSuccessCallback != null) {
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                Intent intent = walletPayResultEvent.f52306g.f213969a;
                if (intent != null) {
                    iTransmitKvDataCreate.putBool("is_jsapi_close_page", "1".equals(intent.getStringExtra("is_jsapi_close_page")));
                }
                KindaWalletMixManagerImpl.this.mWalletPayResultEventIListener.dead();
                KindaWalletMixManagerImpl.this.mSuccessCallback.call(iTransmitKvDataCreate);
            }
            KindaWalletMixManagerImpl.this.mWalletPayResultEventIListener.dead();
            return false;
        }
    };

    private st6 genWalletMixSpGenPrePayRespFromUrl(String str, ITransmitKvData iTransmitKvData) {
        if (TextUtils.isEmpty(str) || iTransmitKvData == null) {
            return null;
        }
        st6 st6Var = new st6();
        st6Var.f410161d = str;
        st6Var.f410163f = false;
        st6Var.f410164g = "";
        st6Var.f410162e = null;
        if (iTransmitKvData.getBool("hasCallbackRetryConf")) {
            hq hqVar = new hq();
            st6Var.f410162e = hqVar;
            hqVar.f400957e = iTransmitKvData.getInt("maxCount");
            st6Var.f410162e.f400956d = iTransmitKvData.getInt("intevalTime");
            st6Var.f410162e.f400958f = iTransmitKvData.getString("defaultWording");
        }
        return st6Var;
    }

    @Override // com.tencent.kinda.gen.KindaWalletMixManager
    public void startWalletMixUseCaseImpl(String str, ITransmitKvData iTransmitKvData, VoidITransmitKvDataCallback voidITransmitKvDataCallback, VoidCallback voidCallback, VoidCallback voidCallback2) throws ClassNotFoundException {
        st6 st6VarGenWalletMixSpGenPrePayRespFromUrl = genWalletMixSpGenPrePayRespFromUrl(str, iTransmitKvData);
        if (st6VarGenWalletMixSpGenPrePayRespFromUrl != null && !x8.K0(st6VarGenWalletMixSpGenPrePayRespFromUrl.f410161d)) {
            Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
            if (topOrUIPageFragmentActivity == null) {
                m2.e(TAG, "KindaWalletMixManagerImpl startWalletMixUseCaseImpl() KindaContext.getTopOrUIPageFragmentActivity() return null!", null);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("prepayId", iTransmitKvData.getString("prepayId"));
            intent.putExtra("is_jsapi_offline_pay", false);
            intent.putExtra("pay_gate_url", st6VarGenWalletMixSpGenPrePayRespFromUrl.f410161d);
            intent.putExtra("need_dialog", st6VarGenWalletMixSpGenPrePayRespFromUrl.f410163f);
            intent.putExtra("dialog_text", st6VarGenWalletMixSpGenPrePayRespFromUrl.f410164g);
            intent.putExtra("max_count", st6VarGenWalletMixSpGenPrePayRespFromUrl.f410162e.f400957e);
            intent.putExtra("inteval_time", st6VarGenWalletMixSpGenPrePayRespFromUrl.f410162e.f400956d);
            intent.putExtra("default_wording", st6VarGenWalletMixSpGenPrePayRespFromUrl.f410162e.f400958f);
            l.k(topOrUIPageFragmentActivity, "wallet_core", ".ui.WalletMixOrderInfoUI", intent, true);
        }
        this.mSuccessCallback = voidITransmitKvDataCallback;
        this.mCancelCallback = voidCallback;
        this.mWalletPayResultEventIListener.alive();
    }
}
