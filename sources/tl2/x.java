package tl2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLikeFeedGridFragment;
import dl.ka;
import java.util.HashSet;
import oh5.f0;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedUpdateEvent f365475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLikeFeedGridFragment f365476e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(FeedUpdateEvent feedUpdateEvent, FinderLikeFeedGridFragment finderLikeFeedGridFragment) {
        super(0);
        this.f365475d = feedUpdateEvent;
        this.f365476e = finderLikeFeedGridFragment;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet hashSet;
        FeedUpdateEvent feedUpdateEvent = this.f365475d;
        feedUpdateEvent.f51600g.getClass();
        ka kaVar = feedUpdateEvent.f51600g;
        if (kaVar.f213390b == 4) {
            int i16 = kaVar.f213393e;
            FinderLikeFeedGridFragment finderLikeFeedGridFragment = this.f365476e;
            if (i16 == 0) {
                HashSet hashSet2 = finderLikeFeedGridFragment.f121592z;
                if (hashSet2 != null) {
                    hashSet2.add(Long.valueOf(kaVar.f213389a));
                }
            } else if (i16 == 1 && (hashSet = finderLikeFeedGridFragment.f121592z) != null) {
                hashSet.remove(Long.valueOf(kaVar.f213389a));
            }
        }
        return f0.f319900a;
    }
}
