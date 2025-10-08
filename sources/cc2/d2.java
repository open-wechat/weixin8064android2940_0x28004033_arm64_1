package cc2;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.wj;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import pp2.za;
import qb2.nc;
import wq4.al2;
import wq4.nv1;
import wq4.sv1;

/* loaded from: classes.dex */
public final class d2 {
    public d2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(MMActivity context, sv1 sv1Var, String source, nv1 nv1Var, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(source, "source");
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.t2 t2Var = yc2.t2.f434546u;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 2);
        jSONObject.put("pos", kotlin.jvm.internal.o.b(source, "showNoticeListWidget") ? 2 : 1);
        ((yc2.h0) qaVar).mc(t2Var, jSONObject.toString(), "", g2.f22261m);
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            ld2.u.o(k0Var, null, null, new x1(context, source, z16, sv1Var, nv1Var, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(android.content.Context r25, java.lang.String r26, java.lang.String r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.d2.b(android.content.Context, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(MMActivity context, sv1 sv1Var, nv1 nv1Var, boolean z16) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.t2 t2Var = yc2.t2.f434546u;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1);
        jSONObject.put("pos", 1);
        ((yc2.h0) qaVar).mc(t2Var, jSONObject.toString(), "", g2.f22261m);
        int i16 = (int) (context.getResources().getDisplayMetrics().heightPixels * 0.6d);
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dqr, (ViewGroup) null);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMoreLiveNoticeOption", "onItemClicked: show empty dialog, peekHeight=" + i16, null);
        if (md2.k4.f304092a.Z1(context)) {
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(-1, com.tencent.mm.plugin.finder.view.q7.b(context)));
            View viewFindViewById = viewInflate.findViewById(R.id.rhl);
            if (viewFindViewById != null) {
                wj.e(viewFindViewById, context.getResources().getDimensionPixelOffset(R.dimen.d7));
            }
        } else {
            if (i16 <= 0) {
                i16 = -1;
            }
            w2Var.g(viewInflate, new FrameLayout.LayoutParams(-1, i16));
            View viewFindViewById2 = viewInflate.findViewById(R.id.rhl);
            if (viewFindViewById2 != null) {
                wj.e(viewFindViewById2, context.getResources().getDimensionPixelOffset(R.dimen.by));
            }
        }
        w2Var.a();
        TextView textView = (TextView) viewInflate.findViewById(R.id.odf);
        if (textView != null) {
            sj.a(textView);
        }
        View viewFindViewById3 = viewInflate.findViewById(R.id.rhl);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new b2(context, sv1Var, nv1Var, z16, w2Var));
        }
        w2Var.c(true);
        w2Var.i();
    }

    public final void d(MMActivity context, sv1 sv1Var, nv1 nv1Var, boolean z16) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        String strValueOf = String.valueOf(kc.c());
        kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
        g2.f22261m = strValueOf;
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.t2 t2Var = yc2.t2.f434546u;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1);
        jSONObject.put("pos", 2);
        ((yc2.h0) qaVar).mc(t2Var, jSONObject.toString(), "", g2.f22261m);
        bv4.m mVarC = bv4.n0.c(v52.d5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        za zaVarSc = v52.d5.sc((v52.d5) mVarC, np2.c.e(context), context, true, new al2(), 0, 16, null);
        String string = context.getResources().getString(R.string.mm1);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        c2 c2Var = new c2(context, sv1Var, nv1Var, z16, zaVarSc);
        com.tencent.mm.plugin.finder.profile.widget.b4 b4Var = (com.tencent.mm.plugin.finder.profile.widget.b4) zaVarSc;
        b4Var.f117652y = true;
        b4Var.f117653z = string;
        b4Var.A = c2Var;
        b4Var.F = true;
        String str = g2.f22261m;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        b4Var.E = str;
        za.a(zaVarSc, sv1Var, null, false, null, 0, 0, nv1Var, 62, null);
    }

    public final void e(MMActivity context, sv1 sv1Var, nv1 nv1Var, boolean z16) throws JSONException, Resources.NotFoundException {
        LinkedList list;
        kotlin.jvm.internal.o.g(context, "context");
        if (((sv1Var == null || (list = sv1Var.getList(0)) == null) ? 0 : list.size()) <= 0) {
            if ((nv1Var != null ? nv1Var.getInteger(0) : 0) == 0) {
                String strValueOf = String.valueOf(kc.c());
                kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
                g2.f22261m = strValueOf;
                qa qaVar = (qa) bv4.n0.c(qa.class);
                yc2.t2 t2Var = yc2.t2.f434546u;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 1);
                jSONObject.put("pos", 1);
                ((yc2.h0) qaVar).mc(t2Var, jSONObject.toString(), "", g2.f22261m);
                c(context, sv1Var, nv1Var, z16);
                return;
            }
        }
        d(context, sv1Var, nv1Var, z16);
    }
}
