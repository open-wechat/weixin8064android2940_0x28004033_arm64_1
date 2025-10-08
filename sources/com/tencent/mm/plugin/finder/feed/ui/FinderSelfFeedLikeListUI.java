package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.ew2;
import wq4.k92;
import wq4.ns0;
import wq4.t01;
import wq4.u01;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "Lpp2/xa;", "Lwq4/k92;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderSelfFeedLikeListUI extends MMFinderUI implements com.tencent.mm.modelbase.u0, pp2.xa {
    public static final /* synthetic */ int C = 0;
    public long A;
    public boolean B;

    /* renamed from: q, reason: collision with root package name */
    public WxRecyclerView f103779q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f103780r;

    /* renamed from: s, reason: collision with root package name */
    public MMProcessBar f103781s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f103782t;

    /* renamed from: v, reason: collision with root package name */
    public View f103784v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f103786x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f103787y;

    /* renamed from: z, reason: collision with root package name */
    public int f103788z;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.ui.ue f103783u = new com.tencent.mm.plugin.finder.ui.ue();

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f103785w = new ArrayList();

    public final void T6() {
        View view = this.f103784v;
        if (view == null) {
            kotlin.jvm.internal.o.o("emptyFooter");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "addNoMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "addNoMoreView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = this.f103780r;
        if (textView == null) {
            kotlin.jvm.internal.o.o("emptyTip");
            throw null;
        }
        textView.setVisibility(8);
        MMProcessBar mMProcessBar = this.f103781s;
        if (mMProcessBar != null) {
            mMProcessBar.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("loadingBar");
            throw null;
        }
    }

    public final void U6() {
        com.tencent.mm.protobuf.g gVar = this.f103787y;
        long j16 = this.A;
        boolean z16 = this.B;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rg0.j1.d().g(new g32.k5(gVar, j16, z16, np2.c.d(context)));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b8t;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.f43089ml2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103779q = (WxRecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dft);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f103780r = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ilt);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f103781s = (MMProcessBar) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.m2h);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f103782t = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.dff);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f103784v = viewFindViewById5;
        setMMTitle(getString(R.string.d1a, Integer.valueOf(this.f103788z)));
        setBackBtn(new ei(this));
        WxRecyclerView wxRecyclerView = this.f103779q;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        wxRecyclerView.setAdapter(this.f103783u);
        WxRecyclerView wxRecyclerView2 = this.f103779q;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        wxRecyclerView2.setLayoutManager(new GridLayoutManager(getContext(), 5));
        WxRecyclerView wxRecyclerView3 = this.f103779q;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        wxRecyclerView3.N(new fi(this));
        WxRecyclerView wxRecyclerView4 = this.f103779q;
        if (wxRecyclerView4 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        wxRecyclerView4.setOnScrollListener(new gi(this));
        TextView textView = this.f103782t;
        if (textView == null) {
            kotlin.jvm.internal.o.o("retryTips");
            throw null;
        }
        textView.setOnClickListener(new hi(this));
        TextView textView2 = this.f103780r;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("emptyTip");
            throw null;
        }
        textView2.setVisibility(8);
        WxRecyclerView wxRecyclerView5 = this.f103779q;
        if (wxRecyclerView5 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        wxRecyclerView5.setVisibility(8);
        MMProcessBar mMProcessBar = this.f103781s;
        if (mMProcessBar == null) {
            kotlin.jvm.internal.o.o("loadingBar");
            throw null;
        }
        mMProcessBar.setVisibility(0);
        TextView textView3 = this.f103782t;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("retryTips");
            throw null;
        }
        textView3.setVisibility(8);
        View view = this.f103784v;
        if (view == null) {
            kotlin.jvm.internal.o.o("emptyFooter");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "showLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(3593, this);
        rg0.j1.d().a(3638, this);
        try {
            com.tencent.mm.protobuf.f from = new ew2().parseFrom(getIntent().getByteArrayExtra("ACTION_INFO"));
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FriendLikeFinderObject");
            long longExtra = getIntent().getLongExtra("FEED_ID", 0L);
            this.A = longExtra;
            if (longExtra == 0) {
                finish();
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderSelfFeedLikeListUI", "feedId is 0, invalid!", null);
            } else {
                this.f103788z = getIntent().getIntExtra("INIT_TOTAL_COUNT", 0);
                this.B = getIntent().getBooleanExtra("VIEW_BY_POSTER", false);
                initView();
                U6();
            }
        } catch (Throwable unused) {
            finish();
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderSelfFeedLikeListUI", "actionInfo invalid!", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        rg0.j1.d().s(3593, this);
        rg0.j1.d().s(3638, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof g32.k5) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelfFeedLikeListUI", "NetSceneFinderGetFriendRecommendList errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
            if (i16 == 0 && i17 == 0) {
                kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.cgi.NetSceneFinderGetFriendRecommendList");
                com.tencent.mm.modelbase.o oVar = ((g32.k5) n1Var).f235537g;
                com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFeedLikedListReq");
                if (!kotlin.jvm.internal.o.b(this.f103787y, ((t01) fVar).getByteString(4))) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelfFeedLikeListUI", "not my buf, ignore!", null);
                    return;
                }
                boolean z16 = this.f103787y == null;
                com.tencent.mm.modelbase.n nVar = oVar.f66621b;
                if (z16) {
                    com.tencent.mm.protobuf.f fVar2 = nVar.f66604a;
                    kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFeedLikedListResp");
                    int integer = ((u01) fVar2).getInteger(4);
                    this.f103788z = integer;
                    setMMTitle(getString(R.string.d1a, Integer.valueOf(integer)));
                }
                com.tencent.mm.protobuf.f fVar3 = nVar.f66604a;
                kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFeedLikedListResp");
                this.f103786x = ((u01) fVar3).getInteger(3) != 0;
                com.tencent.mm.protobuf.f fVar4 = nVar.f66604a;
                kotlin.jvm.internal.o.e(fVar4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFeedLikedListResp");
                this.f103787y = ((u01) fVar4).getByteString(2);
                ah0.v.V(new ii(this, n1Var, z16));
                return;
            }
            if (this.f103787y == null) {
                TextView textView = this.f103780r;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("emptyTip");
                    throw null;
                }
                textView.setVisibility(8);
                WxRecyclerView wxRecyclerView = this.f103779q;
                if (wxRecyclerView == null) {
                    kotlin.jvm.internal.o.o("listView");
                    throw null;
                }
                wxRecyclerView.setVisibility(8);
                MMProcessBar mMProcessBar = this.f103781s;
                if (mMProcessBar == null) {
                    kotlin.jvm.internal.o.o("loadingBar");
                    throw null;
                }
                mMProcessBar.setVisibility(8);
                TextView textView2 = this.f103782t;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("retryTips");
                    throw null;
                }
                textView2.setVisibility(0);
                View view = this.f103784v;
                if (view == null) {
                    kotlin.jvm.internal.o.o("emptyFooter");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "showErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderSelfFeedLikeListUI", "showErrorView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
