package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a22;
import wq4.ms0;

/* loaded from: classes.dex */
public final class ji extends z7 implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final tb2.e f112202h;

    /* renamed from: i, reason: collision with root package name */
    public final View f112203i;

    /* renamed from: m, reason: collision with root package name */
    public final View f112204m;

    /* renamed from: n, reason: collision with root package name */
    public final LiveBottomSheetPanel f112205n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f112206o;

    /* renamed from: p, reason: collision with root package name */
    public final RecyclerView f112207p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f112208q;

    /* renamed from: r, reason: collision with root package name */
    public final od2.z3 f112209r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.w2 f112210s;

    /* renamed from: t, reason: collision with root package name */
    public final di5.l f112211t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(Context context, tb2.e buContext) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f112202h = buContext;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.alp, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f112203i = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.dsu);
        this.f112204m = viewFindViewById;
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewInflate.findViewById(R.id.dsw);
        this.f112205n = liveBottomSheetPanel;
        TextView textView = (TextView) liveBottomSheetPanel.findViewById(R.id.dsv);
        TextView textView2 = (TextView) liveBottomSheetPanel.findViewById(R.id.f40895dt1);
        this.f112206o = textView2;
        RecyclerView recyclerView = (RecyclerView) liveBottomSheetPanel.findViewById(R.id.f40896dt2);
        this.f112207p = recyclerView;
        od2.z3 z3Var = new od2.z3(context);
        this.f112209r = z3Var;
        this.f112211t = new ei(this);
        liveBottomSheetPanel.setOnVisibilityListener(new fi(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        z3Var.f318756i = new gi(this);
        recyclerView.setAdapter(z3Var);
        textView2.setEnabled(false);
        md2.k4.f304092a.X2(textView2, false, true);
        viewFindViewById.setOnClickListener(this);
        liveBottomSheetPanel.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
    }

    public final void b() {
        com.tencent.mm.plugin.finder.view.w2 w2Var = this.f112210s;
        if (w2Var != null) {
            w2Var.h();
        }
        this.f112210s = null;
        this.f112205n.setTranslationY(0.0f);
    }

    public final void c(ArrayList dataListCache) {
        kotlin.jvm.internal.o.g(dataListCache, "dataListCache");
        tb2.e eVar = this.f112202h;
        ((zd2.v0) eVar.a(zd2.v0.class)).Y3.clear();
        zd2.v0 v0Var = (zd2.v0) eVar.a(zd2.v0.class);
        a22 a22Var = new a22();
        a22Var.getList(0).addAll(dataListCache);
        v0Var.Y3.add(a22Var);
    }

    public final void d() {
        zd2.v0 v0Var = (zd2.v0) this.f112202h.a(zd2.v0.class);
        ArrayList arrayList = new ArrayList();
        a22 a22Var = (a22) ph5.n0.X(v0Var.Y3);
        if (a22Var != null) {
            arrayList.addAll(a22Var.getList(0));
            if (arrayList.isEmpty()) {
                this.f112208q = false;
            } else {
                this.f112208q = true;
            }
        }
        od2.z3 z3Var = this.f112209r;
        z3Var.getClass();
        ArrayList arrayList2 = z3Var.f318752e;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        for (int size = arrayList.size(); size < z3Var.f318753f; size++) {
            arrayList2.add("");
        }
        z3Var.notifyDataSetChanged();
        int itemCount = z3Var.getItemCount();
        RecyclerView recyclerView = this.f112207p;
        if (itemCount <= 0) {
            recyclerView.setVisibility(8);
        } else {
            recyclerView.setVisibility(0);
            z3Var.notifyDataSetChanged();
        }
        View view = this.f112203i;
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(view.getContext());
        md2.k4 k4Var = md2.k4.f304092a;
        k4Var.Q2(view);
        w2Var.g(view, new FrameLayout.LayoutParams(-1, -1));
        w2Var.b();
        w2Var.i();
        this.f112210s = w2Var;
        if (k4Var.A1()) {
            zd2.v0 v0Var2 = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            if (v0Var2 != null && v0Var2.W4()) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Mb(yc2.i4.Q, "4", null);
                return;
            }
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            yc2.a1 a1Var = yc2.a1.f433727e;
            h0Var.Na(27L, "4", null);
        }
    }

    public final tb2.e getBuContext() {
        return this.f112202h;
    }

    public final di5.l getCanSendBtnEnable() {
        return this.f112211t;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFastCommentWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.dsu) {
            b();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.dsv) {
            b();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.f40895dt1) {
            JSONObject jSONObject = new JSONObject();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = this.f112209r.f318752e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                if (str.length() > 0) {
                    arrayList2.add(str);
                }
            }
            ms0 ms0VarA = rb2.f1.f343955u.a(arrayList2);
            tb2.e eVar = this.f112202h;
            if (((zd2.v0) eVar.a(zd2.v0.class)).W4()) {
                ma5.g gVarJ = new rb2.f1(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, 1, ms0VarA).j();
                gVarJ.K(new hi(this, arrayList2, jSONObject));
                if (getContext() instanceof MMActivity) {
                    Context context = getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    gVarJ.m((MMActivity) context);
                }
            } else {
                jSONObject.put("anchor_status", "1");
                c(arrayList2);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434007l1, jSONObject.toString(), null, 4, null);
                ((zd2.v0) eVar.a(zd2.v0.class)).Z3 = arrayList2;
                boolean z16 = this.f112208q;
                View view2 = this.f112203i;
                if (z16) {
                    tw4.u7.h(view2.getContext(), view2.getContext().getString(R.string.f47341d32));
                } else {
                    tw4.u7.h(view2.getContext(), view2.getContext().getString(R.string.f47340d31));
                }
                b();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFastCommentWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
