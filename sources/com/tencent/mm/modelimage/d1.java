package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.v0 f66866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c1 f66869g;

    public d1(c1 c1Var, com.tencent.mm.modelbase.v0 v0Var, int i16, int i17) {
        this.f66869g = c1Var;
        this.f66866d = v0Var;
        this.f66867e = i16;
        this.f66868f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f66866d.S(this.f66867e, this.f66868f, this.f66869g);
    }
}
