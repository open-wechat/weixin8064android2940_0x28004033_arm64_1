package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class jr extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f112227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lr f112228e;

    public jr(Context context, lr lrVar) {
        this.f112227d = context;
        this.f112228e = lrVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f112228e.Q().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws JSONException {
        dr holder = (dr) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        lr lrVar = this.f112228e;
        Object obj = lrVar.Q().get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        er erVar = (er) obj;
        TextView textView = holder.f111617e;
        textView.setText(erVar.f111713b);
        String str = erVar.f111714c;
        TextView textView2 = holder.f111618f;
        textView2.setText(str);
        View view = holder.f111620h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = holder.f111621i;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = holder.f111616d;
        boolean z16 = erVar.f111716e;
        Context context = this.f112227d;
        if (!z16) {
            View view4 = holder.f111619g;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setOnClickListener(null);
            textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
            textView2.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
            View view5 = holder.f111616d;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Float.valueOf(0.8f));
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view5.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            return;
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList5);
        ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList5.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
        textView2.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_3));
        View view6 = holder.f111619g;
        int i17 = erVar.f111715d ? 0 : 8;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(Integer.valueOf(i17));
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLivePostSubModePanel$LiveModeViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setOnClickListener(new hr(lrVar, erVar, this, i16));
        String str2 = erVar.f111717f;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        xc2.e eVar = xc2.e.f422337a;
        eVar.k(context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, str2, new ir(erVar, lrVar, holder));
        eVar.j(str2, true);
        if (kotlin.jvm.internal.o.b(str2, "startlive.mode.audio.ktv")) {
            dz0.ra raVar = (dz0.ra) bv4.n0.c(dz0.ra.class);
            yc2.a1 a1Var = yc2.a1.f433727e;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put(oa.b.SOURCE, 6);
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            jSONObject.put("ref_source", v0Var != null ? v0Var.f444203q1 : 0);
            ((f12.d1) raVar).da(str2, 60L, jSONObject);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f112227d).inflate(R.layout.dl9, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new dr(viewInflate);
    }
}
