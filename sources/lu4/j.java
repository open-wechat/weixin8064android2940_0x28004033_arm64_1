package lu4;

import oh5.f0;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ v1.t f300781d;

    /* renamed from: e */
    public final /* synthetic */ g f300782e;

    /* renamed from: f */
    public final /* synthetic */ int f300783f;

    /* renamed from: g */
    public final /* synthetic */ int f300784g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(v1.t tVar, g gVar, int i16, int i17) {
        super(2);
        this.f300781d = tVar;
        this.f300782e = gVar;
        this.f300783f = i16;
        this.f300784g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f300783f | 1;
        k.a(this.f300781d, this.f300782e, (j1.o) obj, i16, this.f300784g);
        return f0.f319900a;
    }
}
