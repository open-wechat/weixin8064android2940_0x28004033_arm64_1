package ke;

import com.tencent.skyline.SkylineRuntime;

/* loaded from: classes8.dex */
public final class t1 implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f288694d;

    public t1(z1 z1Var) {
        this.f288694d = z1Var;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "";
    }

    @Override // java.lang.Runnable
    public void run() {
        z1 z1Var = this.f288694d;
        SkylineRuntime skylineRuntime = z1Var.f288747e;
        if (skylineRuntime != null) {
            if (skylineRuntime != null) {
                skylineRuntime.destroyWindow(z1Var.f288746d);
            } else {
                kotlin.jvm.internal.o.o("mSkylineRuntime");
                throw null;
            }
        }
    }
}
