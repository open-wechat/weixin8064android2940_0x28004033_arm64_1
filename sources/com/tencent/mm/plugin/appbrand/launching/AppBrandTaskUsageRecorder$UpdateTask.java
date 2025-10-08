package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.Objects;
import wq4.q37;
import wq4.u20;
import wq4.wz6;
import wq4.y17;

/* loaded from: classes8.dex */
final class AppBrandTaskUsageRecorder$UpdateTask extends MainProcessTask {
    public static final Parcelable.Creator<AppBrandTaskUsageRecorder$UpdateTask> CREATOR = new m2();

    /* renamed from: f, reason: collision with root package name */
    public AppBrandTaskUsageRecorder$LaunchCheckParams f79529f;

    public AppBrandTaskUsageRecorder$UpdateTask(AppBrandTaskUsageRecorder$LaunchCheckParams appBrandTaskUsageRecorder$LaunchCheckParams) {
        this.f79529f = appBrandTaskUsageRecorder$LaunchCheckParams;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f79529f = (AppBrandTaskUsageRecorder$LaunchCheckParams) parcel.readParcelable(AppBrandTaskUsageRecorder$LaunchCheckParams.class.getClassLoader());
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        String str;
        ta1.e eVarA;
        if (!rg0.j1.b().f345558p || rg0.m.s()) {
            return;
        }
        Objects.requireNonNull(this.f79529f);
        AppBrandLaunchReferrer appBrandLaunchReferrer = this.f79529f.f79520d.D;
        q37 q37VarB = e91.n.b(appBrandLaunchReferrer);
        y17 y17VarA = e91.n.a(appBrandLaunchReferrer);
        wz6 wz6Var = new wz6();
        AppBrandTaskUsageRecorder$LaunchCheckParams appBrandTaskUsageRecorder$LaunchCheckParams = this.f79529f;
        AppBrandInitConfigWC appBrandInitConfigWC = appBrandTaskUsageRecorder$LaunchCheckParams.f79520d;
        wz6Var.f413870d = appBrandInitConfigWC.f72851g;
        wz6Var.f413871e = appBrandTaskUsageRecorder$LaunchCheckParams.f79522f;
        AppBrandStatObject appBrandStatObject = appBrandTaskUsageRecorder$LaunchCheckParams.f79521e;
        int i16 = appBrandStatObject.f82713f;
        wz6Var.f413872f = i16;
        wz6Var.f413873g = appBrandInitConfigWC.f72853i;
        wz6Var.f413874h = 1;
        wz6Var.f413875i = appBrandStatObject.f82711d;
        String str2 = null;
        if (1173 == i16 && (str = appBrandInitConfigWC.S) != null && (eVarA = ta1.e.f362807h.a(str)) != null) {
            str2 = eVarA.f362808d;
        }
        String str3 = str2;
        u20 u20Var = new u20();
        AppBrandTaskUsageRecorder$LaunchCheckParams appBrandTaskUsageRecorder$LaunchCheckParams2 = this.f79529f;
        u20Var.f411237d = appBrandTaskUsageRecorder$LaunchCheckParams2.f79521e.f82713f;
        appBrandTaskUsageRecorder$LaunchCheckParams2.f79520d.M1.a(u20Var);
        if (this.f79529f.f79528o) {
            u20Var.f411239f = 1;
        } else {
            u20Var.f411239f = 102;
        }
        AppBrandTaskUsageRecorder$LaunchCheckParams appBrandTaskUsageRecorder$LaunchCheckParams3 = this.f79529f;
        String str4 = appBrandTaskUsageRecorder$LaunchCheckParams3.f79520d.f72848d;
        String str5 = appBrandTaskUsageRecorder$LaunchCheckParams3.f79523g;
        int i17 = appBrandTaskUsageRecorder$LaunchCheckParams3.f79525i.i();
        AppBrandTaskUsageRecorder$LaunchCheckParams appBrandTaskUsageRecorder$LaunchCheckParams4 = this.f79529f;
        QualitySession qualitySession = appBrandTaskUsageRecorder$LaunchCheckParams4.f79524h;
        AppBrandInitConfigWC appBrandInitConfigWC2 = appBrandTaskUsageRecorder$LaunchCheckParams4.f79520d;
        f65.d.f226143b.a(new e91.e(new e91.d(str4, false, wz6Var, q37VarB, y17VarA, str5, i17, qualitySession, "", appBrandInitConfigWC2.f72867f2, str3, u20Var, appBrandInitConfigWC2.C1, appBrandTaskUsageRecorder$LaunchCheckParams4.f79527n, appBrandTaskUsageRecorder$LaunchCheckParams4.f79521e.f82714g, k21.t.c(appBrandInitConfigWC2), false)));
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(this.f79529f.f79520d.f72851g)) {
            AppBrandTaskUsageRecorder$LaunchCheckParams appBrandTaskUsageRecorder$LaunchCheckParams5 = this.f79529f;
            AppBrandInitConfigWC appBrandInitConfigWC3 = appBrandTaskUsageRecorder$LaunchCheckParams5.f79520d;
            new x4(appBrandInitConfigWC3, appBrandTaskUsageRecorder$LaunchCheckParams5.f79521e.f82713f, appBrandTaskUsageRecorder$LaunchCheckParams5.f79525i, new n7(appBrandTaskUsageRecorder$LaunchCheckParams5.f79526m, appBrandInitConfigWC3.f72848d)).a();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f79529f, i16);
    }

    public AppBrandTaskUsageRecorder$UpdateTask(Parcel parcel) {
        q(parcel);
    }
}
