package x61;

import android.app.Activity;
import android.view.WindowManager;

/* loaded from: classes8.dex */
public class u0 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WindowManager.LayoutParams f420986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f420987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f420988f;

    public u0(v0 v0Var, WindowManager.LayoutParams layoutParams, Activity activity) {
        this.f420988f = v0Var;
        this.f420986d = layoutParams;
        this.f420987e = activity;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(com.tencent.mm.plugin.appbrand.w0 w0Var) {
        float f16 = this.f420988f.f420992g.f420994g;
        WindowManager.LayoutParams layoutParams = this.f420986d;
        layoutParams.screenBrightness = f16;
        Activity activity = this.f420987e;
        if (activity == null || activity.isFinishing() || activity.getWindow() == null) {
            return;
        }
        activity.getWindow().setAttributes(layoutParams);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        float f16 = this.f420988f.f420992g.f420995h;
        WindowManager.LayoutParams layoutParams = this.f420986d;
        layoutParams.screenBrightness = f16;
        Activity activity = this.f420987e;
        if (activity == null || activity.isFinishing() || activity.getWindow() == null) {
            return;
        }
        activity.getWindow().setAttributes(layoutParams);
    }
}
