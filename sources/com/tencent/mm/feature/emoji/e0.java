package com.tencent.mm.feature.emoji;

/* loaded from: classes7.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f62406d;

    public e0(b0 b0Var, com.tencent.mm.storage.i8 i8Var) {
        this.f62406d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        nt0.f8 f8Var = ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220518e;
        if (f8Var != null) {
            f8Var.a(this.f62406d);
        }
    }
}
