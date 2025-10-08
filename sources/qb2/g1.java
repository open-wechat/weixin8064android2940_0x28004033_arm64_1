package qb2;

import wq4.v61;

/* loaded from: classes.dex */
public final class g1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f334376a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f334377b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.u f334378c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334379d;

    public g1(e4 e4Var, long j16, di5.u uVar, int i16) {
        this.f334376a = e4Var;
        this.f334377b = j16;
        this.f334378c = uVar;
        this.f334379d = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        ah0.v.V(new f1(this.f334376a, this.f334377b, (v61) fVar.f66523d, this.f334378c, i16, str, i17, this.f334379d));
        return oh5.f0.f319900a;
    }
}
