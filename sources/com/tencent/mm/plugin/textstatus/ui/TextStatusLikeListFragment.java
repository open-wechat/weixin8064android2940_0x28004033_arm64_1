package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponentFragment;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0005\u0005\u0006\u0007\b\tB\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment;", "Lcom/tencent/mm/ui/component/UIComponentFragment;", "Lht4/o0;", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/tb", "com/tencent/mm/plugin/textstatus/ui/ub", "com/tencent/mm/plugin/textstatus/ui/vb", "com/tencent/mm/plugin/textstatus/ui/yb", "com/tencent/mm/plugin/textstatus/ui/ac", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextStatusLikeListFragment extends UIComponentFragment implements ht4.o0 {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f163706y = 0;

    /* renamed from: n, reason: collision with root package name */
    public RefreshLoadMoreLayout f163707n;

    /* renamed from: o, reason: collision with root package name */
    public WxRecyclerView f163708o;

    /* renamed from: p, reason: collision with root package name */
    public int f163709p;

    /* renamed from: r, reason: collision with root package name */
    public vb f163711r;

    /* renamed from: t, reason: collision with root package name */
    public l54.e f163713t;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f163710q = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final int[] f163712s = new int[2];

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f163714u = oh5.h.a(new bc(this));

    /* renamed from: v, reason: collision with root package name */
    public int f163715v = -1;

    /* renamed from: w, reason: collision with root package name */
    public final di5.q f163716w = new hc(this);

    /* renamed from: x, reason: collision with root package name */
    public final tw4.t4 f163717x = new ic(this);

    static {
        new ub(null);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return ph5.r0.f327433d;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void T() {
        ie0.a.a("com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V", this);
        super.T();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public void U() {
        ie0.a.a("com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V", this);
        super.U();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusLikeListFragment", "com/tencent/mm/ui/component/UIComponentFragment", "onUserVisibleUnFocused", "()V");
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.czp;
    }

    @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        super.onCreateContextMenu(menu, v16, contextMenuInfo);
        menu.add(0, 0, 0, getString(R.string.f46338t0));
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        vb vbVar = this.f163711r;
        if (vbVar != null) {
            vbVar.c();
        } else {
            kotlin.jvm.internal.o.o("dataLoader");
            throw null;
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        Objects.toString(u0Var);
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        kotlin.jvm.internal.o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.f43464o50);
        int i16 = R.id.dft;
        TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.dft);
        if (textView != null) {
            i16 = R.id.lqa;
            WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewFindViewById, R.id.lqa);
            if (wxRecyclerView != null) {
                RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewFindViewById, R.id.m6e);
                if (refreshLoadMoreLayout != null) {
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewFindViewById;
                    this.f163713t = new l54.e(coordinatorLayout, textView, wxRecyclerView, refreshLoadMoreLayout, coordinatorLayout);
                    super.onViewCreated(view, bundle);
                    Bundle arguments = getArguments();
                    this.f163709p = arguments != null ? arguments.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0) : 0;
                    View viewFindViewById2 = view.findViewById(R.id.m6e);
                    kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                    RefreshLoadMoreLayout refreshLoadMoreLayout2 = (RefreshLoadMoreLayout) viewFindViewById2;
                    this.f163707n = refreshLoadMoreLayout2;
                    refreshLoadMoreLayout2.setActionCallback(new kc(this));
                    View viewFindViewById3 = view.findViewById(R.id.lqa);
                    kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
                    WxRecyclerView wxRecyclerView2 = (WxRecyclerView) viewFindViewById3;
                    this.f163708o = wxRecyclerView2;
                    wxRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
                    ArrayList arrayList = this.f163710q;
                    arrayList.clear();
                    final long j16 = this.f163709p == 0 ? 4L : 3L;
                    WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.textstatus.ui.TextStatusLikeListFragment$buildItemConverts$1
                        @Override // c75.s
                        public c75.r getItemConvert(int type) {
                            return type != 0 ? type != 2 ? type != 4 ? new f54.l(j16, this.this$0.f163716w) : new f54.c(this.this$0.f163716w) : new f54.j(j16, this.this$0.f163716w) : new f54.g();
                        }
                    }, arrayList, false);
                    WxRecyclerView wxRecyclerView3 = this.f163708o;
                    if (wxRecyclerView3 == null) {
                        kotlin.jvm.internal.o.o("rvLikeList");
                        throw null;
                    }
                    wxRecyclerView3.setAdapter(wxRecyclerAdapter);
                    wxRecyclerAdapter.registerAdapterDataObserver(new fc(this));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusLikeListActivity", "initData: scene=" + this.f163709p, null);
                    int i17 = this.f163709p;
                    if (i17 == 0) {
                        Bundle arguments2 = getArguments();
                        if (arguments2 == null || (string = arguments2.getString("status_id")) == null) {
                            string = "";
                        }
                        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f163707n;
                        if (refreshLoadMoreLayout3 == null) {
                            kotlin.jvm.internal.o.o("mRefreshLayout");
                            throw null;
                        }
                        yb ybVar = new yb(string, wxRecyclerAdapter, refreshLoadMoreLayout3);
                        this.f163711r = ybVar;
                        ybVar.b();
                    } else if (i17 == 1) {
                        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f163707n;
                        if (refreshLoadMoreLayout4 == null) {
                            kotlin.jvm.internal.o.o("mRefreshLayout");
                            throw null;
                        }
                        ac acVar = new ac(wxRecyclerAdapter, refreshLoadMoreLayout4);
                        this.f163711r = acVar;
                        acVar.b();
                        RefreshLoadMoreLayout refreshLoadMoreLayout5 = this.f163707n;
                        if (refreshLoadMoreLayout5 == null) {
                            kotlin.jvm.internal.o.o("mRefreshLayout");
                            throw null;
                        }
                        refreshLoadMoreLayout5.setEnableRefresh(false);
                    } else if (i17 == 2 || i17 == 3) {
                        RefreshLoadMoreLayout refreshLoadMoreLayout6 = this.f163707n;
                        if (refreshLoadMoreLayout6 == null) {
                            kotlin.jvm.internal.o.o("mRefreshLayout");
                            throw null;
                        }
                        tb tbVar = new tb(wxRecyclerAdapter, refreshLoadMoreLayout6);
                        this.f163711r = tbVar;
                        tbVar.b();
                        RefreshLoadMoreLayout refreshLoadMoreLayout7 = this.f163707n;
                        if (refreshLoadMoreLayout7 == null) {
                            kotlin.jvm.internal.o.o("mRefreshLayout");
                            throw null;
                        }
                        refreshLoadMoreLayout7.setEnableRefresh(false);
                    }
                    r44.f0.f341985a.v();
                    int i18 = this.f163709p;
                    if (i18 == 1 || i18 == 2 || i18 == 3) {
                        if (arrayList.size() > 0) {
                            Context context = getContext();
                            MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
                            if (mMActivity != null) {
                                mMActivity.addTextOptionMenu(0, getString(R.string.f46324sl), new dc(this));
                            }
                        }
                        WxRecyclerView wxRecyclerView4 = this.f163708o;
                        if (wxRecyclerView4 != null) {
                            wxRecyclerView4.P(new ec(this));
                            return;
                        } else {
                            kotlin.jvm.internal.o.o("rvLikeList");
                            throw null;
                        }
                    }
                    return;
                }
                i16 = R.id.m6e;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
