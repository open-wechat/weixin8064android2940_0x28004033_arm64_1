package n6;

import oh5.f0;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f309115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v6.j f309116e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6.j f309117f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f309118g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(s sVar, v6.j jVar, k6.j jVar2, int i16) {
        super(2);
        this.f309115d = sVar;
        this.f309116e = jVar;
        this.f309117f = jVar2;
        this.f309118g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f309118g | 1;
        v6.j jVar = this.f309116e;
        k6.j jVar2 = this.f309117f;
        x.d(this.f309115d, jVar, jVar2, (j1.o) obj, i16);
        return f0.f319900a;
    }
}
