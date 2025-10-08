package fl0;

import java.util.Map;

/* loaded from: classes3.dex */
public final class t3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f231183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f231184e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f231185f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(Map map, Long l16, long j16) {
        super(1);
        this.f231183d = map;
        this.f231184e = l16;
        this.f231185f = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map it = (Map) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f231183d.put("pid-collect-ratio", Long.valueOf(fi5.d.c((this.f231184e.longValue() * 100.0f) / this.f231185f)));
        return oh5.f0.f319900a;
    }
}
