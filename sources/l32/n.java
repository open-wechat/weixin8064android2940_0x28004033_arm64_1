package l32;

import android.app.Activity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Map;
import wq4.om2;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f295579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ om2 f295580e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w wVar, om2 om2Var) {
        super(1);
        this.f295579d = wVar;
        this.f295580e = om2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        w wVar = this.f295579d;
        om2 om2Var = this.f295580e;
        m mVar = new m(wVar, om2Var, username);
        ((ds2.b0) n0.c(ds2.b0.class)).getClass();
        rn0.q qVar = new rn0.q();
        qVar.f347435i = 120;
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        pp2.g gVar = new pp2.g();
        kotlin.jvm.internal.o.g(om2Var, "<set-?>");
        gVar.f329451b = om2Var;
        qVar.f(gVar);
        ux4.b bVar = new ux4.b();
        bVar.m(rn0.q.t(qVar, null, null));
        ds2.a0 a0Var = (ds2.a0) n0.c(ds2.a0.class);
        Activity context = wVar.getContext();
        ds2.t tVar = new ds2.t();
        tVar.f215825a = mVar;
        ((b45.b0) a0Var).aa(context, bVar, username, tVar);
        Map mapC3 = wVar.C3(username);
        if (mapC3 != null) {
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).gc("quick_forward_avatar", "view_clk", mapC3, 1, false);
        }
        return oh5.f0.f319900a;
    }
}
