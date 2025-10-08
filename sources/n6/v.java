package n6;

import oh5.f0;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f309119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v6.j f309120e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6.j f309121f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f309122g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(s sVar, v6.j jVar, k6.j jVar2, int i16) {
        super(2);
        this.f309119d = sVar;
        this.f309120e = jVar;
        this.f309121f = jVar2;
        this.f309122g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f309122g | 1;
        v6.j jVar = this.f309120e;
        k6.j jVar2 = this.f309121f;
        x.d(this.f309119d, jVar, jVar2, (j1.o) obj, i16);
        return f0.f319900a;
    }
}
