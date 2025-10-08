package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class s4 extends gt4.k implements Serializable {

    /* renamed from: g */
    public final gt4.c f155741g;

    /* renamed from: h */
    public final gt4.c f155742h;

    /* renamed from: i */
    public final gt4.c f155743i;

    /* renamed from: m */
    public final gt4.c f155744m;

    /* renamed from: n */
    public final gt4.c f155745n;

    /* renamed from: o */
    public final gt4.c f155746o;

    /* renamed from: p */
    public final gt4.c f155747p;

    /* renamed from: q */
    public final gt4.c f155748q;

    /* renamed from: r */
    public final /* synthetic */ u4 f155749r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(u4 u4Var, String str, Looper looper) {
        super(str, looper);
        this.f155749r = u4Var;
        w3 w3Var = new w3(this);
        this.f155741g = w3Var;
        n4 n4Var = new n4(this);
        this.f155742h = n4Var;
        d4 d4Var = new d4(this);
        this.f155743i = d4Var;
        p4 p4Var = new p4(this);
        this.f155744m = p4Var;
        r4 r4Var = new r4(this);
        this.f155745n = r4Var;
        f4 f4Var = new f4(this);
        this.f155746o = f4Var;
        r3 r3Var = new r3(this);
        this.f155747p = r3Var;
        p3 p3Var = new p3(this);
        this.f155748q = p3Var;
        x3 x3Var = new x3(this);
        b(n4Var);
        b(w3Var);
        b(d4Var);
        b(p4Var);
        b(r4Var);
        b(f4Var);
        b(r3Var);
        b(p3Var);
        b(x3Var);
        m(x3Var);
    }

    public static void r(s4 s4Var, String str) {
        SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("showToast", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        ((rd5.t0) rd5.t0.f344539d).B(new n3(s4Var, str));
        SnsMethodCalculate.markEndTimeMs("showToast", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
    }

    public static void s(s4 s4Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$3700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("showGroceryDownloadDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        ((rd5.t0) rd5.t0.f344539d).B(new m3(s4Var, i16));
        SnsMethodCalculate.markEndTimeMs("showGroceryDownloadDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        SnsMethodCalculate.markEndTimeMs("access$3700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
    }

    public static String t(s4 s4Var, int i16, double d16) {
        SnsMethodCalculate.markStartTimeMs("access$4100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("updateDialogText", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        u4 u4Var = s4Var.f155749r;
        String str = u4.T(u4Var).f315123z1;
        Context context = u4Var.f155306d;
        String string = i16 != 0 ? i16 != 1 ? "" : com.tencent.mm.sdk.platformtools.x8.K0(str) ? context.getString(R.string.j65) : context.getString(R.string.j66, str) : com.tencent.mm.sdk.platformtools.x8.K0(str) ? context.getString(R.string.j5z) : d16 > 0.0d ? context.getString(R.string.j61, str, String.format("%.1f", Double.valueOf(d16))) : context.getString(R.string.j60, str);
        SnsMethodCalculate.markEndTimeMs("updateDialogText", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        SnsMethodCalculate.markEndTimeMs("access$4100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        return string;
    }

    public static void u(s4 s4Var, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("access$4200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        s4Var.getClass();
        SnsMethodCalculate.markStartTimeMs("groceryDownloadReport", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        u4 u4Var = s4Var.f155749r;
        pw3.b0.e(u4.Z(u4Var), u4.a0(u4Var), i17, 15, u4.b0(u4Var), u4.c0(u4Var), 1);
        SnsMethodCalculate.markEndTimeMs("groceryDownloadReport", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
        SnsMethodCalculate.markEndTimeMs("access$4200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine");
    }
}
