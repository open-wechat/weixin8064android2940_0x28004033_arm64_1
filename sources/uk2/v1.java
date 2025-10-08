package uk2;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveMultiNoticeListFooter;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import wq4.q52;
import wq4.vm1;

/* loaded from: classes3.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f373867a;

    /* renamed from: b, reason: collision with root package name */
    public final String f373868b;

    /* renamed from: c, reason: collision with root package name */
    public final View f373869c;

    /* renamed from: d, reason: collision with root package name */
    public final WxRefreshLayout f373870d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f373871e;

    /* renamed from: f, reason: collision with root package name */
    public String f373872f;

    /* renamed from: g, reason: collision with root package name */
    public final vk2.p1 f373873g;

    public v1(ViewGroup root, tb2.e buContext) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f373867a = buContext;
        this.f373868b = "FinderLiveShoppingParingTab";
        this.f373869c = root.findViewById(R.id.t2l);
        RecyclerView recyclerView = (RecyclerView) root.findViewById(R.id.t2k);
        WxRefreshLayout wxRefreshLayout = (WxRefreshLayout) root.findViewById(R.id.tlt);
        this.f373870d = wxRefreshLayout;
        vk2.p1 p1Var = new vk2.p1();
        this.f373873g = p1Var;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(root.getContext());
        recyclerView.setAdapter(p1Var);
        recyclerView.setLayoutManager(linearLayoutManager);
        wxRefreshLayout.setOnSimpleAction(new t1(this));
        wxRefreshLayout.D(new FinderLiveMultiNoticeListFooter(root.getContext(), null));
    }

    public final void a(boolean z16) {
        q52 q52Var = new q52();
        tb2.e eVar = this.f373867a;
        q52Var.set(3, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        vm1 vm1Var = new vm1();
        vm1Var.set(0, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444313m));
        vm1Var.set(1, Long.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0)));
        vm1Var.set(2, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        vm1Var.set(3, z16 ? null : this.f373872f);
        new i62.k0("/cgi-bin/mmbiz-bin/finderlivegetpairingtab", 21384, vm1Var, q52Var, null).j().K(new u1(z16, this));
    }
}
