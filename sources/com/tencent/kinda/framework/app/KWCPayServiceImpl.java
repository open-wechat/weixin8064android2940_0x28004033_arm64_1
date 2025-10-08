package com.tencent.kinda.framework.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.FreezeBalanceMsg;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KWCPayService;
import com.tencent.kinda.gen.NoticeItem;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.kinda.gen.VoidITransmitKvDataNoticeItemCallback;
import com.tencent.kinda.gen.VoidStringCallback;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.WalletEndResultEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.wallet_core.id_verify.a;
import com.tencent.mm.plugin.wallet_core.id_verify.r;
import com.tencent.mm.plugin.wallet_core.ui.WalletPwdConfirmUI;
import com.tencent.mm.plugin.walletlock.model.k;
import com.tencent.mm.plugin.walletlock.model.l$$a;
import com.tencent.mm.plugin.walletlock.model.l$$b;
import com.tencent.mm.pluginsdk.wallet.WalletJsapiData;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import com.tencent.mm.wallet_core.g;
import com.tencent.mm.wallet_core.h;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.h10;
import iw1.d0;
import java.util.HashMap;
import java.util.Iterator;
import jf4.e0;
import mq4.i;
import mq4.p;
import mq4.z;
import oq4.l;
import oy1.e;
import pb0.a3;
import rf4.a1;
import rf4.u1;
import rf4.v1;
import rf4.x1;
import rg0.j1;
import wq4.fl4;
import wq4.ss6;
import wq4.ts6;

/* loaded from: classes10.dex */
public class KWCPayServiceImpl implements KWCPayService {
    private static final int REQUEST_CODE_FOR_WALLET_LOCK = 1001;
    private int mEntryScene;
    private int mPayChannel;
    private int mPayReceiptScene;
    private int mPayScene;
    private String mUseCaseUrl;
    private final String TAG = "MicroMsg.KWCPayServiceImpl";
    private VoidITransmitKvDataCallback mQuitCallback = null;
    private VoidITransmitKvDataNoticeItemCallback mBannerCallback = null;
    private IListener<WalletEndResultEvent> mWalletEndResultEventIListener = new IListener<WalletEndResultEvent>(b0.f50648d) { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.1
        public AnonymousClass1(y yVar) {
            super(yVar);
            this.__eventId = -443741397;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(WalletEndResultEvent walletEndResultEvent) {
            KWCPayServiceImpl.this.mWalletEndResultEventIListener.dead();
            if (KWCPayServiceImpl.this.mQuitCallback == null) {
                return false;
            }
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            if (walletEndResultEvent.f52294g.f212776a == -1) {
                iTransmitKvDataCreate.putBool("result", true);
            } else {
                iTransmitKvDataCreate.putBool("result", false);
            }
            KWCPayServiceImpl.this.mQuitCallback.call(iTransmitKvDataCreate);
            return false;
        }
    };

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$1 */
    public class AnonymousClass1 extends IListener<WalletEndResultEvent> {
        public AnonymousClass1(y yVar) {
            super(yVar);
            this.__eventId = -443741397;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(WalletEndResultEvent walletEndResultEvent) {
            KWCPayServiceImpl.this.mWalletEndResultEventIListener.dead();
            if (KWCPayServiceImpl.this.mQuitCallback == null) {
                return false;
            }
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            if (walletEndResultEvent.f52294g.f212776a == -1) {
                iTransmitKvDataCreate.putBool("result", true);
            } else {
                iTransmitKvDataCreate.putBool("result", false);
            }
            KWCPayServiceImpl.this.mQuitCallback.call(iTransmitKvDataCreate);
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$10 */
    public class AnonymousClass10 implements Runnable {
        final /* synthetic */ WalletGetBulletinEvent val$bannerEvent;

        public AnonymousClass10(WalletGetBulletinEvent walletGetBulletinEvent) {
            walletGetBulletinEvent = walletGetBulletinEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KWCPayServiceImpl.this.mBannerCallback != null && !x8.K0(walletGetBulletinEvent.f52297h.f213115a)) {
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                NoticeItem noticeItem = new NoticeItem();
                if (walletGetBulletinEvent.f52297h.f213119e != null) {
                    iTransmitKvDataCreate.putInt("type", 2);
                    fl4 fl4Var = walletGetBulletinEvent.f52297h.f213119e;
                    noticeItem.mIsShowNotice = fl4Var.f399148d;
                    noticeItem.mWording = fl4Var.f399149e;
                    noticeItem.mJumpUrl = fl4Var.f399151g;
                    noticeItem.mLeftIcon = fl4Var.f399150f;
                    noticeItem.mNoticeId = fl4Var.f399152h;
                }
                iTransmitKvDataCreate.putString("content", walletGetBulletinEvent.f52297h.f213116b);
                iTransmitKvDataCreate.putString("url", walletGetBulletinEvent.f52297h.f213117c);
                KWCPayServiceImpl.this.mBannerCallback.call(iTransmitKvDataCreate, noticeItem);
            }
            KWCPayServiceImpl.this.mBannerCallback = null;
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$2 */
    public class AnonymousClass2 implements u0 {
        final /* synthetic */ VoidITransmitKvDataCallback val$callback;

        public AnonymousClass2(VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
            voidITransmitKvDataCallback = voidITransmitKvDataCallback;
        }

        @Override // com.tencent.mm.modelbase.u0
        public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
            String strV;
            String strV2;
            String strV3;
            m2.j("MicroMsg.KWCPayServiceImpl", "bindQueryNewEndListener onSceneEnd", null);
            if (!(n1Var instanceof e0)) {
                m2.j("MicroMsg.KWCPayServiceImpl", "scene is not NetSceneTenpayQueryBoundBankcard", null);
                return;
            }
            j1.i();
            j1.n().f345592b.s(385, this);
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.KWCPayServiceImpl", "getCardListAndUsrVerifiedInfoImpl: getBoundCardList success", null);
                e0 e0Var = (e0) n1Var;
                strV = e0Var.B;
                strV2 = e0Var.f279683z;
                strV3 = e0Var.A;
            } else {
                j1.i();
                strV = j1.u().d().v(y2.USERINFO_BINDQUERYNEW_TRUE_NAME_STRING, "");
                j1.i();
                strV2 = j1.u().d().v(y2.USERINFO_BINDQUERYNEW_CRE_NAME_STRING, "");
                j1.i();
                strV3 = j1.u().d().v(y2.USERINFO_BINDQUERYNEW_CRE_TYPE_STRING, "");
            }
            ts6 ts6Var = new ts6();
            ts6Var.f411015d = strV;
            ss6 ss6Var = new ss6();
            ts6Var.f411016e = ss6Var;
            ss6Var.f410150e = strV2;
            ss6Var.f410149d = strV3;
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            byte[] byteArrayOrNull = ts6Var.toByteArrayOrNull();
            if (byteArrayOrNull == null) {
                iTransmitKvDataCreate.putBinary("userInfo", new byte[0]);
            } else {
                iTransmitKvDataCreate.putBinary("userInfo", byteArrayOrNull);
            }
            voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$3 */
    public class AnonymousClass3 implements r {
        public AnonymousClass3() {
        }

        @Override // com.tencent.mm.plugin.wallet_core.id_verify.r
        public void run(Activity activity) {
            if (activity instanceof WalletPwdConfirmUI) {
                if (KWCPayServiceImpl.this.mUseCaseUrl.equalsIgnoreCase("receipt")) {
                    KWCPayServiceImpl kWCPayServiceImpl = KWCPayServiceImpl.this;
                    z.j(activity, kWCPayServiceImpl.getCollectReportScene(kWCPayServiceImpl.mEntryScene));
                } else if (KWCPayServiceImpl.this.mUseCaseUrl.equalsIgnoreCase("reward")) {
                    l.h(activity, "collect", ".reward.ui.QrRewardMainUI");
                }
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$4 */
    public class AnonymousClass4 implements i {
        public AnonymousClass4() {
        }

        @Override // mq4.i
        public void onKindaBusinessCallback(Intent intent) {
            if (KWCPayServiceImpl.this.mQuitCallback == null) {
                return;
            }
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putBool("result", intent.getBooleanExtra("result", false));
            KWCPayServiceImpl.this.mQuitCallback.call(iTransmitKvDataCreate);
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$5 */
    public class AnonymousClass5 implements v9 {
        public AnonymousClass5() {
        }

        @Override // com.tencent.mm.ui.qc
        public void mmOnActivityResult(int i16, int i17, Intent intent) {
            if (i16 != 1001 || KWCPayServiceImpl.this.mQuitCallback == null) {
                return;
            }
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putBool("result", i17 == -1);
            KWCPayServiceImpl.this.mQuitCallback.call(iTransmitKvDataCreate);
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$6 */
    public class AnonymousClass6 implements UseCaseCallback {
        public AnonymousClass6() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$7 */
    public class AnonymousClass7 implements UseCaseCallback {
        public AnonymousClass7() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$8 */
    public class AnonymousClass8 implements UseCaseCallback {
        public AnonymousClass8() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KWCPayServiceImpl$9 */
    public class AnonymousClass9 implements g {
        public AnonymousClass9() {
        }

        @Override // com.tencent.mm.wallet_core.g
        public Intent onProcessEnd(int i16, Bundle bundle) {
            return null;
        }
    }

    private WalletJsapiData createJsapiData(ITransmitKvData iTransmitKvData) {
        HashMap map = new HashMap();
        Iterator<String> it = iTransmitKvData.allKeys().iterator();
        while (it.hasNext()) {
            String next = it.next();
            map.put(next, iTransmitKvData.getString(next));
        }
        return new WalletJsapiData(map);
    }

    private void doRealnameSceneProgress(Context context, int i16) {
        MMActivity mMActivity = (MMActivity) context;
        mMActivity.getIntent().putExtra("process_id", a.class.hashCode());
        Bundle bundle = new Bundle();
        bundle.putString("realname_verify_process_jump_activity", "kinda");
        bundle.putString("realname_verify_process_jump_plugin", "offline");
        bundle.putInt("real_name_verify_mode", 0);
        bundle.putInt("entry_scene", 8);
        bundle.putBoolean("process_finish_stay_orgpage", false);
        bundle.putBoolean("is_from_new_cashier", true);
        bundle.putString("start_activity_class", mMActivity.getClass().getName());
        bundle.putInt("realname_verify_process_from_scene", i16);
        com.tencent.mm.wallet_core.a.j(mMActivity, a.class, bundle, null);
        h hVarG = com.tencent.mm.wallet_core.a.g(mMActivity);
        if (!(hVarG instanceof a)) {
            m2.e("WCPayService", "Fail to get correct wallet process in KWCPayServiceImpl, expect RealNameVerifyProcess got %s", hVarG.getClass().getName());
        } else {
            ((a) hVarG).f169305n = new r() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.3
                public AnonymousClass3() {
                }

                @Override // com.tencent.mm.plugin.wallet_core.id_verify.r
                public void run(Activity activity) {
                    if (activity instanceof WalletPwdConfirmUI) {
                        if (KWCPayServiceImpl.this.mUseCaseUrl.equalsIgnoreCase("receipt")) {
                            KWCPayServiceImpl kWCPayServiceImpl = KWCPayServiceImpl.this;
                            z.j(activity, kWCPayServiceImpl.getCollectReportScene(kWCPayServiceImpl.mEntryScene));
                        } else if (KWCPayServiceImpl.this.mUseCaseUrl.equalsIgnoreCase("reward")) {
                            l.h(activity, "collect", ".reward.ui.QrRewardMainUI");
                        }
                    }
                }
            };
        }
    }

    public int getCollectReportScene(int i16) {
        if (i16 == 2) {
            return 1;
        }
        if (i16 == 1) {
            return 2;
        }
        if (i16 == 8) {
            return 4;
        }
        return i16 == 4 ? 6 : 1;
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public void checkWalletLockOpenStatusImpl(VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public void clearFreezeBalanceMsg() {
        m2.j("WCPayService", "clearFreezeBalanceMsg", null);
        a1.c("");
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public void getBannerInfoImpl(int i16, VoidITransmitKvDataNoticeItemCallback voidITransmitKvDataNoticeItemCallback) {
        this.mBannerCallback = voidITransmitKvDataNoticeItemCallback;
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        String string = Integer.toString(i16);
        h10 h10Var = walletGetBulletinEvent.f52296g;
        h10Var.f212979a = string;
        h10Var.f212980b = new Runnable() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.10
            final /* synthetic */ WalletGetBulletinEvent val$bannerEvent;

            public AnonymousClass10(WalletGetBulletinEvent walletGetBulletinEvent2) {
                walletGetBulletinEvent = walletGetBulletinEvent2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (KWCPayServiceImpl.this.mBannerCallback != null && !x8.K0(walletGetBulletinEvent.f52297h.f213115a)) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    NoticeItem noticeItem = new NoticeItem();
                    if (walletGetBulletinEvent.f52297h.f213119e != null) {
                        iTransmitKvDataCreate.putInt("type", 2);
                        fl4 fl4Var = walletGetBulletinEvent.f52297h.f213119e;
                        noticeItem.mIsShowNotice = fl4Var.f399148d;
                        noticeItem.mWording = fl4Var.f399149e;
                        noticeItem.mJumpUrl = fl4Var.f399151g;
                        noticeItem.mLeftIcon = fl4Var.f399150f;
                        noticeItem.mNoticeId = fl4Var.f399152h;
                    }
                    iTransmitKvDataCreate.putString("content", walletGetBulletinEvent.f52297h.f213116b);
                    iTransmitKvDataCreate.putString("url", walletGetBulletinEvent.f52297h.f213117c);
                    KWCPayServiceImpl.this.mBannerCallback.call(iTransmitKvDataCreate, noticeItem);
                }
                KWCPayServiceImpl.this.mBannerCallback = null;
            }
        };
        walletGetBulletinEvent2.e();
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public void getCardListAndUsrVerifiedInfoImpl(VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        AnonymousClass2 anonymousClass2 = new u0() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.2
            final /* synthetic */ VoidITransmitKvDataCallback val$callback;

            public AnonymousClass2(VoidITransmitKvDataCallback voidITransmitKvDataCallback2) {
                voidITransmitKvDataCallback = voidITransmitKvDataCallback2;
            }

            @Override // com.tencent.mm.modelbase.u0
            public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
                String strV;
                String strV2;
                String strV3;
                m2.j("MicroMsg.KWCPayServiceImpl", "bindQueryNewEndListener onSceneEnd", null);
                if (!(n1Var instanceof e0)) {
                    m2.j("MicroMsg.KWCPayServiceImpl", "scene is not NetSceneTenpayQueryBoundBankcard", null);
                    return;
                }
                j1.i();
                j1.n().f345592b.s(385, this);
                if (i16 == 0 && i17 == 0) {
                    m2.j("MicroMsg.KWCPayServiceImpl", "getCardListAndUsrVerifiedInfoImpl: getBoundCardList success", null);
                    e0 e0Var = (e0) n1Var;
                    strV = e0Var.B;
                    strV2 = e0Var.f279683z;
                    strV3 = e0Var.A;
                } else {
                    j1.i();
                    strV = j1.u().d().v(y2.USERINFO_BINDQUERYNEW_TRUE_NAME_STRING, "");
                    j1.i();
                    strV2 = j1.u().d().v(y2.USERINFO_BINDQUERYNEW_CRE_NAME_STRING, "");
                    j1.i();
                    strV3 = j1.u().d().v(y2.USERINFO_BINDQUERYNEW_CRE_TYPE_STRING, "");
                }
                ts6 ts6Var = new ts6();
                ts6Var.f411015d = strV;
                ss6 ss6Var = new ss6();
                ts6Var.f411016e = ss6Var;
                ss6Var.f410150e = strV2;
                ss6Var.f410149d = strV3;
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                byte[] byteArrayOrNull = ts6Var.toByteArrayOrNull();
                if (byteArrayOrNull == null) {
                    iTransmitKvDataCreate.putBinary("userInfo", new byte[0]);
                } else {
                    iTransmitKvDataCreate.putBinary("userInfo", byteArrayOrNull);
                }
                voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            }
        };
        j1.i();
        j1.n().f345592b.a(385, anonymousClass2);
        e0 e0Var = new e0(null, 1);
        j1.i();
        j1.n().f345592b.g(e0Var);
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public String getFiltedTruthName(String str) {
        return r1.i0(str);
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public FreezeBalanceMsg getFreezeBalanceMsg() {
        a1 a1VarA = a1.a();
        if (a1VarA == null) {
            return new FreezeBalanceMsg();
        }
        return new FreezeBalanceMsg(a1VarA.f344970a, x8.L(a1VarA.f344971b, -16777216), a1VarA.f344972c, x8.L(a1VarA.f344973d, -1), a1VarA.f344974e, a1VarA.f344975f, a1VarA.f344976g);
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public boolean isBalanceMasked() {
        return ((a3) n0.c(a3.class)).Ka().x0().field_wallet_entrance_balance_switch_state == 1;
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public boolean isNeedWalletLock() {
        long j16;
        com.tencent.mm.plugin.walletlock.model.l lVar = com.tencent.mm.plugin.walletlock.model.l.instance;
        if (((e) ((iw1.e0) n0.c(iw1.e0.class))).Na(d0.clicfg_android_wallet_lock_kinda_config, true)) {
            boolean zIsUseCaseAlive = ((p) n0.c(p.class)).isUseCaseAlive("touchLockUseCase");
            boolean zIsUseCaseAlive2 = ((p) n0.c(p.class)).isUseCaseAlive("patternLockUseCase");
            if (zIsUseCaseAlive || zIsUseCaseAlive2) {
                m2.j("MicroMsg.WalletLockManager", "wallet lock kinda exist,ignore repeat check", null);
            } else {
                m2.j("MicroMsg.WalletLockManager", "current wallet lock type: %d", Integer.valueOf(lVar.f171339f));
                int i16 = lVar.f171339f;
                if (i16 == 2) {
                    j16 = wg4.a.f391910a;
                } else if (i16 == 1) {
                    j16 = yg4.i.f436637a;
                }
                long jElapsedRealtime = (SystemClock.elapsedRealtime() - j16) / 1000;
                m2.j("MicroMsg.WalletLockManager", "lastVerifyOkTime: %d, elapsedRealTime: %d, pastTime: %d, PREVENT_INPUT_PWD_SECONDS: %d", Long.valueOf(j16), Long.valueOf(SystemClock.elapsedRealtime()), Long.valueOf(jElapsedRealtime), Integer.valueOf(k.a()));
                if (j16 == -1 || jElapsedRealtime >= k.a()) {
                    m2.j("MicroMsg.WalletLockManager", "indicates needs verify.", null);
                    return true;
                }
                m2.j("MicroMsg.WalletLockManager", "indicates need not verify.", null);
            }
        } else {
            m2.j("MicroMsg.WalletLockManager", "wallet lock kinda not enable", null);
        }
        return false;
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public boolean isSetWalletLock() {
        return ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().f();
    }

    public boolean isWCPayRegUser() {
        return ((a3) n0.c(a3.class)).Ma().w();
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public void openHongbaoSelectExclusiveMemberPageImpl(String str, VoidStringCallback voidStringCallback) {
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public void openTransferToPhoneLiteapp() {
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public void setBalanceMasked(boolean z16) {
        m2.j("MicroMsg.KWCPayServiceImpl", "set balance masked:%b", Boolean.valueOf(z16));
        v1 v1VarX0 = ((a3) n0.c(a3.class)).Ka().x0();
        v1VarX0.field_wallet_entrance_balance_switch_state = z16 ? 1 : 0;
        ((a3) n0.c(a3.class)).Ka().insert(v1VarX0);
        x1 x1VarMa = ((a3) n0.c(a3.class)).Ma();
        x1VarMa.getClass();
        x1VarMa.f345171i = new u1(v1VarX0.field_switchConfig, v1VarX0.field_wallet_entrance_balance_switch_state);
    }

    @Override // com.tencent.kinda.gen.KWCPayService
    public void startUseCaseImpl(String str, ITransmitKvData iTransmitKvData, VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        m2.j("MicroMsg.KWCPayServiceImpl", "startUseCaseImpl,url\uff1a%s", str);
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (topOrUIPageFragmentActivity == null) {
            m2.e("MicroMsg.KWCPayServiceImpl", "activity == null", null);
            return;
        }
        this.mUseCaseUrl = str;
        this.mQuitCallback = voidITransmitKvDataCallback;
        this.mPayScene = iTransmitKvData.getInt("payScene");
        this.mPayChannel = iTransmitKvData.getInt("payChannel");
        this.mEntryScene = iTransmitKvData.getInt("entry_scene");
        this.mPayReceiptScene = iTransmitKvData.getInt("pay_receipt_scene");
        if (str.equalsIgnoreCase("receipt")) {
            if (isWCPayRegUser()) {
                z.j(topOrUIPageFragmentActivity, getCollectReportScene(this.mEntryScene));
                return;
            } else {
                doRealnameSceneProgress(topOrUIPageFragmentActivity, 5);
                return;
            }
        }
        if (str.equalsIgnoreCase("reward")) {
            if (isWCPayRegUser()) {
                l.h(topOrUIPageFragmentActivity, "collect", ".reward.ui.QrRewardMainUI");
                return;
            } else {
                doRealnameSceneProgress(topOrUIPageFragmentActivity, 6);
                return;
            }
        }
        if (str.equalsIgnoreCase("groupaa")) {
            Intent intent = new Intent();
            int i16 = this.mPayReceiptScene;
            if (i16 == 1) {
                intent.putExtra("enter_scene", 2);
            } else if (i16 == 2) {
                intent.putExtra("enter_scene", 4);
            }
            l.j(topOrUIPageFragmentActivity, "aa", ".ui.AAEntranceUI", intent, null);
            return;
        }
        if (str.equalsIgnoreCase("faceHongBao")) {
            l.h(topOrUIPageFragmentActivity, "luckymoney", ".f2f.ui.LuckyMoneyF2FQRCodeUI");
            return;
        }
        if (str.equalsIgnoreCase("transferBank")) {
            l.h(topOrUIPageFragmentActivity, "remittance", ".bankcard.ui.BankRemitBankcardInputUI");
            return;
        }
        if (str.equalsIgnoreCase("transferMobile") || str.equalsIgnoreCase("transferMix")) {
            l.h(topOrUIPageFragmentActivity, "remittance", ".mobile.ui.BankMobileRemittanceChooseUI");
            return;
        }
        if (str.equalsIgnoreCase("walletLock")) {
            Intent intent2 = new Intent();
            int i17 = iTransmitKvData.getInt("walletLock:entryScene");
            if (i17 != 0) {
                intent2.putExtra("wallet_lock_jsapi_scene", i17);
            }
            intent2.putExtra("key_wallet_lock_setting_scene", 2);
            if (((sg4.i) ((tg4.k) n0.c(tg4.k.class))).da()) {
                ((p) n0.c(p.class)).startWalletLockSettingUseCase(topOrUIPageFragmentActivity, intent2, new i() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.4
                    public AnonymousClass4() {
                    }

                    @Override // mq4.i
                    public void onKindaBusinessCallback(Intent intent3) {
                        if (KWCPayServiceImpl.this.mQuitCallback == null) {
                            return;
                        }
                        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                        iTransmitKvDataCreate.putBool("result", intent3.getBooleanExtra("result", false));
                        KWCPayServiceImpl.this.mQuitCallback.call(iTransmitKvDataCreate);
                    }
                });
                return;
            }
            if (topOrUIPageFragmentActivity instanceof MMActivity) {
                ((MMActivity) topOrUIPageFragmentActivity).mmSetOnActivityResultCallback(new v9() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.5
                    public AnonymousClass5() {
                    }

                    @Override // com.tencent.mm.ui.qc
                    public void mmOnActivityResult(int i162, int i172, Intent intent3) {
                        if (i162 != 1001 || KWCPayServiceImpl.this.mQuitCallback == null) {
                            return;
                        }
                        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                        iTransmitKvDataCreate.putBool("result", i172 == -1);
                        KWCPayServiceImpl.this.mQuitCallback.call(iTransmitKvDataCreate);
                    }
                });
            }
            ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().a(topOrUIPageFragmentActivity, intent2, 1001);
            return;
        }
        if (str.equalsIgnoreCase("paySecurity")) {
            Intent intent3 = new Intent();
            if (8 == this.mPayScene) {
                intent3.putExtra("wallet_lock_jsapi_scene", 2);
            }
            l.j(topOrUIPageFragmentActivity, "wallet", ".pwd.ui.WalletSecuritySettingUI", intent3, null);
            return;
        }
        if (str.equalsIgnoreCase("pureBindCard")) {
            WalletJsapiData walletJsapiDataCreateJsapiData = createJsapiData(iTransmitKvData);
            Intent intent4 = new Intent();
            intent4.putExtra("appId", walletJsapiDataCreateJsapiData.f181669d);
            intent4.putExtra("timeStamp", walletJsapiDataCreateJsapiData.f181673h);
            intent4.putExtra("nonceStr", walletJsapiDataCreateJsapiData.f181672g);
            intent4.putExtra("packageExt", walletJsapiDataCreateJsapiData.f181674i);
            intent4.putExtra("signtype", walletJsapiDataCreateJsapiData.f181671f);
            intent4.putExtra("paySignature", walletJsapiDataCreateJsapiData.f181678p);
            intent4.putExtra("url", walletJsapiDataCreateJsapiData.f181680r);
            intent4.putExtra("key_req_bind_scene", 4);
            intent4.putExtra("pay_channel", walletJsapiDataCreateJsapiData.f181684v);
            intent4.putExtra("from_kinda", true);
            intent4.putExtra("is_select_payment", walletJsapiDataCreateJsapiData.S);
            l.o(topOrUIPageFragmentActivity, "wallet", ".bind.ui.WalletBindUI", intent4, 0, false);
            this.mWalletEndResultEventIListener.alive();
            return;
        }
        if (str.equalsIgnoreCase("verifyPassword")) {
            WalletJsapiData walletJsapiDataCreateJsapiData2 = createJsapiData(iTransmitKvData);
            Intent intent5 = new Intent();
            intent5.putExtra("appId", walletJsapiDataCreateJsapiData2.f181669d);
            intent5.putExtra("timeStamp", walletJsapiDataCreateJsapiData2.f181673h);
            intent5.putExtra("nonceStr", walletJsapiDataCreateJsapiData2.f181672g);
            intent5.putExtra("packageExt", walletJsapiDataCreateJsapiData2.f181674i);
            intent5.putExtra("signtype", walletJsapiDataCreateJsapiData2.f181671f);
            intent5.putExtra("paySignature", walletJsapiDataCreateJsapiData2.f181678p);
            intent5.putExtra("url", walletJsapiDataCreateJsapiData2.f181680r);
            intent5.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
            intent5.putExtra("from_kinda", true);
            l.o(topOrUIPageFragmentActivity, "wallet_core", ".ui.WalletCheckPwdUI", intent5, 0, false);
            this.mWalletEndResultEventIListener.alive();
            return;
        }
        if (str.equalsIgnoreCase("balanceEntryUseCase")) {
            if (((p) n0.c(p.class)).startWalletBalanceEntryUseCase(topOrUIPageFragmentActivity)) {
                return;
            }
            l.m(topOrUIPageFragmentActivity, "wallet", ".balance.ui.WalletBalanceManagerUI", 65281);
            return;
        }
        if (str.equalsIgnoreCase("lqt") || str.equalsIgnoreCase("lqtDetailUseCase")) {
            if (((p) n0.c(p.class)).startLqtDetailUseCaseWithBalanceInMMProcess(topOrUIPageFragmentActivity, iTransmitKvData.getLong("lqtWalletBalance"))) {
                return;
            }
            l.n(topOrUIPageFragmentActivity, "wallet", ".balance.ui.lqt.WalletLqtDetailUI", null, 65286);
            return;
        }
        if (str.equalsIgnoreCase("bankCard")) {
            ((p) n0.c(p.class)).startUseCase("bankCard", ITransmitKvData.create(), new UseCaseCallback() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.6
                public AnonymousClass6() {
                }

                @Override // com.tencent.kinda.gen.UseCaseCallback
                public void call(ITransmitKvData iTransmitKvData2) {
                }
            });
            return;
        }
        if (str.equalsIgnoreCase("HoneyPayPayerUseCase")) {
            if (!dy2.h.g()) {
                l.n(topOrUIPageFragmentActivity, "honey_pay", ".ui.HoneyPayMainUI", new Intent(), 65283);
                return;
            } else {
                ((p) n0.c(p.class)).startUseCase("HoneyPayPayerUseCase", ITransmitKvData.create(), new UseCaseCallback() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.7
                    public AnonymousClass7() {
                    }

                    @Override // com.tencent.kinda.gen.UseCaseCallback
                    public void call(ITransmitKvData iTransmitKvData2) {
                    }
                });
                return;
            }
        }
        if (str.equalsIgnoreCase("paySettingsUseCase")) {
            iTransmitKvData.putString("modifyPwd.sessionId", j1.b().j() + "_" + r1.D());
            iTransmitKvData.putBool("resetPwd.bResetPwdFromPayManage", true);
            iTransmitKvData.putInt("resetPwd.realnameScene", 0);
            iTransmitKvData.putInt("resetPwd.payScene", 0);
            ((p) n0.c(p.class)).startUseCase("paySettingsUseCase", iTransmitKvData, new UseCaseCallback() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.8
                public AnonymousClass8() {
                }

                @Override // com.tencent.kinda.gen.UseCaseCallback
                public void call(ITransmitKvData iTransmitKvData2) {
                }
            });
            return;
        }
        if (str.equalsIgnoreCase("realname")) {
            Bundle bundle = new Bundle();
            bundle.putInt("real_name_verify_mode", 0);
            bundle.putInt("entry_scene", 0);
            com.tencent.mm.wallet_core.a.j(topOrUIPageFragmentActivity, a.class, bundle, new g() { // from class: com.tencent.kinda.framework.app.KWCPayServiceImpl.9
                public AnonymousClass9() {
                }

                @Override // com.tencent.mm.wallet_core.g
                public Intent onProcessEnd(int i162, Bundle bundle2) {
                    return null;
                }
            });
            return;
        }
        if (str.equalsIgnoreCase("walletLockVerify")) {
            com.tencent.mm.plugin.walletlock.model.l lVar = com.tencent.mm.plugin.walletlock.model.l.instance;
            Intent intent6 = new Intent();
            intent6.putExtra("need_block_back", true);
            int i18 = lVar.f171339f;
            if (i18 == 2) {
                ((p) n0.c(p.class)).startTouchLockUseCase(intent6, false, new l$$a());
            } else if (i18 == 1) {
                ((p) n0.c(p.class)).startPatternLockUseCase(intent6, false, new l$$b());
            }
        }
    }
}
