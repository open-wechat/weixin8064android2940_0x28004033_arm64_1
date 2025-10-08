package com.tencent.mm.plugin.wallet_index.model;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;
import com.tencent.mm.autogen.events.PayAuthNativeEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.j0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.b;
import com.tencent.mm.wallet_core.model.n1;
import com.tencent.mm.wallet_core.tenpay.model.q;
import dl.r10;
import eg4.r;
import eg4.s;
import eg4.u;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.regex.Pattern;
import mq4.p;
import oq4.l;
import q20.k;
import rg0.j1;
import tw4.e1;

/* loaded from: classes9.dex */
public class WalletGetA8KeyRedirectListener extends IListener<WalletPayResultEvent> implements u0 {

    /* renamed from: i */
    public static final String f171018i = "http://" + w9.a(R.string.fyc) + "?";

    /* renamed from: m */
    public static final String f171019m = "http://" + w9.a(R.string.fyb) + "?";

    /* renamed from: d */
    public int f171020d;

    /* renamed from: e */
    public int f171021e;

    /* renamed from: f */
    public GetA8KeyRedirectEvent f171022f;

    /* renamed from: g */
    public Queue f171023g;

    /* renamed from: h */
    public long f171024h;

    public WalletGetA8KeyRedirectListener() {
        super(b0.f50648d);
        this.f171021e = 0;
        this.__eventId = 520089918;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        boolean z16;
        WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
        n1.f200594a = System.currentTimeMillis();
        boolean z17 = false;
        if (walletPayResultEvent != null) {
            r10 r10Var = walletPayResultEvent.f52306g;
            if (r10Var.f213971c == -1) {
                Intent intent = new Intent();
                intent.addFlags(67108864);
                Intent intent2 = r10Var.f213969a;
                if (intent2 == null || intent2.getIntExtra("pay_channel", 0) != 13) {
                    l.u(a3.f181960a, ".ui.LauncherUI", intent, null);
                } else {
                    m2.j("MicroMsg.WalletGetA8KeyRedirectListener", "channel is MMPAY_CHANNEL_SCAN_QRCODE_IMAGE_CHANNEL \uff0creturn org page", null);
                }
                z16 = true;
            } else {
                z16 = false;
            }
            if (r10Var.f213973e) {
                Queue queue = this.f171023g;
                if (queue != null && ((LinkedList) queue).size() > 0) {
                    PayAuthNativeEvent payAuthNativeEvent = (PayAuthNativeEvent) ((LinkedList) this.f171023g).poll();
                    m2.j("MicroMsg.WalletGetA8KeyRedirectListener", "One PayAuthNativeEvent has been consumed, and the size of mKindaAuthNativeEventQueue is " + ((LinkedList) this.f171023g).size(), null);
                    int i16 = r10Var.f213971c;
                    if (i16 == 0) {
                        payAuthNativeEvent.f51957h.f212726a = 1;
                    } else if (i16 == 3) {
                        payAuthNativeEvent.f51957h.f212726a = 2;
                    }
                    x3.h(new u(this, payAuthNativeEvent));
                    z17 = true;
                } else if (this.f171023g != null) {
                    m2.e("MicroMsg.WalletGetA8KeyRedirectListener", "The state of mKindaAuthNativeEventQueue is error! it's empty!", null);
                } else {
                    m2.e("MicroMsg.WalletGetA8KeyRedirectListener", "The state of mKindaAuthNativeEventQueue is error! it is null!", null);
                }
            } else {
                z17 = z16;
            }
        }
        m2.f("MicroMsg.WalletGetA8KeyRedirectListener", "mismatched event", null);
        Queue queue2 = this.f171023g;
        if (queue2 != null) {
            if (!z17 || ((LinkedList) queue2).size() > 0) {
                m2.j("MicroMsg.WalletGetA8KeyRedirectListener", "event isn't consumed, isDealEvent: " + z17 + ", and mKindaAuthNativeEventQueue.size(): " + ((LinkedList) this.f171023g).size(), null);
            } else {
                dead();
                m2.j("MicroMsg.WalletGetA8KeyRedirectListener", "event is finish and consumed", null);
            }
        }
        return z17;
    }

    public final void d(int i16, int i17, long j16) {
        int i18 = this.f171020d == 1 ? 163 : 132;
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(i18);
        iDKey.SetValue(1L);
        iDKey.SetKey(26);
        arrayList.add(iDKey);
        if (i16 != 0 || i17 != 0) {
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(i18);
            iDKey2.SetValue(1L);
            IDKey iDKey3 = new IDKey();
            iDKey3.SetID(i18);
            iDKey3.SetValue(1L);
            iDKey2.SetKey(8);
            if (i17 < 0) {
                iDKey3.SetKey(9);
            } else if (i17 > 0) {
                iDKey3.SetKey(10);
            }
        }
        if (this.f171020d == 4 && j16 > 0) {
            IDKey iDKey4 = new IDKey();
            iDKey4.SetID(i18);
            iDKey4.SetValue(1L);
            IDKey iDKey5 = new IDKey();
            iDKey5.SetID(i18);
            iDKey5.SetValue(1L);
            IDKey iDKey6 = new IDKey();
            iDKey6.SetID(i18);
            iDKey6.SetValue((int) j16);
            iDKey4.SetKey(0);
            if (j16 <= 1000) {
                iDKey5.SetKey(1);
                iDKey6.SetKey(4);
            } else if (j16 > 1000 && j16 <= 3000) {
                iDKey5.SetKey(2);
                iDKey6.SetKey(5);
            } else if (j16 > 3000) {
                iDKey5.SetKey(3);
                iDKey6.SetKey(6);
            }
            arrayList.add(iDKey4);
            arrayList.add(iDKey5);
            arrayList.add(iDKey6);
        }
        g0.INSTANCE.j(arrayList, true, false);
    }

    public final void e(String str, int i16) {
        PayInfo payInfo = new PayInfo();
        payInfo.f181649e = this.f171020d;
        String strReplace = null;
        String string = null;
        for (String str2 : str.replace(f171019m, "").split("&")) {
            if (str2.startsWith("errcode=")) {
                strReplace = str2.replace("errcode=", "");
            } else if (str2.startsWith("errmsg=")) {
                string = str2.replace("errmsg=", "");
            } else if (str2.startsWith("reqkey=")) {
                payInfo.f181654m = str2.replace("reqkey=", "");
            } else if (str2.startsWith("uuid=")) {
                payInfo.f181655n = str2.replace("uuid=", "");
            } else if (str2.startsWith("appid=")) {
                payInfo.f181656o = str2.replace("appid=", "");
            } else if (str2.startsWith("appsource=")) {
                payInfo.f181657p = str2.replace("appsource=", "");
            } else if (str2.startsWith("productid=")) {
                payInfo.f181660s = str2.replace("productid=", "");
            }
        }
        payInfo.f181651g = i16;
        if ("0".equals(strReplace)) {
            b.a().getClass();
            ((p) n0.c(p.class)).startWxpayQueryCashierPay(payInfo.f181654m, payInfo.f181649e, payInfo.f181651g);
            GetA8KeyRedirectEvent getA8KeyRedirectEvent = this.f171022f;
            Runnable runnable = getA8KeyRedirectEvent.f181874d;
            if (runnable != null) {
                getA8KeyRedirectEvent.f51722h.f212600a = 1;
                runnable.run();
            }
        } else {
            if (x8.K0(string)) {
                string = ((Context) this.f171022f.f51721g.f212491c.get()).getString(R.string.l0g);
            }
            e1.s((Context) this.f171022f.f51721g.f212491c.get(), string, "", new s(this));
        }
        if (TextUtils.isEmpty(strReplace) || !Pattern.compile("[0-9]*").matcher(strReplace).matches()) {
            return;
        }
        d(0, Integer.valueOf(strReplace).intValue(), 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof k)) {
            if (!(n1Var instanceof q)) {
                m2.j("MicroMsg.WalletGetA8KeyRedirectListener", "other scene", null);
                return;
            }
            j1.i();
            j1.n().f345592b.s(385, this);
            if (i16 != 0 || i17 != 0) {
                throw null;
            }
            ((q) n1Var).getClass();
            if (!"0".equals(null)) {
                throw null;
            }
            throw null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f171024h;
        g0.INSTANCE.c(11170, 233, 0, Long.valueOf(jCurrentTimeMillis), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(w4.i(a3.f181960a)), "");
        d(i16, i17, jCurrentTimeMillis);
        j1.i();
        j1.n().f345592b.s(233, this);
        if (i16 == 0 && i17 == 0) {
            e(((j0) ((k) n1Var)).S(), this.f171021e);
            return;
        }
        if (x8.K0(str)) {
            str = ((Context) this.f171022f.f51721g.f212491c.get()).getString(R.string.l0g);
        }
        e1.s((Context) this.f171022f.f51721g.f212491c.get(), str, "", new r(this));
    }
}
