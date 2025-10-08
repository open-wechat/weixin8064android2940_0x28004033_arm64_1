package rg;

import android.os.Process;

/* loaded from: classes14.dex */
public final class j3 extends o3 {
    public j3(g3 g3Var) {
        super(g3Var);
    }

    @Override // rg.o3
    public String a(String name, int i16) {
        kotlin.jvm.internal.o.g(name, "name");
        if (i16 == Process.myPid()) {
            i3 i3Var = this.f345362a;
            if (i3Var != null) {
                return i3Var.a(this, name);
            }
            return null;
        }
        if (i16 <= 0 || !wi.e.f(name, i16)) {
            return null;
        }
        return wk5.i0.l(name, "_fake", false) ? name : name.concat("_fake");
    }
}
