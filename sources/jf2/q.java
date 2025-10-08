package jf2;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import bv4.n0;
import c75.r;
import c75.s;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.pm;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$FinderMemberCardListLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import d05.z;
import j42.k;
import lq1.v;
import ph5.c1;
import s65.a1;
import sf2.e3;

/* loaded from: classes2.dex */
public final class q extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final i f279649d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f279649d = new i(new FinderMemberCardListContract$FinderMemberCardListLoader());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        i iVar = this.f279649d;
        FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader = iVar.f279627d;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        finderMemberCardListContract$FinderMemberCardListLoader.setContextObj(jzVar != null ? jzVar.J3() : null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        p pVar = new p((MMActivity) activity, iVar, getRootView());
        iVar.f279628e = pVar;
        s sVar = new s() { // from class: com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$MemberCardListPresenter$onAttach$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type == e3.class.getName().hashCode()) {
                    return new pm();
                }
                k.a("Finder.FinderMemberCardListContract", type);
                return new l2();
            }
        };
        FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader2 = iVar.f279627d;
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, finderMemberCardListContract$FinderMemberCardListLoader2.getDataListJustForAdapter(), false);
        wxRecyclerAdapter.f20416o = new g(iVar);
        iVar.f279629f = wxRecyclerAdapter;
        WxRecyclerView wxRecyclerView = pVar.f279645e;
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(wxRecyclerView.getRootView().getContext()));
        wxRecyclerView.setAdapter(pVar.f279642b.c());
        pVar.f279644d.setActionCallback(new j(pVar));
        a1.h(wxRecyclerView, new k());
        wxRecyclerView.N(new l(pVar));
        a1.g(wxRecyclerView, new m());
        pVar.a(true);
        pVar.f279643c.postDelayed(new n(pVar), 300L);
        finderMemberCardListContract$FinderMemberCardListLoader2.f114233d = new h(iVar);
        Dispatcher.register$default(finderMemberCardListContract$FinderMemberCardListLoader2, iVar.e().f279648h, false, 2, null);
        AppCompatActivity context2 = getActivity();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) z.f207384a.a(context2).a(jz.class) : null;
        ((kq1.a) ((v) n0.c(v.class))).Ld(getFragment(), qq1.c.FinderMemberCardListUI);
        ((kq1.a) ((v) n0.c(v.class))).ae(getFragment(), 12, 27010);
        v vVar = (v) n0.c(v.class);
        Fragment fragment = getFragment();
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("finder_tab_context_id", jzVar2 != null ? jzVar2.f126836q : null);
        lVarArr[1] = new oh5.l("finder_context_id", jzVar2 != null ? jzVar2.f126832o : null);
        lVarArr[2] = new oh5.l("behaviour_session_id", jzVar2 != null ? jzVar2.f126833p : null);
        lVarArr[3] = new oh5.l("tabtype", "\u4f1a\u5458\u4e13\u533a");
        ((kq1.a) vVar).Xd(fragment, c1.j(lVarArr));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f279649d.onDetach();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f279649d = new i(new FinderMemberCardListContract$FinderMemberCardListLoader());
    }
}
