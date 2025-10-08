package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.LinkedList;
import s65.q3;

/* loaded from: classes2.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f102147a;

    public j0(LinkedList viewCallbacks) {
        kotlin.jvm.internal.o.g(viewCallbacks, "viewCallbacks");
        this.f102147a = viewCallbacks;
    }

    public static void f(j0 j0Var, q3 reason, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        j0Var.getClass();
        kotlin.jvm.internal.o.g(reason, "reason");
        ah0.v.V(new h0(j0Var, z16, reason));
    }

    public final void a() {
        ah0.v.V(new c0(this));
    }

    public final void b(int i16, int i17) {
        ah0.v.V(new d0(this, i16, i17));
    }

    public final void c(int i16, int i17, Object obj) {
        ah0.v.V(new e0(this, i16, i17, obj));
    }

    public final void d(int i16, int i17) {
        ah0.v.V(new f0(this, i16, i17));
    }

    public final void e(int i16, int i17) {
        ah0.v.V(new g0(this, i16, i17));
    }

    public final void g(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ah0.v.V(new i0(this, reason));
    }
}
