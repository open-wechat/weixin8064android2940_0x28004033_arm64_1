package com.tencent.mm.plugin.appbrand.launching;

import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AccountScopedMainProcessTask;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class AppBrandPreInitTask extends AccountScopedMainProcessTask {
    public static final Parcelable.Creator<AppBrandPreInitTask> CREATOR = new n0();

    /* renamed from: f */
    public final transient o0 f79491f;

    /* renamed from: g */
    public final transient Context f79492g;

    /* renamed from: h */
    public ActivityStarterIpcDelegate f79493h;

    /* renamed from: i */
    public String f79494i;

    /* renamed from: m */
    public LaunchParcel f79495m;

    /* renamed from: n */
    public boolean f79496n;

    /* renamed from: o */
    public boolean f79497o;

    /* renamed from: p */
    public boolean f79498p;

    /* renamed from: q */
    public AppBrandInitConfigWC f79499q;

    /* renamed from: r */
    public boolean f79500r;

    /* renamed from: s */
    public boolean f79501s;

    /* renamed from: t */
    public boolean f79502t;

    public /* synthetic */ AppBrandPreInitTask(Parcel parcel, k0 k0Var) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AccountScopedMainProcessTask
    public void A() {
        super.z();
        this.f79501s = true;
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AccountScopedMainProcessTask
    public void B() {
        com.tencent.luggage.sdk.processes.s sVarC;
        final boolean[] zArr = {true};
        final String[] strArr = {null};
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask$$a
            @Override // java.lang.Runnable
            public final void run() {
                AppBrandPreInitTask appBrandPreInitTask = this.f79503d;
                LaunchParcel launchParcel = appBrandPreInitTask.f79495m;
                String str = launchParcel.f80016e;
                Objects.requireNonNull(str);
                boolean[] zArr2 = zArr;
                String strF = com.tencent.mm.plugin.appbrand.report.quality.s.f(launchParcel, str, zArr2[0]);
                String[] strArr2 = strArr;
                strArr2[0] = strF;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreInitTask", "runInAccountScope for appId:%s, preferUseCached:%b, forceCreateNewInstance:%b, forceUseBackup:%b, <reportOpen> newInstance:%b, instanceId:%s", appBrandPreInitTask.f79495m.f80016e, Boolean.valueOf(appBrandPreInitTask.f79498p), Boolean.valueOf(appBrandPreInitTask.f79497o), Boolean.valueOf(appBrandPreInitTask.f79496n), Boolean.valueOf(zArr2[0]), strArr2[0]);
                com.tencent.mm.plugin.appbrand.report.y2.f83335a.d(appBrandPreInitTask.f79495m, strArr2[0]);
                if (com.tencent.mm.plugin.appbrand.report.quality.u1.a()) {
                    com.tencent.mm.plugin.appbrand.report.quality.u1.f83278a.g(appBrandPreInitTask.f79495m.f80016e, strArr2[0]);
                    com.tencent.mm.plugin.appbrand.keylogger.w.j(KSProcessWeAppLaunch.class, appBrandPreInitTask.f79495m.f80016e);
                    com.tencent.mm.plugin.appbrand.keylogger.w.a(KSProcessWeAppLaunch.class, appBrandPreInitTask.f79495m.f80016e, String.format("Network:%s", com.tencent.mm.sdk.platformtools.w4.l(com.tencent.mm.sdk.platformtools.a3.f181960a)));
                }
            }
        };
        LaunchParcel launchParcel = this.f79495m;
        String str = launchParcel.f80016e;
        int i16 = launchParcel.f80018g;
        l0 l0Var = new l0(this, zArr, i16, strArr, runnable, str);
        if (!TextUtils.isEmpty(str) && (sVarC = com.tencent.mm.plugin.appbrand.task.s0.B().c(str, i16)) != null) {
            AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) sVarC.f29203d;
            if (appBrandInitConfigWC.f72851g == i16 && this.f79498p && !this.f79497o) {
                zArr[0] = false;
                strArr[0] = sVarC.f29207h;
                runnable.run();
                if (i16 != 2 || g5.f79741a.c()) {
                    l0Var.b(appBrandInitConfigWC, this.f79495m.f80024o, 1);
                    return;
                } else {
                    new w0(this.f79495m, strArr[0], this.f79496n, l0Var).run();
                    return;
                }
            }
        }
        zArr[0] = true;
        runnable.run();
        new w0(this.f79495m, strArr[0], this.f79496n, l0Var).run();
    }

    public AppBrandPreInitTask C(boolean z16) {
        this.f79497o = z16;
        return this;
    }

    public AppBrandPreInitTask D(boolean z16) {
        this.f79498p = z16;
        return this;
    }

    public void E() {
        LaunchParcel launchParcel = this.f79495m;
        if (launchParcel.f80030r <= 0) {
            launchParcel.d();
        }
        d();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f79494i = parcel.readString();
        this.f79495m = (LaunchParcel) parcel.readParcelable(LaunchParcel.class.getClassLoader());
        this.f79496n = parcel.readByte() > 0;
        this.f79497o = parcel.readByte() > 0;
        this.f79498p = parcel.readByte() > 0;
        this.f79499q = (AppBrandInitConfigWC) parcel.readParcelable(AppBrandInitConfigWC.class.getClassLoader());
        this.f79493h = (ActivityStarterIpcDelegate) parcel.readParcelable(ActivityStarterIpcDelegate.class.getClassLoader());
        this.f79500r = parcel.readByte() != 0;
        this.f79501s = parcel.readByte() > 0;
        this.f79502t = parcel.readByte() > 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16;
        try {
            boolean z17 = this.f79501s;
            Context context = this.f79492g;
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPreInitTask", "runInClientProcess for %s, account expired, context:%s", this.f79495m, context);
                if (context instanceof Activity) {
                    com.tencent.mm.plugin.appbrand.ui.l8.f84617a.a((Activity) context);
                }
                if (z16) {
                    return;
                } else {
                    return;
                }
            }
            o0 o0Var = this.f79491f;
            if (o0Var != null) {
                if (this.f79500r) {
                    com.tencent.mm.plugin.appbrand.launching.teenmode.l.f80344a.b(context, this.f79499q, new k0(this));
                } else {
                    o0Var.a(this.f79499q, this.f79495m.f80024o);
                }
            }
            if (this.f79500r) {
                return;
            }
            r();
        } finally {
            if (!this.f79500r) {
                r();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f79494i);
        parcel.writeParcelable(this.f79495m, i16);
        parcel.writeByte(this.f79496n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f79497o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f79498p ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f79499q, i16);
        parcel.writeParcelable(this.f79493h, i16);
        parcel.writeByte(this.f79500r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f79501s ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f79502t ? (byte) 1 : (byte) 0);
    }

    public AppBrandPreInitTask(Context context, LaunchParcel launchParcel, o0 o0Var) {
        this(context, launchParcel, false, o0Var);
    }

    public AppBrandPreInitTask(Context context, LaunchParcel launchParcel, boolean z16, o0 o0Var) {
        this.f79492g = context;
        this.f79494i = com.tencent.mm.app.z.f51272c;
        this.f79495m = launchParcel;
        this.f79496n = z16;
        this.f79497o = false;
        this.f79491f = o0Var;
        Activity activityA = mt4.a.a(context);
        if (activityA != null) {
            this.f79493h = new ActivityStarterIpcDelegate(activityA);
        } else {
            this.f79493h = null;
        }
        this.f79495m.f80038x = this.f79493h;
    }

    private AppBrandPreInitTask(Parcel parcel) {
        q(parcel);
    }
}
