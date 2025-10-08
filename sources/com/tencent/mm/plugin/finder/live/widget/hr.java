package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class hr implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ lr f111998d;

    /* renamed from: e */
    public final /* synthetic */ er f111999e;

    /* renamed from: f */
    public final /* synthetic */ jr f112000f;

    /* renamed from: g */
    public final /* synthetic */ int f112001g;

    public hr(lr lrVar, er erVar, jr jrVar, int i16) {
        this.f111998d = lrVar;
        this.f111999e = erVar;
        this.f112000f = jrVar;
        this.f112001g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lr lrVar = this.f111998d;
        Iterator it = lrVar.Q().iterator();
        int i16 = 0;
        while (true) {
            boolean z16 = true;
            if (!it.hasNext()) {
                er erVar = this.f111999e;
                String str = erVar.f111717f;
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    if (kotlin.jvm.internal.o.b(erVar.f111717f, "startlive.mode.audio.ktv")) {
                        dz0.ra raVar = (dz0.ra) bv4.n0.c(dz0.ra.class);
                        String str2 = erVar.f111717f;
                        yc2.a1 a1Var = yc2.a1.f433727e;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", 2);
                        jSONObject.put(oa.b.SOURCE, 6);
                        zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
                        jSONObject.put("ref_source", v0Var != null ? v0Var.f444203q1 : 0);
                        ((f12.d1) raVar).da(str2, 60L, jSONObject);
                    }
                    xc2.e.d(xc2.e.f422337a, erVar.f111717f, false, false, 6, null);
                }
                this.f112000f.notifyDataSetChanged();
                WxRecyclerView wxRecyclerView = lrVar.I;
                if (wxRecyclerView != null) {
                    wxRecyclerView.postDelayed(new gr(lrVar, erVar), 500L);
                }
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            er erVar2 = (er) next;
            if (this.f112001g != i16) {
                z16 = false;
            }
            erVar2.f111715d = z16;
            i16 = i17;
        }
    }
}
