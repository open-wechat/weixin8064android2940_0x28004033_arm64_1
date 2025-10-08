package x72;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.live.view.k0;
import h21.e3;
import h21.f3;
import j11.w0;
import md2.j4;
import oh5.f0;
import qb2.cd;
import uk2.g2;
import wq4.cu2;
import wq4.la0;
import wq4.yn1;

/* loaded from: classes3.dex */
public final class r implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ Context f421241a;

    /* renamed from: b */
    public final /* synthetic */ cd f421242b;

    /* renamed from: c */
    public final /* synthetic */ k0 f421243c;

    public r(Context context, cd cdVar, k0 k0Var) {
        this.f421241a = context;
        this.f421242b = cdVar;
        this.f421243c = k0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String string;
        la0 la0Var;
        String string2;
        la0 la0Var2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        q qVar = new q(this.f421242b);
        w0 w0Var = new w0();
        cu2 cu2Var = (cu2) ((yn1) fVar.f66523d).getCustom(3);
        String str = "";
        if (cu2Var == null || (la0Var2 = (la0) cu2Var.getCustom(9)) == null || (string = la0Var2.getString(0)) == null) {
            string = "";
        }
        w0Var.f275952b = string;
        cu2 cu2Var2 = (cu2) ((yn1) fVar.f66523d).getCustom(3);
        if (cu2Var2 != null && (la0Var = (la0) cu2Var2.getCustom(9)) != null && (string2 = la0Var.getString(1)) != null) {
            str = string2;
        }
        w0Var.f275960f = str;
        w0Var.f275967k = 1205;
        w0Var.f275954c = j4.f304079a.x();
        e3 e3Var = e3.DISABLED;
        w0Var.R = e3Var;
        w0Var.S = e3Var;
        w0Var.H = f3.TRANSPARENT;
        String appId = w0Var.f275952b;
        kotlin.jvm.internal.o.f(appId, "appId");
        w0Var.f275971o = new g2(this.f421243c, appId);
        w0Var.f275965i = qVar;
        ((oc) ((b5) n0.c(b5.class))).Ia(this.f421241a, w0Var);
        return f0.f319900a;
    }
}
