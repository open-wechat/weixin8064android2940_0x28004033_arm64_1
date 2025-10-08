package a15;

import android.app.Activity;
import android.view.WindowManager;

/* loaded from: classes6.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f682e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WindowManager f683f;

    public z0(a1 a1Var, Activity activity, WindowManager windowManager) {
        this.f681d = a1Var;
        this.f682e = activity;
        this.f683f = windowManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f681d.da(this.f682e, this.f683f);
    }
}
