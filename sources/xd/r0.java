package xd;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x0 f422568d;

    public r0(x0 x0Var) {
        this.f422568d = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f422568d) {
            x0 x0Var = this.f422568d;
            if (x0Var.f422592h != null) {
                m2.j("Luggage.WcWssNativeInstallHelper", "destroyTask destroyWcWssBinding mContextId:%s", x0Var.f422585a);
                this.f422568d.f422592h.destoryWcwss();
                this.f422568d.f422592h = null;
            } else {
                m2.e("Luggage.WcWssNativeInstallHelper", "destroyTask mWcwssNative is null", null);
            }
        }
    }
}
