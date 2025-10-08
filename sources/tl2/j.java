package tl2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFavFeedFragment;
import dl.ka;
import java.util.HashSet;
import oh5.f0;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedUpdateEvent f365451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFavFeedFragment f365452e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FeedUpdateEvent feedUpdateEvent, FinderFavFeedFragment finderFavFeedFragment) {
        super(0);
        this.f365451d = feedUpdateEvent;
        this.f365452e = finderFavFeedFragment;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet hashSet;
        FeedUpdateEvent feedUpdateEvent = this.f365451d;
        feedUpdateEvent.f51600g.getClass();
        ka kaVar = feedUpdateEvent.f51600g;
        if (kaVar.f213390b == 5) {
            int i16 = kaVar.f213391c;
            FinderFavFeedFragment finderFavFeedFragment = this.f365452e;
            if (i16 == 2) {
                HashSet hashSet2 = finderFavFeedFragment.f121575z;
                if (hashSet2 != null) {
                    hashSet2.add(Long.valueOf(kaVar.f213389a));
                }
            } else if (i16 == 1 && (hashSet = finderFavFeedFragment.f121575z) != null) {
                hashSet.remove(Long.valueOf(kaVar.f213389a));
            }
        }
        return f0.f319900a;
    }
}
