package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveMultiNoticeListFooter;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class m8 extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final String H;
    public g32.w0 I;

    /* renamed from: J, reason: collision with root package name */
    public FinderContact f110126J;
    public List K;
    public TextView L;
    public View M;
    public View N;
    public di5.l P;
    public od2.p6 Q;
    public WxRecyclerView R;
    public WxRefreshLayout S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(Context context) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = "Finder.FinderLiveMultiNoticeView";
    }

    public static void Q(m8 m8Var, boolean z16, String str, String str2, int i16, int i17, Object obj) {
        String str3 = (i17 & 4) != 0 ? "" : str2;
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        g32.w0 w0Var = m8Var.I;
        if (w0Var != null) {
            w0Var.e();
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(0);
        linkedList.add(1);
        g32.w0 w0Var2 = new g32.w0(null, null, str3, i18, null, null, null, null, 0, null, linkedList, com.tencent.mm.plugin.appbrand.jsapi.ac.CTRL_INDEX, null);
        ma5.g gVarJ = w0Var2.j();
        Context context = m8Var.f111497e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) context);
        gVarJ.K(new l8(m8Var, z16));
        m8Var.I = w0Var2;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        TextView textView = (TextView) rootView.findViewById(R.id.f41274fc4);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        this.L = textView;
        View viewFindViewById = rootView.findViewById(R.id.f41092ej2);
        this.M = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new g8(this, viewFindViewById, rootView));
        }
        View viewFindViewById2 = rootView.findViewById(R.id.fbu);
        viewFindViewById2.setOnClickListener(new h8(this));
        md2.k4.b3(md2.k4.f304092a, viewFindViewById2, 0, 0, 6, null);
        this.N = viewFindViewById2;
        this.Q = new od2.p6(new i8(this), new j8(this));
        WxRecyclerView wxRecyclerView = (WxRecyclerView) rootView.findViewById(R.id.f41273fc3);
        Context context = rootView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        wxRecyclerView.setLayoutManager(new FinderLinearLayoutManager(context));
        wxRecyclerView.setAdapter(this.Q);
        this.R = wxRecyclerView;
        WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) rootView.findViewById(R.id.f42876lr1);
        wxRefreshLayout.setPadding(0, 0, 0, oj.j(wxRefreshLayout.getContext()));
        wxRefreshLayout.D(new FinderLiveMultiNoticeListFooter(wxRefreshLayout.getContext(), null));
        wxRefreshLayout.setOnSimpleAction(new k8(this));
        this.S = wxRefreshLayout;
        WxRecyclerView wxRecyclerView2 = this.R;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setVisibility(0);
        }
        View view = this.N;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveMultiNoticeWidget", "initView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveMultiNoticeWidget", "initView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.axo;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
