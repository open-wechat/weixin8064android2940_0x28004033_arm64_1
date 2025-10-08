package bk1;

import android.os.Looper;
import com.tencent.mm.autogen.events.AppMsgRelatedInfoUpdateEvent;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import rg0.j1;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f16586a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static r4 f16587b;

    public final void a(String url, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        if (b(url)) {
            return;
        }
        m2.j("MicroMsg.BizPayLogic", "appMsgPaySuccess url=" + url + ", itemShowType=" + i16, null);
        p1 p1Var = p1.f89025a;
        p1.f89033i.getClass();
        String strK = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.k(url);
        r4 r4Var = (r4) p1.f89028d.d(strK);
        if (r4Var != null) {
            r4Var.R(strK);
            r4Var.R(com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.d(url));
        }
        e(url, true);
        p1.b(url, i16, 90, "", new Object[0]);
        AppMsgRelatedInfoUpdateEvent appMsgRelatedInfoUpdateEvent = new AppMsgRelatedInfoUpdateEvent();
        appMsgRelatedInfoUpdateEvent.f51335g.getClass();
        appMsgRelatedInfoUpdateEvent.b(Looper.getMainLooper());
    }

    public final boolean b(String str) {
        return str != null && d().n(z.f16660a.b(str), 0) == 1;
    }

    public final void c(Map values) {
        kotlin.jvm.internal.o.g(values, "values");
        String str = (String) values.get(".sysmsg.MMBizPaySubscribePayNotify.AppmsgUrl");
        int iO = x8.O((String) values.get(".sysmsg.MMBizPaySubscribePayNotify.ItemShowType"), -1);
        m2.j("MicroMsg.BizPayLogic", "onPaySuccessNotify url=" + str + ", itemShowType=" + iO, null);
        if (str == null || iO <= -1) {
            return;
        }
        a(str, iO);
    }

    public final r4 d() {
        r4 r4Var = f16587b;
        if (r4Var != null) {
            kotlin.jvm.internal.o.e(r4Var, "null cannot be cast to non-null type com.tencent.mm.sdk.platformtools.MultiProcessMMKV");
            return r4Var;
        }
        r4 r4VarI = r4.I("appMsgPay_" + (a3.q() ? j1.b().h() : rg0.m.i()), 2, null);
        f16587b = r4VarI;
        kotlin.jvm.internal.o.e(r4VarI, "null cannot be cast to non-null type com.tencent.mm.sdk.platformtools.MultiProcessMMKV");
        return r4VarI;
    }

    public final void e(String url, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        String strB = z.f16660a.b(url);
        if (z16) {
            d().x(strB, 1);
        } else {
            d().remove(strB);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(java.lang.CharSequence r11, com.tencent.mm.ui.widget.MMNeat7extView r12, boolean r13, java.lang.String r14, int r15) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bk1.a.f(java.lang.CharSequence, com.tencent.mm.ui.widget.MMNeat7extView, boolean, java.lang.String, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(java.lang.String r9, com.tencent.mm.ui.widget.MMNeat7extView r10, rn0.q0 r11, int r12) throws java.lang.Exception {
        /*
            r8 = this;
            java.lang.String r0 = "text"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "titleTv"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r11, r0)
            int r0 = r11.f347516o
            if (r0 != 0) goto L1b
            int r0 = r11.I
            r1 = 1
            if (r0 != r1) goto L1b
            goto L1c
        L1b:
            r1 = 0
        L1c:
            java.lang.String r6 = r11.f347509e
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r1
            r7 = r12
            r2.f(r3, r4, r5, r6, r7)
            r9 = 2131298491(0x7f0908bb, float:1.8214957E38)
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r1)
            r10.setTag(r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bk1.a.g(java.lang.String, com.tencent.mm.ui.widget.MMNeat7extView, rn0.q0, int):void");
    }
}
