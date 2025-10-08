package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class s extends yv1.q {

    /* renamed from: b */
    public final /* synthetic */ Runnable f93513b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(d0 d0Var, int i16, Runnable runnable) {
        super(i16);
        this.f93513b = runnable;
    }

    @Override // yv1.q
    public void a() {
        this.f93513b.run();
    }
}
