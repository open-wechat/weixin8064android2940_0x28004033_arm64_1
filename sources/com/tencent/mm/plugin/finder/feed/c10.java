package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class c10 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g10 f100586d;

    public c10(g10 g10Var) {
        this.f100586d = g10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l0 l0Var = this.f100586d.f103031e;
        u00 u00Var = l0Var instanceof u00 ? (u00) l0Var : null;
        if (u00Var != null) {
            u00Var.o0();
        }
    }
}
