package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderDataLoader;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class r0 extends UIComponent {

    /* renamed from: s, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.u2 f127568s = new com.tencent.mm.sdk.platformtools.u2(6);

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f127569d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f127570e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f127571f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f127572g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f127573h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f127574i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f127575m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f127576n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f127577o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f127578p;

    /* renamed from: q, reason: collision with root package name */
    public final FinderDataLoader f127579q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f127580r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127569d = oh5.h.a(new q0(this));
        this.f127570e = oh5.h.a(new o0(this));
        this.f127571f = oh5.h.a(new c0(this));
        this.f127572g = oh5.h.a(new m0(this));
        this.f127573h = oh5.h.a(new z(this));
        this.f127574i = oh5.h.a(new n0(this));
        this.f127575m = oh5.h.a(new a0(this));
        this.f127576n = new ArrayList();
        this.f127577o = oh5.h.a(new b0(this));
        this.f127578p = oh5.h.a(new p0(this));
        this.f127579q = new FinderDataLoader(null, 1, null);
    }

    public static final y32.b B3(r0 r0Var) {
        return (y32.b) ((oh5.n) r0Var.f127569d).getValue();
    }

    public final String C3() {
        return (String) ((oh5.n) this.f127577o).getValue();
    }

    public final int D3() {
        return ((Number) ((oh5.n) this.f127578p).getValue()).intValue();
    }

    public final void E3(boolean z16, boolean z17, boolean z18) {
        oh5.g gVar = this.f127575m;
        oh5.g gVar2 = this.f127571f;
        oh5.g gVar3 = this.f127574i;
        oh5.g gVar4 = this.f127573h;
        if (z18) {
            ((FrameLayout) ((oh5.n) gVar4).getValue()).setVisibility(0);
            getRlLayout().setVisibility(8);
            ((TextView) ((oh5.n) gVar3).getValue()).setVisibility(8);
            ((ProgressBar) ((oh5.n) gVar2).getValue()).setVisibility(0);
            ((TextView) ((oh5.n) gVar).getValue()).setVisibility(8);
            return;
        }
        if (!z16) {
            ((FrameLayout) ((oh5.n) gVar4).getValue()).setVisibility(0);
            getRlLayout().setVisibility(8);
            ((TextView) ((oh5.n) gVar3).getValue()).setVisibility(0);
            ((ProgressBar) ((oh5.n) gVar2).getValue()).setVisibility(8);
            ((TextView) ((oh5.n) gVar).getValue()).setVisibility(8);
            return;
        }
        ((FrameLayout) ((oh5.n) gVar4).getValue()).setVisibility(8);
        getRlLayout().setVisibility(0);
        if (z17) {
            return;
        }
        ((TextView) ((oh5.n) gVar3).getValue()).setVisibility(8);
        ((ProgressBar) ((oh5.n) gVar2).getValue()).setVisibility(8);
        ((TextView) ((oh5.n) gVar).getValue()).setVisibility(0);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.add;
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) ((oh5.n) this.f127570e).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        getContext().finish();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View view;
        View viewFindViewById;
        View view2;
        WeImageView weImageView;
        View view3;
        View viewFindViewById2;
        View view4;
        TextView textView;
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.setMMTitle(D3() == 2 ? R.string.cht : R.string.chu);
            mMActivity.setBackBtn(new d0(this));
            mMActivity.hideActionbarLine();
        }
        String strC3 = C3();
        kotlin.jvm.internal.o.f(strC3, "<get-finderUsername>(...)");
        if (strC3.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.AccountRecommendListUIC", "finderUsername is null", null);
            getContext().finish();
            return;
        }
        oh5.g gVar = this.f127572g;
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        List list = (List) f127568s.get(C3());
        ArrayList arrayList = this.f127576n;
        if (list != null) {
            List list2 = list.isEmpty() ^ true ? list : null;
            if (list2 != null) {
                arrayList.addAll(list2);
            }
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderAccountRecommendListUIC$onCreate$adapter$1
            @Override // c75.s
            public w getItemConvert(int type) {
                return new w();
            }
        }, arrayList, false);
        if (!arrayList.isEmpty()) {
            wxRecyclerAdapter.notifyDataSetChanged();
            E3(true, true, false);
        } else {
            E3(false, false, true);
        }
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).setAdapter(wxRecyclerAdapter);
        i75.c loadMoreFooter = getRlLayout().getLoadMoreFooter();
        if (loadMoreFooter != null && (view4 = loadMoreFooter.getView()) != null && (textView = (TextView) view4.findViewById(R.id.ili)) != null) {
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
        i75.c loadMoreFooter2 = getRlLayout().getLoadMoreFooter();
        if (loadMoreFooter2 != null && (view3 = loadMoreFooter2.getView()) != null && (viewFindViewById2 = view3.findViewById(R.id.i0a)) != null) {
            viewFindViewById2.setBackgroundColor(viewFindViewById2.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
        i75.c loadMoreFooter3 = getRlLayout().getLoadMoreFooter();
        if (loadMoreFooter3 != null && (view2 = loadMoreFooter3.getView()) != null && (weImageView = (WeImageView) view2.findViewById(R.id.bdv)) != null) {
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
        i75.c loadMoreFooter4 = getRlLayout().getLoadMoreFooter();
        if (loadMoreFooter4 != null && (view = loadMoreFooter4.getView()) != null && (viewFindViewById = view.findViewById(R.id.m3v)) != null) {
            viewFindViewById.setBackgroundColor(viewFindViewById.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
        FinderRefreshLayout rlLayout = getRlLayout();
        g75.a aVar = new g75.a();
        aVar.f236599a = 0.5f;
        aVar.f236600b = 300;
        aVar.f236601c = true;
        aVar.f236603e = true;
        aVar.f236604f = true;
        aVar.f236605g = true;
        aVar.f236606h = true;
        aVar.f236607i = false;
        aVar.f236608j = true;
        aVar.f236609k = true;
        aVar.f236610l = false;
        aVar.f236611m = false;
        aVar.f236612n = false;
        aVar.f236613o = true;
        aVar.f236614p = false;
        aVar.f236615q = false;
        rlLayout.setCommonConfig(aVar);
        getRlLayout().setOnSimpleAction(new l0(this));
        wxRecyclerAdapter.f20416o = new e0(this);
        k75.c cVar = getRlLayout().onSimpleAction;
        if (cVar != null) {
            cVar.a(false);
        }
    }
}
