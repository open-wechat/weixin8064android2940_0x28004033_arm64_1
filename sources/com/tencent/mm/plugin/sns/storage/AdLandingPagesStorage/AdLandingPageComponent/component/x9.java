package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x9 {

    /* renamed from: e */
    public static final j9 f156101e = new j9(null);

    /* renamed from: f */
    public static final kotlinx.coroutines.q0 f156102f;

    /* renamed from: a */
    public final y6 f156103a;

    /* renamed from: b */
    public final nx3.f0 f156104b;

    /* renamed from: c */
    public kotlinx.coroutines.x0 f156105c;

    /* renamed from: d */
    public String f156106d;

    static {
        int i16 = kotlinx.coroutines.q0.J0;
        f156102f = new w9(kotlinx.coroutines.p0.f293213d);
    }

    public x9(y6 adLandingPageQRCodeBtnComp, nx3.f0 f0Var) {
        kotlin.jvm.internal.o.g(adLandingPageQRCodeBtnComp, "adLandingPageQRCodeBtnComp");
        this.f156103a = adLandingPageQRCodeBtnComp;
        this.f156104b = f0Var;
        this.f156106d = "";
    }

    public static final void a(x9 x9Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        SnsMethodCalculate.markStartTimeMs("access$dismissDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
        x9Var.getClass();
        SnsMethodCalculate.markStartTimeMs("dismissDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
        if (r3Var != null) {
            try {
                if (r3Var.isShowing()) {
                    r3Var.dismiss();
                }
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("dismissDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
        SnsMethodCalculate.markEndTimeMs("access$dismissDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.x9 r21, java.lang.String r22, nx3.f0 r23, nx3.n0 r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.x9.b(com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.x9, java.lang.String, nx3.f0, nx3.n0, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(Context context, nx3.n0 n0Var, String str, pw3.a0 a0Var) {
        y6 y6Var = this.f156103a;
        SnsMethodCalculate.markStartTimeMs("requestQR", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
        nx3.f0 f0Var = this.f156104b;
        if (a0Var == null || f0Var == null || n0Var == null || context == null) {
            StringBuilder sb6 = new StringBuilder("requestQR failed! ");
            sb6.append(a0Var == null);
            sb6.append(' ');
            sb6.append(f0Var == null);
            sb6.append(' ');
            sb6.append(n0Var == null);
            sb6.append(' ');
            sb6.append(context == null);
            sb6.append(' ');
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingQRCodeBtnCompDelegate", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("requestQR", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
            return;
        }
        try {
            String str2 = this.f156106d;
            if (wk5.n0.K(str2)) {
                String str3 = f0Var.f315144s1;
                if (str3 == null) {
                    str3 = "";
                }
                str2 = str3;
            }
            y6Var.f155650t.b("qrUrl", str2);
            y6Var.N();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingQRCodeBtnCompDelegate", "requestQR() clickReport err!" + th6, null);
        }
        if (this.f156105c == null) {
            this.f156105c = kotlinx.coroutines.y0.b();
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.x0 x0Var = this.f156105c;
        if (x0Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a.plus(f156102f), null, new q9(h0Var, context, this, n0Var, str, a0Var, null), 2, null)).N(new r9(this, h0Var));
        }
        SnsMethodCalculate.markEndTimeMs("requestQR", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate");
    }
}
