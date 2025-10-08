package j52;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.kh;
import com.tencent.mm.plugin.finder.feed.lh;
import com.tencent.mm.plugin.finder.feed.nh;
import com.tencent.mm.plugin.finder.feed.ph;
import com.tencent.mm.plugin.finder.feed.qh;
import com.tencent.mm.plugin.finder.feed.rh;
import com.tencent.mm.plugin.finder.feed.sh;
import com.tencent.mm.plugin.finder.feed.th;
import com.tencent.mm.plugin.finder.feed.uh;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveMentionsUI;
import com.tencent.mm.plugin.finder.feed.wh;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class w1 extends UIComponent implements lh {

    /* renamed from: d, reason: collision with root package name */
    public kh f277281d;

    /* renamed from: e, reason: collision with root package name */
    public wh f277282e;

    /* renamed from: f, reason: collision with root package name */
    public final String f277283f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f277283f = "FinderLiveMentionNotifyUIC." + hashCode();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e4t;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        kh khVar;
        if (getActivity() instanceof FinderLiveMentionsUI) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveMentionsUI");
            khVar = ((FinderLiveMentionsUI) activity).f103592s;
        } else {
            khVar = null;
        }
        this.f277281d = khVar;
        if (khVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f277283f, "initView presenter is null", null);
            return;
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        View rootView = getRootView();
        kh khVar2 = this.f277281d;
        kotlin.jvm.internal.o.d(khVar2);
        final wh whVar = new wh((MMActivity) activity2, rootView, khVar2, this);
        kh khVar3 = this.f277281d;
        kotlin.jvm.internal.o.d(khVar3);
        khVar3.f101333m = whVar;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyPresenter", "onAttach " + khVar3.f101328e, null);
        View view = whVar.f105126h;
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e);
        whVar.f105129n = refreshLoadMoreLayout;
        if (whVar.f105124f) {
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.setEnableRefresh(false);
                refreshLoadMoreLayout.setLimitTopRequest(((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.ane)) - ((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36474bu)));
                refreshLoadMoreLayout.setRefreshTargetY(((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36539dj)) - ((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.ane)));
                refreshLoadMoreLayout.setDamping(1.85f);
                whVar.f105130o = (MMProcessBar) view.findViewById(R.id.m6l);
                refreshLoadMoreLayout.setActionCallback(new ph(refreshLoadMoreLayout, whVar));
                refreshLoadMoreLayout.setOverCallback(whVar);
            }
        } else if (refreshLoadMoreLayout != null) {
            refreshLoadMoreLayout.setEnableRefresh(false);
        }
        MMActivity mMActivity = whVar.f105125g;
        new o55.r(mMActivity);
        View viewFindViewById = view.findViewById(R.id.kge);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        whVar.f105128m = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity));
        TextView textView = (TextView) view.findViewById(R.id.kgf);
        whVar.f105131p = textView;
        if (textView != null) {
            textView.setOnClickListener(new qh(whVar));
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderLiveMentionNotifyContract$NotifyViewCallback$initView$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                kh khVar4 = whVar.f105122d;
                int i16 = khVar4.f101327d;
                if (i16 == 2) {
                    d52.a[] aVarArr = d52.a.f208195d;
                    if (type == 2) {
                        return new com.tencent.mm.plugin.finder.convert.zk(new com.tencent.mm.plugin.finder.convert.al(i16, khVar4.f101328e));
                    }
                    j42.k.a("FinderLiveMention.NotifyViewCallback", type);
                    return new com.tencent.mm.plugin.finder.convert.yk();
                }
                com.tencent.mm.sdk.platformtools.m2.s("FinderLiveMention.NotifyViewCallback", "Not support scene " + whVar.f105122d + ".finderViewScene", null);
                return new com.tencent.mm.plugin.finder.convert.yk();
            }
        }, whVar.f105122d.f101335o, true);
        whVar.f105127i = wxRecyclerAdapter;
        wxRecyclerAdapter.E = new rh();
        RecyclerView recyclerView2 = whVar.f105128m;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.setAdapter(wxRecyclerAdapter);
        WxRecyclerAdapter wxRecyclerAdapter2 = whVar.f105127i;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.f20416o = new sh(whVar);
        }
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.f20415n = new th(whVar);
        }
        RecyclerView recyclerView3 = whVar.f105128m;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        s65.a1.g(recyclerView3, new uh(whVar));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyViewCallback", "initRefresh.", null);
        ah0.v.T(200L, new nh(whVar));
        RecyclerView recyclerView4 = whVar.f105128m;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        s65.a1.g(recyclerView4, new uh(whVar));
        this.f277282e = whVar;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        WxRecyclerAdapter wxRecyclerAdapter;
        super.onPause();
        wh whVar = this.f277282e;
        if (whVar == null || (wxRecyclerAdapter = whVar.f105127i) == null) {
            return;
        }
        wxRecyclerAdapter.v0();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        WxRecyclerAdapter wxRecyclerAdapter;
        wh whVar = this.f277282e;
        if (whVar == null || (wxRecyclerAdapter = whVar.f105127i) == null) {
            return;
        }
        wxRecyclerAdapter.w0();
    }
}
