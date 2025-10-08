package t42;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dl.ka;

/* loaded from: classes2.dex */
public final class d implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g32.u5 f360833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f360834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f360835f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f360836g;

    public d(g32.u5 u5Var, BaseFinderFeed baseFinderFeed, long j16, Context context) {
        this.f360833d = u5Var;
        this.f360834e = baseFinderFeed;
        this.f360835f = j16;
        this.f360836g = context;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof g32.u5) {
            com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
            this.f360833d.getClass();
            s1VarD.s(5909, this);
            if (i16 != 0 || i17 != 0) {
                tw4.u7.makeText(this.f360836g, R.string.cjg, 0).show();
                return;
            }
            ActivityFeedRemoveEvent activityFeedRemoveEvent = new ActivityFeedRemoveEvent();
            BaseFinderFeed baseFinderFeed = this.f360834e;
            long id6 = baseFinderFeed.getFeedObject().getId();
            dl.f fVar = activityFeedRemoveEvent.f51312g;
            fVar.f212761a = id6;
            fVar.f212762b = baseFinderFeed.getFeedObject().getLocalId();
            fVar.f212763c = this.f360835f;
            activityFeedRemoveEvent.e();
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            long id7 = baseFinderFeed.getFeedObject().getId();
            ka kaVar = feedUpdateEvent.f51600g;
            kaVar.f213389a = id7;
            kaVar.f213392d = 1;
            kaVar.f213390b = 12;
            feedUpdateEvent.e();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityFeedHandler", "NetSceneFinderModEvent onSceneEnd publish ActivityFeedRemoveEvent:" + activityFeedRemoveEvent, null);
        }
    }
}
