package s3;

import android.os.Bundle;

/* loaded from: classes11.dex */
public class h0 extends r0 {

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f351582b;

    public h0(j0 j0Var) {
        if (this.f351649a != j0Var) {
            this.f351649a = j0Var;
            if (j0Var != null) {
                j0Var.l(this);
            }
        }
    }

    @Override // s3.r0
    public void a(Bundle bundle) {
        super.a(bundle);
    }

    @Override // s3.r0
    public void b(c0 c0Var) {
        g0.a(g0.c(g0.b(((d1) c0Var).f351561b), null), this.f351582b);
    }

    @Override // s3.r0
    public String c() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
