package s1;

import oh5.f0;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ p f351405d;

    /* renamed from: e */
    public final /* synthetic */ Object f351406e;

    /* renamed from: f */
    public final /* synthetic */ di5.p f351407f;

    /* renamed from: g */
    public final /* synthetic */ int f351408g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Object obj, di5.p pVar2, int i16) {
        super(2);
        this.f351405d = pVar;
        this.f351406e = obj;
        this.f351407f = pVar2;
        this.f351408g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f351408g | 1;
        Object obj3 = this.f351406e;
        di5.p pVar = this.f351407f;
        this.f351405d.a(obj3, pVar, (j1.o) obj, i16);
        return f0.f319900a;
    }
}
