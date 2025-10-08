package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.v0 f66930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66931e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66932f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r1 f66933g;

    public h1(r1 r1Var, com.tencent.mm.modelbase.v0 v0Var, int i16, int i17) {
        this.f66933g = r1Var;
        this.f66930d = v0Var;
        this.f66931e = i16;
        this.f66932f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f66930d.S(this.f66931e, this.f66932f, this.f66933g);
    }
}
