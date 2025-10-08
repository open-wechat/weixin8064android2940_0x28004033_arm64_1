package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderLikedFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public abstract class jd extends j1 {

    /* renamed from: v, reason: collision with root package name */
    public final Fragment f101194v;

    /* renamed from: w, reason: collision with root package name */
    public final String f101195w;

    /* JADX WARN: Illegal instructions before constructor call */
    public jd(MMActivity context, Fragment fragment, int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        boolean z17 = (i18 & 16) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        super(context, i16, i17, z17, 0, false, 48, null);
        this.f101194v = fragment;
        this.f101195w = "Finder.FinderLikeFeedUIContract.LikeFeedViewCallback";
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        yo3.l.INSTANCE.b(540999705);
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        sf2.j5 j5Var = (sf2.j5) u().f103191e.getDataListJustForAdapter().get(iX);
        if (j5Var instanceof BaseFinderFeed) {
            StringBuilder sb6 = new StringBuilder("onClick ");
            sb6.append(iX);
            sb6.append(" id:");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            sb6.append(baseFinderFeed.getFeedObject().getId());
            sb6.append(", pos:");
            sb6.append(iX);
            String string = sb6.toString();
            String str = this.f101195w;
            com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
            boolean zIsLiveFeed = baseFinderFeed.getFeedObject().isLiveFeed();
            MMActivity mMActivity = this.f101159d;
            if (zIsLiveFeed) {
                jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
                if (liveInfo != null && liveInfo.getInteger(2) == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "[checkLiveStatusAndEnterTimeLine] live end", null);
                    tw4.e1.i(mMActivity, R.string.nfs, 0);
                    return;
                }
            }
            Intent intent = new Intent();
            BaseFeedLoader.saveCache$default(u().f103191e, intent, iX, null, 4, null);
            com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1.c(mMActivity, intent);
            z22.x.e(intent, view, 0L, false, false, z22.u.ya(z22.u.f441242d, getRecyclerView(), baseFinderFeed.getFeedObject().getId(), u().f103191e.getDataListJustForAdapter(), null, 8, null), 14, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j0Var.lc(context, intent);
            Fragment fragment = this.f101194v;
            kotlin.jvm.internal.o.g(fragment, "fragment");
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.b(fragment).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            long itemId = baseFinderFeed.getItemId();
            RecyclerView recyclerView = this.f101166n.getRecyclerView();
            String string2 = baseFinderFeed.getUdfKv().toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            fk2.f3.vb((fk2.f3) mVarC, al2VarJ3, itemId, recyclerView, 0, string2, 0L, null, 104, null);
            fk2.i0.f230361a.b(al2VarJ3, baseFinderFeed, 18);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
        if (u().f103191e.getSize() <= this.f101165m * 3) {
            BaseFeedLoader baseFeedLoader = u().f103191e;
            kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderLikedFeedLoader");
            if (((FinderLikedFeedLoader) baseFeedLoader).f101616f) {
                RefreshLoadMoreLayout.K(this.f101166n, false, 1, null);
            }
        }
        BaseFeedLoader baseFeedLoader2 = u().f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderLikedFeedLoader");
        FinderLikedFeedLoader finderLikedFeedLoader = (FinderLikedFeedLoader) baseFeedLoader2;
        int i16 = finderLikedFeedLoader.f101615e - 1;
        finderLikedFeedLoader.f101615e = i16;
        View view = this.f101171s;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.f40666cu2) : null;
        if (textView == null) {
            return;
        }
        textView.setText(this.f101159d.getResources().getString(R.string.cuu, Integer.valueOf(i16)));
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void n(ArrayList data) {
        h42.n nVarM3;
        kotlin.jvm.internal.o.g(data, "data");
        super.n(data);
        Fragment fragment = this.f101194v;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.b(fragment).e(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar == null || (nVarM3 = jzVar.M3(-1)) == null) {
            return;
        }
        nVarM3.d(getRecyclerView());
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        return this.f101159d.findViewById(R.id.f40819dg3);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        ((xc0) this.f101170r).getClass();
        return new wc0();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f101170r.d(context);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
