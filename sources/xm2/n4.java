package xm2;

/* loaded from: classes10.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ p4 f425081d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f425082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(p4 p4Var, di5.a aVar) {
        super(3);
        this.f425081d = p4Var;
        this.f425082e = aVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        y64.b player = this.f425081d.f425115a.getPlayer();
        if (player != null) {
            y64.b.h(player, false, false, 2, null);
        }
        this.f425082e.invoke();
        return oh5.f0.f319900a;
    }
}
