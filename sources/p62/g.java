package p62;

import android.os.Bundle;
import org.json.JSONException;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jo1 f324758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f324759e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.g f324760f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(jo1 jo1Var, l lVar, qb2.g gVar) {
        super(0);
        this.f324758d = jo1Var;
        this.f324759e = lVar;
        this.f324760f = gVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        yc2.c2 c2Var = yc2.c2.f433771g;
        jo1 jo1Var = this.f324758d;
        String string = jo1Var.getString(0);
        if (string == null) {
            string = "";
        }
        p0Var.Ed(c2Var, string);
        l lVar = this.f324759e;
        aj0.c cVar = lVar.f324901g;
        aj0.b bVar = aj0.b.E4;
        Bundle bundle = new Bundle();
        if (!qb2.w6.f335063a.g(z52.h.J1.b(jo1Var))) {
            bundle.putString("PARAM_FINDER_LIVE_ALLOWANCE_GIFT_ICON_URL", jo1Var.getString(2));
        }
        cVar.statusChange(bVar, bundle);
        return kotlinx.coroutines.l.d(lVar.f324906o, null, null, new f(lVar, jo1Var, this.f324760f, null), 3, null);
    }
}
