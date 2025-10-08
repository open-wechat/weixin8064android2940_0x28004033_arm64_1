package n6;

import oh5.f0;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f309123d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v6.j f309124e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6.j f309125f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f309126g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(s sVar, v6.j jVar, k6.j jVar2, int i16) {
        super(2);
        this.f309123d = sVar;
        this.f309124e = jVar;
        this.f309125f = jVar2;
        this.f309126g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f309126g | 1;
        v6.j jVar = this.f309124e;
        k6.j jVar2 = this.f309125f;
        x.d(this.f309123d, jVar, jVar2, (j1.o) obj, i16);
        return f0.f319900a;
    }
}
