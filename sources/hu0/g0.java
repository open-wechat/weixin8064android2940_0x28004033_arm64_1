package hu0;

/* loaded from: classes7.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.l f264927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f264928e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(dm.l lVar, kotlinx.coroutines.q2 q2Var) {
        super(1);
        this.f264927d = lVar;
        this.f264928e = q2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v vVarCa = c3.Ca();
        if (vVarCa != null) {
            String field_mediaId = this.f264927d.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            vVarCa.R3(new g(vVarCa, field_mediaId, kotlinx.coroutines.flow.q2.b(3, 0, null, 6, null), null));
        }
        kotlinx.coroutines.q2 q2Var = this.f264928e;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
