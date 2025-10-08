package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderHotWordFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class jc extends j1 {

    /* renamed from: v */
    public final String f101190v;

    /* renamed from: w */
    public int f101191w;

    /* renamed from: x */
    public String f101192x;

    /* renamed from: y */
    public final boolean f101193y;

    /* JADX WARN: Illegal instructions before constructor call */
    public jc(MMActivity context, int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 8) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, i16, i17, z16, 0, false, 48, null);
        this.f101190v = "Finder.FinderHotWordFeedUIContract.HotWordFeedViewCallback";
        this.f101192x = "";
        this.f101193y = true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) u().f103191e.getListOfType(BaseFinderFeed.class).get(iX);
        FinderItem feedObject = baseFinderFeed.getFeedObject();
        com.tencent.mm.sdk.platformtools.m2.j(this.f101190v, "onClick " + iX + " id:" + feedObject.getId() + ", pos:" + iX, null);
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        Intent intent = new Intent();
        intent.putExtra("key_topic_type", this.f101191w);
        intent.putExtra("key_topic_title", this.f101192x);
        intent.putExtra("FEED_ID", feedObject.getId());
        intent.putExtra("FEED_NONCE_ID", feedObject.getFeedObject().getObjectNonceId());
        intent.putExtra("TITLE_WORDING", "");
        intent.putExtra("GET_REL_SCENE", 24);
        intent.putExtra("POI_LATITUDE", ((Number) lVarC3.f319908e).floatValue());
        intent.putExtra("POI_LONGITUDE", ((Number) lVarC3.f319907d).floatValue());
        BaseFeedLoader.saveCache$default(u().f103191e, intent, iX, null, 4, null);
        BaseFeedLoader baseFeedLoader = u().f103191e;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderHotWordFeedLoader");
        ((FinderHotWordFeedLoader) baseFeedLoader).f101597d = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f101190v, "enterTimelineUI, fixPos:" + iX, null);
        com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
        fzVar.c(this.f101159d, intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Pa(this.f101159d, intent);
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ia(feedObject.getId(), this.f101160e);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF = fzVar.f(context);
        if (jzVarF != null) {
            al2 al2VarJ3 = jzVarF.J3();
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.vb((fk2.f3) mVarC, al2VarJ3, feedObject.getId(), getRecyclerView(), this.f101191w, null, 0L, null, 112, null);
            fk2.i0.f230361a.b(al2VarJ3, baseFinderFeed, 18);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean M() {
        return this.f101193y;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        return this.f101159d.findViewById(R.id.dg3);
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
