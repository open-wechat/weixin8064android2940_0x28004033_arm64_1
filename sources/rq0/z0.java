package rq0;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f348529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f348530e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(kotlinx.coroutines.q qVar, o1 o1Var) {
        super(1);
        this.f348529d = qVar;
        this.f348530e = o1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l lVar = (oh5.l) obj;
        StringBuilder sb6 = new StringBuilder("onPermissionsGranted: currentLatLng latitude ");
        sb6.append(lVar != null ? (Float) lVar.f319907d : null);
        sb6.append(" longitude ");
        sb6.append(lVar != null ? (Float) lVar.f319908e : null);
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", sb6.toString(), null);
        kotlinx.coroutines.q qVar = this.f348529d;
        if (lVar == null) {
            ao0.q.a(qVar, null);
        } else {
            this.f348530e.P3(((Number) lVar.f319907d).floatValue(), ((Number) lVar.f319908e).floatValue(), new y0(qVar));
        }
        return oh5.f0.f319900a;
    }
}
