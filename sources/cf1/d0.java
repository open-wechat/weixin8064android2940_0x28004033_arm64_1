package cf1;

import urgen.ur_2BA9.UR_5767;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f23317d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x74.e f23318e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f23319f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(String str, x74.e eVar, e0 e0Var) {
        super(0);
        this.f23317d = str;
        this.f23318e = eVar;
        this.f23319f = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = do5.c.f215195d;
        String str = this.f23317d;
        do5.a aVar = (do5.a) UR_5767.UR_C306(new String[]{str});
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type urgen.ting_api.ListSource");
        this.f23318e.f421313s.f421324g = str;
        e0.aa(this.f23319f, aVar, 0);
        return oh5.f0.f319900a;
    }
}
