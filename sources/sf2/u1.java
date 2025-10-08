package sf2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import dl.ka;

/* loaded from: classes.dex */
public final class u1 implements xp4.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f355625a;

    public u1(BaseFinderFeed baseFinderFeed) {
        this.f355625a = baseFinderFeed;
    }

    @Override // xp4.m3
    public final void a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFollowLogic", "follow biz result = " + i16, null);
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        long itemId = this.f355625a.getItemId();
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213389a = itemId;
        kaVar.f213390b = i16 == -1 ? 1 : 22;
        feedUpdateEvent.e();
    }
}
