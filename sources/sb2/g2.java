package sb2;

import android.content.res.Resources;
import android.view.View;
import qb2.fd;
import qb2.nc;
import y62.ju;
import y62.zt;

/* loaded from: classes3.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f354491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fd f354492e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var, fd fdVar) {
        super(1);
        this.f354491d = h2Var;
        this.f354492e = fdVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        d62.q qVar;
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null && (qVar = (d62.q) k0Var.getPlugin(d62.q.class)) != null) {
            qVar.C1();
        }
        this.f354491d.getClass();
        zt ztVar = ju.f431037w;
        oh5.l[] lVarArr = new oh5.l[2];
        String strE = this.f354492e.e();
        if (strE == null) {
            strE = "";
        }
        lVarArr[0] = new oh5.l("msg_id", strE);
        lVarArr[1] = new oh5.l("reply_type", "3");
        ztVar.a(5, ph5.c1.j(lVarArr));
        return Boolean.TRUE;
    }
}
