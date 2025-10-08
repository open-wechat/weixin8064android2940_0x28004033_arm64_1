package xm2;

/* loaded from: classes10.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p4 f425096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f425097e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(p4 p4Var, di5.l lVar) {
        super(3);
        this.f425096d = p4Var;
        this.f425097e = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        y64.b player = this.f425096d.f425115a.getPlayer();
        if (player != null) {
            y64.b.h(player, false, false, 2, null);
        }
        this.f425097e.invoke(0L);
        return oh5.f0.f319900a;
    }
}
