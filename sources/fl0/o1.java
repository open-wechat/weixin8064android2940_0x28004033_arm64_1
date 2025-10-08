package fl0;

import java.util.Map;

/* loaded from: classes11.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yg.o2 f231128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f231129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f231130f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(yg.o2 o2Var, Map map, long j16) {
        super(1);
        this.f231128d = o2Var;
        this.f231129e = map;
        this.f231130f = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map it = (Map) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f231129e.put("pid-collect-ratio", Long.valueOf(fi5.d.c((((Long) ((k0) this.f231128d.f436476c).f231218d.f436542a).longValue() * 100.0f) / this.f231130f)));
        return oh5.f0.f319900a;
    }
}
