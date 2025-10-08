package n6;

import oh5.f0;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ s f309111d;

    /* renamed from: e */
    public final /* synthetic */ v6.j f309112e;

    /* renamed from: f */
    public final /* synthetic */ k6.j f309113f;

    /* renamed from: g */
    public final /* synthetic */ int f309114g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(s sVar, v6.j jVar, k6.j jVar2, int i16) {
        super(2);
        this.f309111d = sVar;
        this.f309112e = jVar;
        this.f309113f = jVar2;
        this.f309114g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f309114g | 1;
        v6.j jVar = this.f309112e;
        k6.j jVar2 = this.f309113f;
        x.d(this.f309111d, jVar, jVar2, (j1.o) obj, i16);
        return f0.f319900a;
    }
}
