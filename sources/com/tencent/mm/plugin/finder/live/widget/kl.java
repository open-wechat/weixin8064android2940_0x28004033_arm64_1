package com.tencent.mm.plugin.finder.live.widget;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.dm2;

/* loaded from: classes3.dex */
public final class kl implements View.OnClickListener, com.tencent.mm.modelbase.u0 {
    public com.tencent.mm.protobuf.g A;
    public String B;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f112325d;

    /* renamed from: e, reason: collision with root package name */
    public final aj0.c f112326e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.q7 f112327f;

    /* renamed from: g, reason: collision with root package name */
    public String f112328g;

    /* renamed from: h, reason: collision with root package name */
    public final View f112329h;

    /* renamed from: i, reason: collision with root package name */
    public final View f112330i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f112331m;

    /* renamed from: n, reason: collision with root package name */
    public final WeImageView f112332n;

    /* renamed from: o, reason: collision with root package name */
    public final EditText f112333o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f112334p;

    /* renamed from: q, reason: collision with root package name */
    public final View f112335q;

    /* renamed from: r, reason: collision with root package name */
    public final RecyclerView f112336r;

    /* renamed from: s, reason: collision with root package name */
    public final ViewGroup f112337s;

    /* renamed from: t, reason: collision with root package name */
    public final od2.b5 f112338t;

    /* renamed from: u, reason: collision with root package name */
    public final un f112339u;

    /* renamed from: v, reason: collision with root package name */
    public final HashMap f112340v;

    /* renamed from: w, reason: collision with root package name */
    public int f112341w;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f112342x;

    /* renamed from: y, reason: collision with root package name */
    public String f112343y;

    /* renamed from: z, reason: collision with root package name */
    public int f112344z;

    public kl(ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.q7 basePlugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112325d = root;
        this.f112326e = statusMonitor;
        this.f112327f = basePlugin;
        od2.b5 b5Var = new od2.b5();
        this.f112338t = b5Var;
        tb2.e eVarS0 = basePlugin.S0();
        View viewFindViewById = root.findViewById(R.id.f41222f51);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f112339u = new un(eVarS0, (ViewGroup) viewFindViewById, this);
        this.f112340v = new HashMap();
        this.f112341w = 0;
        this.f112342x = new ArrayList();
        this.f112343y = "";
        this.B = "";
        root.setTranslationX(com.tencent.mm.ui.nk.b(root.getContext()).x);
        View viewFindViewById2 = root.findViewById(R.id.f4z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.f58);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f112329h = viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.f57);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f112330i = viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.f41226f55);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.f112331m = textView;
        View viewFindViewById6 = root.findViewById(R.id.f4y);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        WeImageView weImageView2 = (WeImageView) viewFindViewById6;
        this.f112332n = weImageView2;
        View viewFindViewById7 = root.findViewById(R.id.f59);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        View viewFindViewById8 = root.findViewById(R.id.f56);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        EditText editText = (EditText) viewFindViewById8;
        this.f112333o = editText;
        View viewFindViewById9 = root.findViewById(R.id.f41221f50);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f112334p = (TextView) viewFindViewById9;
        View viewFindViewById10 = root.findViewById(R.id.f41225f54);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f112335q = viewFindViewById10;
        View viewFindViewById11 = root.findViewById(R.id.f5d);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById11;
        this.f112336r = recyclerView;
        View viewFindViewById12 = root.findViewById(R.id.f5c);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f112337s = (ViewGroup) viewFindViewById12;
        TextView textView2 = (TextView) com.tencent.mm.ui.ad.b(root.getContext()).inflate(R.layout.bs5, (ViewGroup) null).findViewById(R.id.ili);
        if (textView2 != null) {
            textView2.setTextColor(root.getContext().getResources().getColor(R.color.f36052ta));
        }
        root.getLayoutParams().height = (((com.tencent.mm.ui.nk.b(root.getContext()).y * 2) / 3) - com.tencent.mm.ui.nk.c(root.getContext())) + com.tencent.mm.ui.lk.a(root.getContext(), 80);
        recyclerView.setLayoutManager(new LinearLayoutManager(root.getContext()));
        recyclerView.setAdapter(b5Var);
        b5Var.f318018h = new zk(this);
        editText.addTextChangedListener(new al(this));
        editText.setOnEditorActionListener(new bl(this));
        textView.setOnClickListener(this);
        weImageView2.setOnClickListener(this);
        weImageView.setOnClickListener(this);
        root.setOnClickListener(this);
    }

    public final void a() throws JSONException {
        com.tencent.mm.sdk.platformtools.x8.s0(this.f112333o);
        c();
        un unVar = this.f112339u;
        HashSet hashSet = unVar.f113333j;
        Iterator it = ph5.n0.L(ph5.n0.Q0(hashSet), 5).iterator();
        while (it.hasNext()) {
            qa2.s.f334078a.c(yc2.m2.K, unVar.f113332i, null, (String[]) ((List) it.next()).toArray(new String[0]));
        }
        hashSet.clear();
        unVar.f113329f.clear();
        androidx.recyclerview.widget.c2 adapter = unVar.f113327d.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        ViewGroup viewGroup = this.f112325d;
        float f16 = com.tencent.mm.ui.nk.b(viewGroup.getContext()).x;
        viewGroup.animate().translationX(f16).setListener(new cl(this, f16)).start();
    }

    public final boolean b() {
        return this.f112325d.getVisibility() == 0;
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "switchToNormalMode", null);
        this.f112341w = 0;
        View view = this.f112335q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget", "switchToNormalMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget", "switchToNormalMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f112331m.setVisibility(4);
        this.f112332n.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.f112330i.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd(), 0);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new el(this));
        valueAnimatorOfInt.start();
        EditText editText = this.f112333o;
        editText.setText((CharSequence) null);
        String str = this.f112328g;
        un unVar = this.f112339u;
        unVar.f113332i = str;
        int size = unVar.f113329f.size();
        ViewGroup viewGroup = unVar.f113325b;
        if (size > 0) {
            viewGroup.setVisibility(0);
        } else {
            viewGroup.setVisibility(8);
        }
        this.f112337s.setVisibility(8);
        this.f112334p.setVisibility(8);
        com.tencent.mm.sdk.platformtools.x8.s0(editText);
    }

    public final void d() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "switchToSearchMode", null);
        this.f112341w = 1;
        this.f112339u.f113325b.setVisibility(8);
        ArrayList arrayList = this.f112342x;
        arrayList.clear();
        od2.b5 b5Var = this.f112338t;
        b5Var.v(arrayList);
        this.f112337s.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.f112330i.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int marginEnd = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
        TextView textView = this.f112331m;
        int measuredWidth = textView.getMeasuredWidth();
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginEnd, measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginStart());
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new fl(this));
        valueAnimatorOfInt.addListener(new gl(this));
        valueAnimatorOfInt.start();
        this.f112333o.post(new hl(this));
        this.f112336r.setAdapter(b5Var);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.f4z) {
            a();
        } else {
            EditText editText = this.f112333o;
            if (numValueOf != null && numValueOf.intValue() == R.id.f4y) {
                editText.setText("");
                ArrayList arrayList2 = new ArrayList();
                od2.b5 b5Var = this.f112338t;
                b5Var.v(arrayList2);
                this.f112337s.setVisibility(8);
                b5Var.notifyDataSetChanged();
            } else if (numValueOf != null && numValueOf.intValue() == R.id.f41226f55) {
                com.tencent.mm.sdk.platformtools.x8.s0(editText);
                c();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveLinkInviteAnchorWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof g32.q4) {
            rg0.j1.d().s(3820, this);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "onSceneEnd NetSceneFinderSearch errType:" + i16 + " errCode:" + i17 + " query:" + this.f112343y, null);
            if (i16 == 0 && i17 == 0) {
                dm2 dm2Var = ((g32.h6) ((g32.q4) n1Var)).f235495r;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "updateSearchData showMode:" + this.f112341w, null);
                if (this.f112341w == 1) {
                    kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                    ArrayList arrayList = this.f112342x;
                    f0Var.f292775d = arrayList.size();
                    kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
                    f0Var2.f292775d = arrayList.size();
                    arrayList.addAll(dm2Var.getList(1));
                    this.f112344z = dm2Var.getInteger(2);
                    dm2Var.getInteger(3);
                    this.A = dm2Var.getByteString(5);
                    f0Var2.f292775d = arrayList.size();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "searchContactList size:" + arrayList.size() + " offset:" + dm2Var.getInteger(2) + " continueFlag:" + dm2Var.getInteger(3) + " lastBuff: " + this.A, null);
                    ah0.v.V(new jl(this, f0Var, f0Var2));
                }
            }
        }
    }
}
