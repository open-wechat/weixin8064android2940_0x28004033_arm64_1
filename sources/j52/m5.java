package j52;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.lottery.history.p;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import wq4.gn1;

/* loaded from: classes.dex */
public final class m5 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public FinderRefreshLayout f277113d;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f277114e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerAdapter f277115f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f277116g;

    /* renamed from: h, reason: collision with root package name */
    public MMProcessBar f277117h;

    /* renamed from: i, reason: collision with root package name */
    public gn1 f277118i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f277116g = new ArrayList();
    }

    public static final String B3(m5 m5Var) {
        String string;
        AppCompatActivity activity = m5Var.getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        return (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) ? "" : string;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        View viewFindViewById = findViewById(R.id.f42876lr1);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f277113d = (FinderRefreshLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.lq8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f277114e = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.lr5);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f277117h = (MMProcessBar) viewFindViewById3;
        RecyclerView recyclerView = this.f277114e;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.ui.uic.FinderLiveSelfLotteryHistoryResultUIC$onViewCreated$1
            @Override // c75.s
            public r getItemConvert(int type) {
                return new p();
            }
        }, this.f277116g, false);
        wxRecyclerAdapter.f20416o = new j5(this);
        this.f277115f = wxRecyclerAdapter;
        RecyclerView recyclerView2 = this.f277114e;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        c75.o.b(recyclerView2, new k5(this), c75.k.f20390d);
        RecyclerView recyclerView3 = this.f277114e;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f277115f;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        recyclerView3.setAdapter(wxRecyclerAdapter2);
        FinderRefreshLayout finderRefreshLayout = this.f277113d;
        if (finderRefreshLayout == null) {
            kotlin.jvm.internal.o.o("refreshLayout");
            throw null;
        }
        finderRefreshLayout.setOnSimpleAction(new l5(this));
        MMProcessBar mMProcessBar = this.f277117h;
        if (mMProcessBar == null) {
            kotlin.jvm.internal.o.o("loadingBar");
            throw null;
        }
        mMProcessBar.setVisibility(0);
        kotlinx.coroutines.l.d(us4.m.b(getActivity()), kotlinx.coroutines.p1.f293216c, null, new g5(this, new h5(this), null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f277116g = new ArrayList();
    }
}
