package com.tencent.mm.plugin.appbrand.appusage;

import android.os.Looper;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public class j1 extends ht4.q0 {

    /* renamed from: d, reason: collision with root package name */
    public final Set f72077d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f72078e;

    public j1(r1 r1Var) {
        this.f72078e = r1Var;
    }

    @Override // ht4.q0, ht4.j0
    public void add(ht4.o0 o0Var) {
        add(o0Var, Looper.getMainLooper());
    }

    @Override // ht4.q0, ht4.j0
    public void remove(ht4.o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        super.remove(o0Var);
        synchronized (this.f72077d) {
            ((HashSet) this.f72077d).remove(o0Var);
        }
    }

    @Override // ht4.q0, ht4.j0
    public void add(ht4.o0 o0Var, Looper looper) {
        boolean z16;
        if (o0Var == null || looper == null) {
            return;
        }
        super.add(o0Var, looper);
        synchronized (this.f72077d) {
            ((HashSet) this.f72077d).add(o0Var);
            z16 = true;
            if (((HashSet) this.f72077d).size() != 1) {
                z16 = false;
            }
        }
        if (z16) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, p1.class, new i1(this));
        }
    }
}
