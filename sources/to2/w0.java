package to2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.HashSet;
import java.util.List;
import sf2.j5;
import wq4.u24;

/* loaded from: classes2.dex */
public final class w0 extends d05.o0 implements np2.g {

    /* renamed from: g */
    public u24 f366396g;

    /* renamed from: e */
    public final oh5.g f366394e = oh5.h.a(s0.f366371d);

    /* renamed from: h */
    public final oh5.g f366397h = oh5.h.a(v0.f366388d);

    /* renamed from: i */
    public final oh5.g f366398i = oh5.h.a(u0.f366383d);

    /* renamed from: f */
    public int f366395f = rg0.j1.u().d().r(y2.USERINFO_FINDER_LONG_VIDEO_SWITCH_INT_SYNC, 0);

    public w0() {
        this.f366396g = new u24();
        try {
            this.f366396g = new u24();
            this.f366396g.parseFrom(x8.h(rg0.j1.u().d().v(y2.USERINFO_FINDER_LONG_VIDEO_INFO_STRING_SYNC, "")));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.LongVideoVM", e16, "", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LongVideoVM", "init long video switch:" + this.f366395f, null);
    }

    public final List A3() {
        return (List) ((oh5.n) this.f366398i).getValue();
    }

    public void B3(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LongVideoVM", "removeSeeLaterFeed ".concat(ah0.v.t(j16)), null);
        ((HashSet) ((oh5.n) this.f366397h).getValue()).remove(Long.valueOf(j16));
        List listA3 = A3();
        kotlin.jvm.internal.o.f(listA3, "<get-seeLaterFeedList>(...)");
        ah0.v.b0(listA3, new t0(j16));
    }

    public void C3(j5 feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        if (feed instanceof BaseFinderFeed) {
            A3().add(feed);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LongVideoVM", "saveSeeLaterFeed " + ah0.v.t(feed.getItemId()) + ", map size=" + A3().size(), null);
        ((HashSet) ((oh5.n) this.f366397h).getValue()).add(Long.valueOf(feed.getItemId()));
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LongVideoVM", "onCleared long video switch:" + this.f366395f, null);
        super.onCleared();
    }
}
