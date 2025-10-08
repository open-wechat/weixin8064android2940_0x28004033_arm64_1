package vn;

import android.os.Build;

/* loaded from: classes8.dex */
public class m0 extends r0 {

    /* renamed from: d, reason: collision with root package name */
    public final q0 f384848d;

    public m0(q0 q0Var) {
        super(q0Var);
        this.f384848d = new s0(259);
    }

    @Override // vn.r0
    public String b() {
        String strA = this.f384848d.a(null);
        if (strA != null) {
            x0.a(1064, 10, 1, true);
            return strA;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Build.MANUFACTURER);
        sb6.append(w0.m());
        if (t.f384911a == null) {
            t.f384911a = t.a();
        }
        sb6.append(": " + t.h(t.f384911a, "Features") + ": " + t.h(t.f384911a, "Processor") + ": " + t.h(t.f384911a, "CPU architecture") + ": " + t.h(t.f384911a, "Hardware") + ": " + t.h(t.f384911a, "Serial"));
        return sb6.toString();
    }

    @Override // vn.r0
    public void c() {
    }

    @Override // vn.r0
    public void d() {
        x0.a(1064, 13, 1, true);
    }
}
