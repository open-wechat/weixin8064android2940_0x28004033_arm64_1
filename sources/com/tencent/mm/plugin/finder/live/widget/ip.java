package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class ip extends d0 {
    public final oh5.g H;
    public final oh5.g I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip(Context context) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = oh5.h.a(new gp(context));
        this.I = oh5.h.a(new fp(context));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        oh5.g gVar = this.I;
        com.tencent.mm.plugin.finder.live.viewmodel.s1 s1Var = (com.tencent.mm.plugin.finder.live.viewmodel.s1) ((oh5.n) gVar).getValue();
        if (s1Var != null) {
            View viewFindViewById = rootView.findViewById(R.id.iim);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            s1Var.f110925h = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = rootView.findViewById(R.id.llz);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            s1Var.f110926i = (RecyclerView) viewFindViewById2;
            View viewFindViewById3 = rootView.findViewById(R.id.eyq);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            s1Var.f110927m = (EditText) viewFindViewById3;
            RecyclerView recyclerView = s1Var.f110926i;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            recyclerView.setLayoutManager(new GridLayoutManager(s1Var.f110921d, 4));
            RecyclerView recyclerView2 = s1Var.f110926i;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            od2.c cVar = s1Var.f110930p;
            recyclerView2.setAdapter(cVar);
            cVar.f318034e = new com.tencent.mm.plugin.finder.live.viewmodel.o1(s1Var);
            RecyclerView recyclerView3 = s1Var.f110926i;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            recyclerView3.N(new com.tencent.mm.plugin.finder.live.viewmodel.p1(s1Var));
            RecyclerView recyclerView4 = s1Var.f110926i;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            s65.a1.g(recyclerView4, new com.tencent.mm.plugin.finder.live.viewmodel.q1());
        }
        com.tencent.mm.plugin.finder.live.viewmodel.s1 s1Var2 = (com.tencent.mm.plugin.finder.live.viewmodel.s1) ((oh5.n) gVar).getValue();
        oh5.g gVar2 = this.H;
        if (s1Var2 != null) {
            s1Var2.f110931q = (com.tencent.mm.plugin.finder.live.viewmodel.e2) ((oh5.n) gVar2).getValue();
        }
        com.tencent.mm.plugin.finder.live.viewmodel.e2 e2Var = (com.tencent.mm.plugin.finder.live.viewmodel.e2) ((oh5.n) gVar2).getValue();
        if (e2Var != null) {
            e2Var.f110603e = rootView.findViewById(R.id.goo);
            e2Var.f110604f = rootView.findViewById(R.id.gor);
            e2Var.f110605g = (WxRefreshLayout) rootView.findViewById(R.id.m6e);
            e2Var.f110606h = (RecyclerView) rootView.findViewById(R.id.eyw);
            e2Var.f110608m = rootView.findViewById(R.id.eyo);
            e2Var.f110609n = (EditText) rootView.findViewById(R.id.eyq);
            e2Var.f110610o = (TextView) rootView.findViewById(R.id.eyr);
            e2Var.f110611p = rootView.findViewById(R.id.eyv);
            View viewFindViewById4 = rootView.findViewById(R.id.pni);
            e2Var.f110607i = viewFindViewById4;
            if (viewFindViewById4 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC", "initView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC", "initView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view = e2Var.f110604f;
            if (view != null) {
                view.post(new com.tencent.mm.plugin.finder.live.viewmodel.u1(e2Var));
            }
            View view2 = e2Var.f110604f;
            if (view2 != null) {
                view2.setOnClickListener(new com.tencent.mm.plugin.finder.live.viewmodel.v1(e2Var));
            }
            WxRefreshLayout wxRefreshLayout = e2Var.f110605g;
            if (wxRefreshLayout != null) {
                wxRefreshLayout.setOnSimpleAction(new com.tencent.mm.plugin.finder.live.viewmodel.w1(e2Var));
            }
            RecyclerView recyclerView5 = e2Var.f110606h;
            if (recyclerView5 != null) {
                recyclerView5.setLayoutManager(new LinearLayoutManager(e2Var.f110602d));
            }
            RecyclerView recyclerView6 = e2Var.f110606h;
            od2.f fVar = e2Var.f110617v;
            if (recyclerView6 != null) {
                recyclerView6.setAdapter(fVar);
            }
            RecyclerView recyclerView7 = e2Var.f110606h;
            if (recyclerView7 != null) {
                s65.a1.g(recyclerView7, new com.tencent.mm.plugin.finder.live.viewmodel.x1());
            }
            EditText editText = e2Var.f110609n;
            if (editText != null) {
                editText.addTextChangedListener(new com.tencent.mm.plugin.finder.live.viewmodel.y1(e2Var));
            }
            EditText editText2 = e2Var.f110609n;
            if (editText2 != null) {
                editText2.postDelayed(new com.tencent.mm.plugin.finder.live.viewmodel.z1(e2Var), 128L);
            }
            EditText editText3 = e2Var.f110609n;
            if (editText3 != null) {
                editText3.setOnClickListener(com.tencent.mm.plugin.finder.live.viewmodel.a2.f110480d);
            }
            View view3 = e2Var.f110608m;
            if (view3 != null) {
                view3.setOnClickListener(new com.tencent.mm.plugin.finder.live.viewmodel.b2(e2Var));
            }
            fVar.f318106e = new com.tencent.mm.plugin.finder.live.viewmodel.c2(e2Var);
        }
        com.tencent.mm.plugin.finder.live.viewmodel.e2 e2Var2 = (com.tencent.mm.plugin.finder.live.viewmodel.e2) ((oh5.n) gVar2).getValue();
        if (e2Var2 != null) {
            e2Var2.f110618w = (com.tencent.mm.plugin.finder.live.viewmodel.s1) ((oh5.n) gVar).getValue();
        }
        com.tencent.mm.plugin.finder.live.viewmodel.e2 e2Var3 = (com.tencent.mm.plugin.finder.live.viewmodel.e2) ((oh5.n) gVar2).getValue();
        if (e2Var3 != null) {
            e2Var3.f110619x = new hp(this);
        }
        M(this.f111497e.getDrawable(R.drawable.clh));
        P();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View i() {
        WeImageView weImageView = new WeImageView(this.f111497e);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_9));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 12), is4.a.b(weImageView.getContext(), 24)));
        weImageView.setImageResource(R.raw.icons_outlined_back);
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.ajv;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        String string = this.f111497e.getString(R.string.kei);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
