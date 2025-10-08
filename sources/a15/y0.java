package a15;

import android.app.Activity;
import android.view.WindowManager;

/* loaded from: classes6.dex */
public final class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f676d;

    /* renamed from: e */
    public final /* synthetic */ Activity f677e;

    /* renamed from: f */
    public final /* synthetic */ WindowManager f678f;

    public y0(a1 a1Var, Activity activity, WindowManager windowManager) {
        this.f676d = a1Var;
        this.f677e = activity;
        this.f678f = windowManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f676d.da(this.f677e, this.f678f);
    }
}
