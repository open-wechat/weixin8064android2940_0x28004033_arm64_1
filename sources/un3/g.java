package un3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import go3.p;
import jc0.i;
import kotlin.jvm.internal.o;
import oh5.h;
import rg0.j1;
import wk5.i0;

/* loaded from: classes7.dex */
public final class g implements a {

    /* renamed from: a, reason: collision with root package name */
    public static final g f374425a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f374426b = h.a(f.f374424d);

    @Override // un3.a
    public void a(e request, oe0.a aVar) {
        int i16;
        o.g(request, "request");
        m2.j("MicroMsg.ScanPayCodeOcrReportReporter", "reportOcrForPayCode", null);
        if (aVar == null) {
            return;
        }
        String str = request.f374419c;
        String str2 = str == null ? "" : str;
        String MERCHANT_PAY_PREFIX = p.f254983J;
        o.f(MERCHANT_PAY_PREFIX, "MERCHANT_PAY_PREFIX");
        if (i0.w(str2, MERCHANT_PAY_PREFIX, false) || i0.w(str2, "https://payapp.wechatpay.cn/sjt/qr/", false)) {
            i16 = 1;
        } else if (i0.w(str2, "wxhb://f2f", false)) {
            i16 = 2;
        } else if (i0.w(str2, "wxp://f2f", false)) {
            i16 = 5;
        } else if (i0.w(str2, "weixin://wxpay/bizpayurl", false)) {
            i16 = 4;
        } else if (i0.w(str2, "m", false) || i0.w(str2, "n", false)) {
            i16 = 3;
        } else {
            String F2F_PAY_MATERIAL_PREFIX = p.I;
            o.f(F2F_PAY_MATERIAL_PREFIX, "F2F_PAY_MATERIAL_PREFIX");
            i16 = (i0.w(str2, F2F_PAY_MATERIAL_PREFIX, false) || i0.w(str2, "https://payapp.wechatpay.cn/qr/", false)) ? 6 : -1;
        }
        int i17 = i16;
        if (i17 < 0) {
            m2.s("MicroMsg.ScanPayCodeOcrReportReporter", "reportOcrForPayCode pay code type not support", null);
            return;
        }
        i iVar = (i) n0.c(i.class);
        if (str == null) {
            str = "";
        }
        int i18 = aVar.f318873b;
        float f16 = aVar.f318876e;
        String strValueOf = String.valueOf(f16);
        int i19 = aVar.f318875d;
        String strValueOf2 = String.valueOf(f16);
        String str3 = aVar.f318872a;
        ((hc0.i) iVar).getClass();
        m2.j("WcPayReportFeatureService", "onScanPaymentCodeOcrReport, qrCodeType: %d, url: %s, color: %d, colorScore: %s, cls: %d, clsScore: %s", Integer.valueOf(i17), str, Integer.valueOf(i18), strValueOf, Integer.valueOf(i19), strValueOf2);
        j1.d().g(new ic0.a(i17, str, i18, strValueOf, i19, strValueOf2, str3));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008c  */
    @Override // un3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(un3.e r6) {
        /*
            r5 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.o.g(r6, r0)
            oh5.g r0 = un3.g.f374426b
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 != 0) goto L17
            return r1
        L17:
            com.tencent.qbar.ScanIdentifyReportInfo r0 = r6.f374423g
            if (r0 != 0) goto L1c
            return r1
        L1c:
            r0 = 1
            java.lang.String r2 = r6.f374419c
            if (r2 == 0) goto L2a
            int r3 = r2.length()
            if (r3 != 0) goto L28
            goto L2a
        L28:
            r3 = r1
            goto L2b
        L2a:
            r3 = r0
        L2b:
            if (r3 == 0) goto L2e
            return r1
        L2e:
            java.lang.String r3 = go3.p.f254983J
            java.lang.String r4 = "MERCHANT_PAY_PREFIX"
            kotlin.jvm.internal.o.f(r3, r4)
            boolean r3 = wk5.i0.w(r2, r3, r1)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "https://payapp.wechatpay.cn/sjt/qr/"
            boolean r3 = wk5.i0.w(r2, r3, r1)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "wxhb://f2f"
            boolean r3 = wk5.i0.w(r2, r3, r1)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "wxp://f2f"
            boolean r3 = wk5.i0.w(r2, r3, r1)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "weixin://wxpay/bizpayurl"
            boolean r3 = wk5.i0.w(r2, r3, r1)
            if (r3 != 0) goto L8c
            r3 = 22
            int r4 = r6.f374420d
            if (r4 != r3) goto L74
            java.lang.String r3 = "m"
            boolean r3 = wk5.i0.w(r2, r3, r1)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "n"
            boolean r3 = wk5.i0.w(r2, r3, r1)
            if (r3 != 0) goto L8c
        L74:
            java.lang.String r3 = go3.p.I
            java.lang.String r4 = "F2F_PAY_MATERIAL_PREFIX"
            kotlin.jvm.internal.o.f(r3, r4)
            boolean r3 = wk5.i0.w(r2, r3, r1)
            if (r3 != 0) goto L8c
            java.lang.String r3 = "https://payapp.wechatpay.cn/qr/"
            boolean r2 = wk5.i0.w(r2, r3, r1)
            if (r2 == 0) goto L8a
            goto L8c
        L8a:
            r2 = r1
            goto L8d
        L8c:
            r2 = r0
        L8d:
            if (r2 != 0) goto L90
            return r1
        L90:
            int r6 = r6.f374421e
            if (r6 == 0) goto L9c
            if (r6 == r0) goto L9c
            r2 = 4
            if (r6 != r2) goto L9a
            goto L9c
        L9a:
            r6 = r1
            goto L9d
        L9c:
            r6 = r0
        L9d:
            if (r6 != 0) goto La0
            return r1
        La0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: un3.g.b(un3.e):boolean");
    }

    @Override // un3.a
    public String name() {
        return "ScanPayCodeOcrReportReporter";
    }
}
