package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class u7 extends d0 implements View.OnClickListener {
    public final tb2.e H;
    public final k72.f I;

    /* renamed from: J */
    public final String f113292J;
    public TextView K;
    public TextView L;
    public WxRecyclerView M;
    public FrameLayout N;
    public View P;
    public CheckBox Q;
    public TextView R;
    public final od2.j1 S;
    public final androidx.recyclerview.widget.f1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(Context context, tb2.e liveData, k72.f controller) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.H = liveData;
        this.I = controller;
        this.f113292J = "FinderLiveAnchorMusicEditWidget";
        this.S = new od2.j1(liveData);
        this.T = new androidx.recyclerview.widget.f1(new r7(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.K = (TextView) rootView.findViewById(R.id.mxa);
        this.L = (TextView) rootView.findViewById(R.id.mxe);
        this.M = (WxRecyclerView) rootView.findViewById(R.id.mxi);
        this.N = (FrameLayout) rootView.findViewById(R.id.mxg);
        this.P = rootView.findViewById(R.id.emt);
        this.Q = (CheckBox) rootView.findViewById(R.id.mxb);
        this.R = (TextView) rootView.findViewById(R.id.mxd);
        View viewFindViewById = rootView.findViewById(R.id.mxj);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        com.tencent.mm.ui.sj.a((TextView) viewFindViewById);
        TextView textView = this.K;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.L;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        CheckBox checkBox = this.Q;
        if (checkBox != null) {
            checkBox.setOnClickListener(this);
        }
        TextView textView3 = this.R;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        od2.j1 j1Var = this.S;
        j1Var.f318286h = new q7(this, j1Var);
        WxRecyclerView wxRecyclerView = this.M;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(j1Var);
        }
        if (wxRecyclerView != null) {
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(this.f111497e));
        }
        if (Q()) {
            return;
        }
        this.T.h(wxRecyclerView);
    }

    public final boolean Q() {
        return ((zd2.v0) this.H.a(zd2.v0.class)).W4();
    }

    public final void R(boolean z16) {
        if (z16) {
            TextView textView = this.R;
            if (textView != null) {
                textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0));
                return;
            }
            return;
        }
        TextView textView2 = this.R;
        if (textView2 != null) {
            textView2.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_2));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void f() {
        CheckBox checkBox = this.Q;
        if (checkBox != null) {
            checkBox.setChecked(false);
        }
        R(false);
        if (Q()) {
            FrameLayout frameLayout = this.N;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        } else {
            FrameLayout frameLayout2 = this.N;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        tb2.e eVar = this.H;
        Iterator it = ((zd2.e6) eVar.a(zd2.e6.class)).f443751f.f334879b.iterator();
        while (it.hasNext()) {
            ((qb2.ee) it.next()).f334314d = false;
        }
        List listA = ((zd2.e6) eVar.a(zd2.e6.class)).f443751f.a();
        qb2.ee eeVarC = ((zd2.e6) eVar.a(zd2.e6.class)).f443751f.c();
        od2.j1 j1Var = this.S;
        j1Var.getClass();
        ArrayList arrayList = j1Var.f318284f;
        arrayList.clear();
        arrayList.addAll(listA);
        j1Var.f318285g = eeVarC;
        j1Var.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.an9;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSingSongEditWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        k72.f fVar = this.I;
        tb2.e eVar = this.H;
        if (numValueOf != null && numValueOf.intValue() == R.id.mxa) {
            fVar.S3(true);
            d0.h(this, false, 1, null);
            p62.a4 a4Var = p62.a4.f324613a;
            boolean zW4 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
            yc2.q2[] q2VarArr = yc2.q2.f434343d;
            a4Var.a(zW4, 10, "0");
        } else {
            od2.j1 j1Var = this.S;
            if (numValueOf != null && numValueOf.intValue() == R.id.mxe) {
                fVar.R3(false);
                d0.h(this, false, 1, null);
                j1Var.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = j1Var.f318284f.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((qb2.ee) it.next()).f334311a);
                }
                long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
                long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
                String userName = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n;
                t7 t7Var = new t7(this);
                Object context = this.f111497e;
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(userName, "userName");
                ma5.g gVarJ = new rb2.l2(arrayList2, System.currentTimeMillis(), j16, j17, userName, null, 32, null).j();
                gVarJ.K(new jd2.b(t7Var));
                if (context instanceof MMActivity) {
                    gVarJ.m((c65.b) context);
                }
            } else if (numValueOf != null && numValueOf.intValue() == R.id.mxb) {
                CheckBox checkBox = this.Q;
                if (checkBox != null && checkBox.isChecked()) {
                    Iterator it5 = j1Var.f318284f.iterator();
                    while (it5.hasNext()) {
                        ((qb2.ee) it5.next()).f334314d = true;
                    }
                    R(true);
                } else {
                    Iterator it6 = j1Var.f318284f.iterator();
                    while (it6.hasNext()) {
                        ((qb2.ee) it6.next()).f334314d = false;
                    }
                    R(false);
                }
                j1Var.notifyDataSetChanged();
            } else if (numValueOf != null && numValueOf.intValue() == R.id.mxd) {
                String str = j1Var.f318283e;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = j1Var.f318284f;
                try {
                    try {
                        Iterator it7 = arrayList4.iterator();
                        kotlin.jvm.internal.o.f(it7, "iterator(...)");
                        boolean z16 = false;
                        while (it7.hasNext()) {
                            Object next = it7.next();
                            kotlin.jvm.internal.o.f(next, "next(...)");
                            qb2.ee eeVar = (qb2.ee) next;
                            if (eeVar.f334314d) {
                                it7.remove();
                                arrayList3.add(eeVar);
                                String str2 = eeVar.f334311a;
                                qb2.ee eeVar2 = j1Var.f318285g;
                                if (kotlin.jvm.internal.o.b(str2, eeVar2 != null ? eeVar2.f334311a : null)) {
                                    z16 = true;
                                }
                            }
                        }
                        if (z16) {
                            j1Var.f318285g = null;
                        }
                        arrayList4.removeAll(arrayList3);
                        com.tencent.mm.sdk.platformtools.m2.j(str, "curPlayItem:" + j1Var.f318285g, null);
                        j1Var.v(arrayList4, "deletesongItems");
                    } catch (Exception e16) {
                        j42.c.a(e16, str + ",deletesongItems:");
                    }
                } catch (Throwable unused) {
                }
                j1Var.notifyDataSetChanged();
                R(false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorSingSongEditWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
