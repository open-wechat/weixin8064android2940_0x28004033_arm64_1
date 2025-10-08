package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class s7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f103120d;

    public s7(e8 e8Var) {
        this.f103120d = e8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e8 e8Var = this.f103120d;
        pj0.t tVar = e8Var.f100777o;
        if (tVar != null) {
            tVar.b(new pj0.r(new r7(e8Var), null, 2, null));
        }
    }
}
