package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class p7 extends d0 implements View.OnClickListener {
    public final tb2.e H;
    public final k72.f I;

    /* renamed from: J */
    public final String f112789J;
    public TextView K;
    public TextView L;
    public TextView M;
    public WxRecyclerView N;
    public final od2.g1 P;
    public int Q;
    public int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(Context context, tb2.e liveData, k72.f controller) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.H = liveData;
        this.I = controller;
        this.f112789J = "FinderLiveAnchorSingSongAddWidget";
        this.P = new od2.g1(context, liveData);
        this.Q = -1;
        this.R = -1;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.K = (TextView) rootView.findViewById(R.id.mx3);
        this.L = (TextView) rootView.findViewById(R.id.mx4);
        this.M = (TextView) rootView.findViewById(R.id.mx7);
        this.N = (WxRecyclerView) rootView.findViewById(R.id.mx6);
        TextView textView = this.M;
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        TextView textView2 = this.K;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        TextView textView3 = this.L;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        WxRecyclerView wxRecyclerView = this.N;
        if (wxRecyclerView != null) {
            od2.g1 g1Var = this.P;
            wxRecyclerView.setAdapter(g1Var);
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(wxRecyclerView.getContext()));
            g1Var.f318177o = new i7(this, wxRecyclerView);
            g1Var.f318178p = new j7(wxRecyclerView, this);
            g1Var.getClass();
            g1Var.f318179q = new k7(wxRecyclerView);
        }
    }

    public final void Q(int i16) {
        WxRecyclerView wxRecyclerView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY2;
        ViewPropertyAnimator duration2;
        if (i16 < 1800 && i16 != 0) {
            this.R = i16;
        }
        if (i16 == 0) {
            WxRecyclerView wxRecyclerView2 = this.N;
            if (wxRecyclerView2 == null || (viewPropertyAnimatorAnimate2 = wxRecyclerView2.animate()) == null || (viewPropertyAnimatorTranslationY2 = viewPropertyAnimatorAnimate2.translationY(0.0f)) == null || (duration2 = viewPropertyAnimatorTranslationY2.setDuration(90L)) == null) {
                return;
            }
            duration2.start();
            return;
        }
        int iB = (this.Q - this.R) - is4.a.b(this.f111497e, 40);
        if (iB < 0 && (wxRecyclerView = this.N) != null && (viewPropertyAnimatorAnimate = wxRecyclerView.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(iB)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(90L)) != null) {
            duration.start();
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f112789J, "moveRv: " + this.Q + " - " + this.R + " = " + (this.Q - this.R), null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void f() {
        int i16;
        tb2.e eVar = this.H;
        Iterator it = ((zd2.e6) eVar.a(zd2.e6.class)).f443751f.f334879b.iterator();
        while (it.hasNext()) {
            ((qb2.ee) it.next()).f334314d = false;
        }
        List listA = ((zd2.e6) eVar.a(zd2.e6.class)).f443751f.a();
        od2.g1 g1Var = this.P;
        g1Var.getClass();
        g1Var.f318180r = -1;
        g1Var.f318181s = true;
        ArrayList arrayList = g1Var.f318174i;
        arrayList.clear();
        Iterator it5 = ((ArrayList) listA).iterator();
        while (it5.hasNext()) {
            qb2.ee eeVar = (qb2.ee) it5.next();
            String songName = eeVar.f334311a;
            long j16 = eeVar.f334312b;
            int i17 = eeVar.f334313c;
            boolean z16 = eeVar.f334314d;
            boolean z17 = eeVar.f334315e;
            boolean z18 = eeVar.f334316f;
            boolean z19 = eeVar.f334317g;
            String str = eeVar.f334318h;
            int i18 = eeVar.f334319i;
            kotlin.jvm.internal.o.g(songName, "songName");
            arrayList.add(new qb2.ee(songName, j16, i17, z16, z17, z18, z19, str, i18));
        }
        int size = arrayList.size();
        int i19 = g1Var.f318175m;
        if (size < i19) {
            arrayList.add(new qb2.ee("", 0L, 3, false, false, false, false, null, 0, 504, null));
        }
        if (arrayList.size() < i19) {
            arrayList.add(new qb2.ee("", 0L, 1, false, false, false, false, null, 0, 504, null));
            i16 = 1;
        } else {
            i16 = 0;
        }
        di5.l lVar = g1Var.f318179q;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(arrayList.size() - 1));
        }
        g1Var.notifyDataSetChanged();
        di5.l lVar2 = g1Var.f318177o;
        if (lVar2 != null) {
            lVar2.invoke(Integer.valueOf(arrayList.size() - i16));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void g(boolean z16) {
        super.g(z16);
        Object systemService = this.f111497e.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(u().getWindowToken(), 0);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.an3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSingSongAddWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.mx3) {
            this.I.S3(true);
            d0.h(this, false, 1, null);
            Object systemService = this.f111497e.getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(u().getWindowToken(), 0);
            p62.a4 a4Var = p62.a4.f324613a;
            boolean zW4 = ((zd2.v0) this.H.a(zd2.v0.class)).W4();
            yc2.q2[] q2VarArr = yc2.q2.f434343d;
            a4Var.a(zW4, 10, "0");
        } else if (numValueOf != null && numValueOf.intValue() == R.id.mx4) {
            o7 o7Var = new o7(this, view);
            od2.g1 g1Var = this.P;
            g1Var.f318185w = o7Var;
            g1Var.notifyItemChanged(g1Var.f318180r, Boolean.TRUE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSingSongAddWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
