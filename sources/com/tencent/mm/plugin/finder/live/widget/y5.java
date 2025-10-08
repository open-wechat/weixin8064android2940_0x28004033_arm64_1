package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class y5 extends d0 implements View.OnClickListener {
    public final tb2.e H;
    public final p62.j0 I;

    /* renamed from: J */
    public TextView f113680J;
    public TextView K;
    public WxRecyclerView L;
    public View M;
    public CheckBox N;
    public TextView P;
    public ProgressBar Q;
    public final od2.r R;
    public final androidx.recyclerview.widget.f1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(Context context, tb2.e liveData, p62.j0 j0Var) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.H = liveData;
        this.I = j0Var;
        this.R = new od2.r();
        this.S = new androidx.recyclerview.widget.f1(new w5(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        TextView textView = (TextView) rootView.findViewById(R.id.jyu);
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        this.f113680J = (TextView) rootView.findViewById(R.id.jyn);
        this.K = (TextView) rootView.findViewById(R.id.jyr);
        this.L = (WxRecyclerView) rootView.findViewById(R.id.jyt);
        this.M = rootView.findViewById(R.id.elu);
        this.N = (CheckBox) rootView.findViewById(R.id.jyo);
        this.P = (TextView) rootView.findViewById(R.id.jyq);
        this.Q = (ProgressBar) rootView.findViewById(R.id.jys);
        TextView textView2 = this.f113680J;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        TextView textView3 = this.K;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        CheckBox checkBox = this.N;
        if (checkBox != null) {
            checkBox.setOnClickListener(this);
        }
        TextView textView4 = this.P;
        if (textView4 != null) {
            textView4.setOnClickListener(this);
        }
        od2.r rVar = this.R;
        rVar.f318510o = new v5(this, rVar);
        WxRecyclerView wxRecyclerView = this.L;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(rVar);
            wxRecyclerView.setLayoutManager(new LinearLayoutManager(wxRecyclerView.getContext()));
            this.S.h(wxRecyclerView);
        }
    }

    public final void Q(boolean z16) {
        if (z16) {
            TextView textView = this.P;
            if (textView != null) {
                textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0));
                return;
            }
            return;
        }
        TextView textView2 = this.P;
        if (textView2 != null) {
            textView2.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_2));
        }
    }

    public final void R(boolean z16) {
        if (z16) {
            ProgressBar progressBar = this.Q;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            WxRecyclerView wxRecyclerView = this.L;
            if (wxRecyclerView != null) {
                wxRecyclerView.setVisibility(4);
            }
            View view = this.M;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicEditWidget", "setLoadingState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicEditWidget", "setLoadingState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ProgressBar progressBar2 = this.Q;
        if (progressBar2 != null) {
            progressBar2.setVisibility(8);
        }
        WxRecyclerView wxRecyclerView2 = this.L;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setVisibility(0);
        }
        View view2 = this.M;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicEditWidget", "setLoadingState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicEditWidget", "setLoadingState", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void S(boolean z16, d0 d0Var) {
        if (!z16) {
            Iterator it = this.R.f318505g.iterator();
            while (it.hasNext()) {
                ((qb2.be) it.next()).f334210e = false;
            }
            d0.h(this, false, 1, null);
            return;
        }
        qb2.p pVarN3 = ((zd2.v0) this.H.a(zd2.v0.class)).N3();
        StringBuilder sb6 = new StringBuilder("isMusicInfoComplete musicSize:");
        ArrayList arrayList = pVarN3.f334755f;
        sb6.append(arrayList.size());
        sb6.append(", songIdSize:");
        sb6.append(pVarN3.f334754e.size());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", sb6.toString(), null);
        if (arrayList.size() == pVarN3.f334754e.size()) {
            d0.J(this, d0Var, false, 0, 6, null);
            T();
            return;
        }
        R(true);
        p62.j0 j0Var = this.I;
        if (j0Var != null) {
            p62.l0.w0(j0Var, true, null, new x5(this, d0Var), 2, null);
        }
    }

    public final void T() {
        CheckBox checkBox = this.N;
        if (checkBox != null) {
            checkBox.setChecked(false);
        }
        Q(false);
        R(false);
        tb2.e eVar = this.H;
        Iterator it = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334755f.iterator();
        while (it.hasNext()) {
            ((qb2.be) it.next()).f334210e = false;
        }
        List songIdList = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334754e;
        ArrayList dataList = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334755f;
        qb2.be beVarD = ((zd2.v0) eVar.a(zd2.v0.class)).N3().d();
        od2.r rVar = this.R;
        rVar.getClass();
        kotlin.jvm.internal.o.g(songIdList, "songIdList");
        kotlin.jvm.internal.o.g(dataList, "dataList");
        ArrayList arrayList = rVar.f318506h;
        arrayList.clear();
        arrayList.add(rVar.f318507i);
        List list = rVar.f318504f;
        list.clear();
        list.addAll(songIdList);
        ArrayList arrayList2 = rVar.f318505g;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        arrayList2.addAll(dataList);
        rVar.f318508m = beVarD;
        rVar.f318509n = beVarD;
        rVar.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.amh;
    }

    /* JADX WARN: Removed duplicated region for block: B:289:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0200 A[SYNTHETIC] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r26) {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.y5.onClick(android.view.View):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
