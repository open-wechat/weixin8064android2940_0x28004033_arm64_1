package xj2;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f424108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k1 f424109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, k1 k1Var) {
        super(0);
        this.f424108d = hVar;
        this.f424109e = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f424108d;
        String str = hVar.f424137b;
        StringBuilder sb6 = new StringBuilder("generator process config:");
        ak2.f fVar = hVar.f424136a;
        sb6.append(fVar);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        tb2.e eVar = this.f424109e.f424164c;
        int i16 = fVar.f4096a;
        u0 u0Var = k1.f424159r;
        return new b(eVar, i16, ((Boolean) ((oh5.n) k1.f424161t).getValue()).booleanValue(), (d) ((oh5.n) hVar.f424140e).getValue(), (f) ((oh5.n) hVar.f424139d).getValue());
    }
}
