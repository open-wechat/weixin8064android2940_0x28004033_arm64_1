package l93;

import oh5.f0;

/* loaded from: classes9.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f296871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f296872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, float f16) {
        super(0);
        this.f296871d = tVar;
        this.f296872e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar;
        t tVar = this.f296871d;
        if (tVar.p() && (dVar = tVar.f296882d) != null) {
            dVar.b(this.f296872e);
        }
        return f0.f319900a;
    }
}
