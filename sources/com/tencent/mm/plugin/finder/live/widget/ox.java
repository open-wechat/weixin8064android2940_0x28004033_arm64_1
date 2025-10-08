package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.hj0;

/* loaded from: classes9.dex */
public final class ox implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveTaskBannerView f112763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f112764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ px f112765f;

    public ox(FinderLiveTaskBannerView finderLiveTaskBannerView, Context context, px pxVar) {
        this.f112763d = finderLiveTaskBannerView;
        this.f112764e = context;
        this.f112765f = pxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        LinkedList linkedList;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskBannerView$init$1$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag).intValue();
        FinderLiveTaskBannerView finderLiveTaskBannerView = this.f112763d;
        LinkedList linkedList2 = finderLiveTaskBannerView.f111167g;
        jx jxVar = linkedList2 != null ? (jx) linkedList2.get(iIntValue) : null;
        if (jxVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(finderLiveTaskBannerView.f111172o, " click posttion = " + iIntValue + ", reset = " + jxVar.e() + " \uff0cactivityICon:" + jxVar.a(), null);
            dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
            String strC = jxVar.c();
            Context context = this.f112764e;
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).ef(context, null, 4, strC);
            if (jxVar instanceof hx) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22748, 4, 2, Long.valueOf(nt0.kc.c()), np2.c.e(context), "", jxVar.Q());
                if (((hx) jxVar).f112019a.getInteger(7) == 1) {
                    hj0 hj0Var = new hj0();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("feedActionType", 70);
                    jSONObject.put(gl.d4.COL_ID, jxVar.Q());
                    hj0Var.set(3, jSONObject.toString());
                    ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).yc(null, 18054, hj0Var);
                } else {
                    String strQ = jxVar.Q();
                    if (strQ != null) {
                        new i62.d(strQ).j();
                    }
                }
            } else {
                com.tencent.mm.plugin.finder.assist.x2.f97169a.f(12, jxVar.Q(), finderLiveTaskBannerView.getGameAppId());
            }
            if (jxVar.e() == -1) {
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskBannerView$init$1$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            int iE = jxVar.e() - 1;
            if (iE < 0) {
                iE = 0;
            }
            jxVar.d(iE);
            if (jxVar.e() == 0) {
                LinkedList linkedList3 = finderLiveTaskBannerView.f111167g;
                if (linkedList3 != null) {
                    ah0.v.c0(linkedList3, nx.f112647d);
                }
                LinkedList linkedList4 = finderLiveTaskBannerView.f111167g;
                jx jxVar2 = linkedList4 != null ? (jx) ph5.n0.X(linkedList4) : null;
                LinkedList linkedList5 = finderLiveTaskBannerView.f111167g;
                if (!kotlin.jvm.internal.o.b(jxVar2, linkedList5 != null ? (jx) ph5.n0.i0(linkedList5) : null)) {
                    LinkedList linkedList6 = finderLiveTaskBannerView.f111167g;
                    if ((linkedList6 != null ? linkedList6.size() : 0) > 1 && (linkedList = finderLiveTaskBannerView.f111167g) != null) {
                        int size = linkedList.size();
                        LinkedList linkedList7 = finderLiveTaskBannerView.f111167g;
                        kotlin.jvm.internal.o.d(linkedList7);
                        linkedList.add(size, linkedList7.get(0));
                    }
                }
                String str = finderLiveTaskBannerView.f111172o;
                com.tencent.mm.sdk.platformtools.m2.j(str, "datalist after del", null);
                LinkedList linkedList8 = finderLiveTaskBannerView.f111167g;
                if (linkedList8 != null) {
                    Iterator it = linkedList8.iterator();
                    while (it.hasNext()) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, String.valueOf(((jx) it.next()).Q()), null);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "datalist after del", null);
                this.f112765f.notifyDataSetChanged();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveTaskBannerView$init$1$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
