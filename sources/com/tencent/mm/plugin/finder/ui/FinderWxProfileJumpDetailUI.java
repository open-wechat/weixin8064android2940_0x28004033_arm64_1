package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.eo;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderWxProfileJumpDetailUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderWxProfileJumpDetailUI extends MMFinderUI {

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f121148q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f121149r = oh5.h.a(new pj(this));

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f121150s = oh5.h.a(new hj(this));

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f121151t = oh5.h.a(new qj(this));

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f121152u = oh5.h.a(new oj(this));

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e7c;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.o1.a(jz.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(getResources().getString(R.string.ngk, (String) ((oh5.n) this.f121150s).getValue()));
        showActionbarLine();
        setBackBtn(new ij(this));
        setActionbarColor(getResources().getColor(R.color.f35335f));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) findViewById(R.id.m6e);
        View viewFindViewById = findViewById(R.id.im7);
        RecyclerView recyclerView = refreshLoadMoreLayout.getRecyclerView();
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.FinderWxProfileJumpDetailUI.onCreate.2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == sf2.j3.class.getName().hashCode()) {
                    return new eo();
                }
                j42.k.a("FinderWxProfileJumpDetailUI", type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, this.f121148q, true);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = new jj(this);
        recyclerView.setAdapter(wxRecyclerAdapter);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout.setLoadMoreFooter(viewInflate);
        refreshLoadMoreLayout.setEnableRefresh(false);
        refreshLoadMoreLayout.setEnableLoadMore(true);
        refreshLoadMoreLayout.setActionCallback(new lj(this, h0Var, refreshLoadMoreLayout));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderWxProfileJumpDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/FinderWxProfileJumpDetailUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue = ((Number) ((oh5.n) this.f121151t).getValue()).intValue();
        int iIntValue2 = ((Number) ((oh5.n) this.f121149r).getValue()).intValue();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        String str = (String) ((oh5.n) this.f121152u).getValue();
        kotlin.jvm.internal.o.f(str, "<get-reqUsername>(...)");
        new zo.a(iIntValue, iIntValue2, strE, str, (com.tencent.mm.protobuf.g) h0Var.f292782d).j().K(new nj(h0Var, refreshLoadMoreLayout, viewFindViewById, this));
        jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.Wc(this);
        kq1.a aVar2 = (kq1.a) aVar.Ld(this, qq1.c.FinderWxProfileJumpDetailUI);
        aVar2.Rd(this, "WCFinderHistoryCommentViewController");
        oh5.l[] lVarArr = new oh5.l[2];
        lVarArr[0] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[1] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        aVar2.Xd(this, ph5.c1.j(lVarArr));
        aVar2.xd(this, 12, 1, false);
    }
}
