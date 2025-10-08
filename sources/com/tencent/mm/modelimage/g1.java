package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.v0 f66918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66920f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r1 f66921g;

    public g1(r1 r1Var, com.tencent.mm.modelbase.v0 v0Var, int i16, int i17) {
        this.f66921g = r1Var;
        this.f66918d = v0Var;
        this.f66919e = i16;
        this.f66920f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f66918d.S(this.f66919e, this.f66920f, this.f66921g);
    }
}
