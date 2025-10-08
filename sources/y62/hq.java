package y62;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.hj0;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class hq implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f430846e;

    public hq(er erVar, ViewGroup viewGroup) {
        this.f430845d = erVar;
        this.f430846e = viewGroup;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException, Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder.getItemViewType() == 1) {
            er erVar = this.f430845d;
            if (erVar.f430569y.size() <= 0 || i16 == -1) {
                return;
            }
            ArrayList arrayList = erVar.f430569y;
            Object obj = arrayList.get(i16 % arrayList.size());
            qb2.h hVar = obj instanceof qb2.h ? (qb2.h) obj : null;
            String str = er.V;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "onClick jump", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - erVar.f430566v < 500) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "don't click again in 500ms", null);
                return;
            }
            erVar.f430566v = jCurrentTimeMillis;
            if (hVar != null) {
                boolean zI3 = erVar.I3();
                ViewGroup viewGroup = this.f430846e;
                if (!zI3) {
                    Context context = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    er.N3(erVar, context, hVar);
                } else if (com.tencent.mm.ui.oj.a0() || md2.k4.f304092a.B1()) {
                    Context context2 = viewGroup.getContext();
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    er.N3(erVar, context2, hVar);
                } else {
                    erVar.K3(new gq(erVar, viewGroup, hVar));
                }
            }
            erVar.g4(erVar.a4(hVar, 2));
            c75.c cVar = erVar.f430562r;
            qb2.h hVar2 = cVar instanceof qb2.h ? (qb2.h) cVar : null;
            wf1 wf1Var = hVar2 != null ? hVar2.f334419h : null;
            if ((wf1Var != null && wf1Var.getInteger(12) == 1) && wf1Var.getInteger(11) == 1) {
                hj0 hj0Var = new hj0();
                hj0Var.set(0, Long.valueOf(((zd2.x0) erVar.business(zd2.x0.class)).f444313m));
                hj0Var.set(2, ((zd2.x0) erVar.business(zd2.x0.class)).f444322v);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 70);
                jSONObject.put(gl.d4.COL_ID, wf1Var.getString(0));
                hj0Var.set(3, jSONObject.toString());
                ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).yc(null, 18054, hj0Var);
            }
        }
    }
}
