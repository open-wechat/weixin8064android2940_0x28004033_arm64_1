package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class n4 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f102692a;

    public n4(b7 b7Var) {
        this.f102692a = b7Var;
    }

    @Override // s65.o3
    public void b(int i16) {
        ((rd5.t0) rd5.t0.f344539d).g(new j4(this.f102692a));
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f102692a.R();
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (!((Boolean) a20.f118939a.F().p()).booleanValue()) {
            ((rd5.t0) rd5.t0.f344539d).g(new m4(this.f102692a));
            return;
        }
        ah0.v.T(20L, new k4(this.f102692a));
        b7 b7Var = this.f102692a;
        if (b7Var.f100479l1) {
            return;
        }
        b7Var.f100479l1 = true;
        b7Var.M(true);
        b7 b7Var2 = this.f102692a;
        if (!b7Var2.f100492t) {
            ((rd5.t0) rd5.t0.f344539d).g(new l4(this.f102692a));
        } else {
            pj0.t tVar = b7Var2.F;
            if (tVar != null) {
                tVar.b(new pj0.r(new f4(b7Var2), null, 2, null));
            }
        }
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (((Boolean) a20.f118939a.F().p()).booleanValue()) {
            return;
        }
        b7.n(this.f102692a);
    }
}
