package com.tencent.mm.plugin.finder.member.question;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberQAFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQASubTabFragment;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import dl2.y;
import gl.dd;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public final class t extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public FinderMemberQAFeedLoader f114431d;

    /* renamed from: e, reason: collision with root package name */
    public s f114432e;

    /* renamed from: f, reason: collision with root package name */
    public w f114433f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f114434g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dcb;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        Fragment fragment = getFragment();
        FinderMemberQASubTabFragment finderMemberQASubTabFragment = fragment instanceof FinderMemberQASubTabFragment ? (FinderMemberQASubTabFragment) fragment : null;
        int i16 = finderMemberQASubTabFragment != null ? finderMemberQASubTabFragment.f121580p : 0;
        Fragment fragment2 = getFragment();
        FinderMemberQASubTabFragment finderMemberQASubTabFragment2 = fragment2 instanceof FinderMemberQASubTabFragment ? (FinderMemberQASubTabFragment) fragment2 : null;
        int i17 = finderMemberQASubTabFragment2 != null ? finderMemberQASubTabFragment2.f114479z : 0;
        long longExtra = i17 == 5 ? getContext().getIntent().getLongExtra("key_member_top_feed", 0L) : 0L;
        this.f114434g = false;
        Fragment fragment3 = getFragment();
        FinderMemberQASubTabFragment finderMemberQASubTabFragment3 = fragment3 instanceof FinderMemberQASubTabFragment ? (FinderMemberQASubTabFragment) fragment3 : null;
        if (finderMemberQASubTabFragment3 == null || (str = finderMemberQASubTabFragment3.f114460t) == null) {
            str = "";
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f114431d = new FinderMemberQAFeedLoader(((jz) z.f207384a.a(activity).a(jz.class)).J3(), str, np2.c.e(getContext()), null, i17, longExtra);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity2;
        FinderMemberQAFeedLoader finderMemberQAFeedLoader = this.f114431d;
        if (finderMemberQAFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        this.f114432e = new s(mMActivity, str, finderMemberQAFeedLoader);
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity2 = (MMActivity) activity3;
        View viewFindViewById = findViewById(R.id.qny);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        s sVar = this.f114432e;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        final w wVar = new w(mMActivity2, viewFindViewById, sVar, str, i17, i16);
        this.f114433f = wVar;
        View view = wVar.f114446d;
        View viewFindViewById2 = view.findViewById(R.id.f40819dg3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        wVar.f114452m = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.lbi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        wVar.f114453n = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.m2g);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        wVar.f114454o = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.dft);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        wVar.f114455p = viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.q0u);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        wVar.f114456q = (FinderRefreshLayout) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.q0t);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        wVar.f114457r = (RecyclerView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.ilg);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        wVar.f114458s = viewFindViewById8;
        wVar.f114459t = new com.tencent.mm.plugin.finder.member.convert.c(wVar.f114447e, wVar.f114451i, wVar.f114448f, false, wVar.f114450h);
        RecyclerView recyclerView = wVar.f114457r;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setItemAnimator(null);
        RecyclerView recyclerView2 = wVar.f114457r;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        com.tencent.mm.plugin.finder.member.convert.c cVar = wVar.f114459t;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        recyclerView2.setLayoutManager(cVar.d(wVar.f114451i));
        RecyclerView recyclerView3 = wVar.f114457r;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        com.tencent.mm.plugin.finder.member.convert.c cVar2 = wVar.f114459t;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        recyclerView3.N(cVar2.c());
        RecyclerView recyclerView4 = wVar.f114457r;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setAdapter(new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.member.question.FinderMemberQAViewCallback$initRecycleView$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                com.tencent.mm.plugin.finder.member.convert.c cVar3 = wVar.f114459t;
                if (cVar3 != null) {
                    return cVar3.b(null).getItemConvert(type);
                }
                kotlin.jvm.internal.o.o("config");
                throw null;
            }
        }, wVar.f114447e.f114422f.getDataList(), false));
        wVar.a().setOnSimpleAction(new u(wVar));
        s sVar2 = this.f114432e;
        if (sVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        w wVar2 = this.f114433f;
        if (wVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        sVar2.f114423g = wVar2;
        sVar2.f114424h = new d(sVar2, wVar2.a());
        FinderMemberQAFeedLoader finderMemberQAFeedLoader2 = sVar2.f114422f;
        long j16 = 0;
        if (finderMemberQAFeedLoader2.f101655g != 0) {
            MMActivity mMActivity3 = sVar2.f114420d;
            long longExtra2 = mMActivity3.getIntent().getLongExtra("mention_id", 0L);
            if (longExtra2 != 0) {
                int intExtra = mMActivity3.getIntent().getIntExtra("mention_create_time", 0);
                int intExtra2 = mMActivity3.getIntent().getIntExtra("from_scene", 0);
                dd ddVarX = FinderMsgContract.f115902a.x(mMActivity3, intExtra2);
                dd ddVarD = y.f214881a.d(longExtra2, intExtra, intExtra2);
                if (ddVarD != null) {
                    ddVarX = ddVarD;
                }
                if (ddVarX != null && (ddVarX.field_type == 3 || ddVarX.field_commentId != 0)) {
                    j16 = ddVarX.field_commentId;
                }
            }
        }
        sVar2.f114425i = j16;
        finderMemberQAFeedLoader2.f101658m = new q(sVar2);
        finderMemberQAFeedLoader2.f101659n = new r(sVar2);
        w wVar3 = sVar2.f114423g;
        if (wVar3 != null) {
            wVar3.e();
        }
        d dVar = sVar2.f114424h;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("actionCallback");
            throw null;
        }
        Dispatcher.register$default(finderMemberQAFeedLoader2, dVar, false, 2, null);
        sVar2.f114427n.alive();
        sVar2.f114428o.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        s sVar = this.f114432e;
        if (sVar != null) {
            sVar.onDetach();
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        if (this.f114434g) {
            return;
        }
        this.f114434g = true;
        s sVar = this.f114432e;
        if (sVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderMemberQAFeedLoader finderMemberQAFeedLoader = sVar.f114422f;
        BaseFeedLoader.requestInit$default(finderMemberQAFeedLoader, false, 1, null);
        finderMemberQAFeedLoader.requestRefresh();
    }
}
