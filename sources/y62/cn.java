package y62;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.view.FinderLiveModeItemView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.gu1;
import wq4.hu1;
import wq4.o60;

/* loaded from: classes3.dex */
public final class cn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f430388d;

    /* renamed from: e */
    public final /* synthetic */ qn f430389e;

    public cn(LinkedList linkedList, qn qnVar) {
        this.f430388d = linkedList;
        this.f430389e = qnVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        Object next;
        int i16;
        View redDotView;
        View redDotView2;
        di5.l lVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LivePostModeController$initAllItemView$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fi0.h hVar = fi0.s.f229505b;
        if (hVar != null && (lVar = hVar.f229455n) != null) {
            lVar.invoke("LivePostModeController-audioItem");
        }
        lf0.g gVar = new lf0.g();
        gVar.o("type", 5);
        gVar.h("game_id", null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        pp2.qa.wf(qaVar, 47L, gVar.toString(), null, 4, null);
        Iterator it = this.f430388d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((gu1) next).getInteger(0) == 2) {
                    break;
                }
            }
        }
        gu1 gu1Var = (gu1) next;
        qn qnVar = this.f430389e;
        if (gu1Var != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            if (k4Var.Z1(qnVar.B3())) {
                FinderLiveModeItemView finderLiveModeItemView = qnVar.f431552p;
                if (((finderLiveModeItemView == null || (redDotView2 = finderLiveModeItemView.getRedDotView()) == null || redDotView2.getVisibility() != 0) ? false : true) || k4Var.p2((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444362f).getValue()) || ((zd2.z0) qnVar.business(zd2.z0.class)).E3() == -1) {
                    qnVar.f431555s = new bn(qnVar, gu1Var);
                    hu1 hu1Var = new hu1();
                    hu1Var.set(0, 1);
                    hu1Var.set(1, 1);
                    ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444362f).i(hu1Var);
                    zd2.l1 l1Var = (zd2.l1) qb2.nc.f334681a.i(zd2.l1.class);
                    if (l1Var != null) {
                        l1Var.E3(hu1Var);
                    }
                } else {
                    qnVar.P3(null);
                }
            } else {
                FinderLiveModeItemView finderLiveModeItemView2 = qnVar.f431552p;
                if ((finderLiveModeItemView2 == null || (redDotView = finderLiveModeItemView2.getRedDotView()) == null || redDotView.getVisibility() != 0) ? false : true) {
                    com.tencent.mm.plugin.finder.live.widget.lr lrVar = qnVar.f431556t;
                    if (lrVar != null) {
                        lrVar.R(gu1Var);
                    }
                } else if (k4Var.p2((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444362f).getValue()) || ((zd2.z0) qnVar.business(zd2.z0.class)).E3() == -1) {
                    boolean zP2 = k4Var.p2((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.business(zd2.z0.class)).f444362f).getValue());
                    int i17 = 8;
                    if (!zP2 && ah0.v.y(gu1Var.getInteger(3), 8) && ((kotlinx.coroutines.flow.g3) ((zd2.x0) qnVar.business(zd2.x0.class)).D).getValue() == o60.CREATELIVEPAGEMODE_SIMPLE_MODE) {
                        qnVar.P3(8);
                    } else {
                        int i18 = ah0.v.y(gu1Var.getInteger(3), 1) ? 1 : 0;
                        if (ah0.v.y(gu1Var.getInteger(3), 2)) {
                            i18++;
                            i16 = 2;
                        } else {
                            i16 = 1;
                        }
                        if (ah0.v.y(gu1Var.getInteger(3), 8)) {
                            i18++;
                        } else {
                            i17 = i16;
                        }
                        if (i18 > 1) {
                            com.tencent.mm.plugin.finder.live.widget.lr lrVar2 = qnVar.f431556t;
                            if (lrVar2 != null) {
                                lrVar2.R(gu1Var);
                            }
                        } else if (i18 == 1) {
                            qnVar.P3(Integer.valueOf(i17));
                        }
                    }
                } else {
                    qnVar.P3(null);
                }
            }
        }
        qnVar.getClass();
        if (kotlin.jvm.internal.o.b("startlive.mode.audio", "startlive.mode.audio")) {
            dz0.ra raVar = (dz0.ra) bv4.n0.c(dz0.ra.class);
            yc2.a1 a1Var2 = yc2.a1.f433727e;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 2);
            jSONObject.put(oa.b.SOURCE, 5);
            jSONObject.put("ref_source", ((zd2.v0) qnVar.business(zd2.v0.class)).f444203q1);
            ((f12.d1) raVar).da("startlive.mode.audio", 60L, jSONObject);
        }
        xc2.e.d(xc2.e.f422337a, "startlive.mode.audio", false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LivePostModeController$initAllItemView$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
