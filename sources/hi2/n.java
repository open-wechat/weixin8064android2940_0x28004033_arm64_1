package hi2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import sf2.j5;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f261848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f261849e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, long j16) {
        super(0);
        this.f261848d = oVar;
        this.f261849e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        BaseFinderFeed baseFinderFeedE;
        o oVar = this.f261848d;
        Iterator it = ((ArrayList) oVar.f261852d.f261755d).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            j5 j5Var = (j5) next;
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                long localId = baseFinderFeed.getFeedObject().getLocalId();
                long j16 = this.f261849e;
                if (localId == j16) {
                    FinderItem finderItemF = dl2.t.f214868a.f(j16);
                    if (finderItemF != null) {
                        boolean showLikeTips = baseFinderFeed.getShowLikeTips();
                        baseFinderFeedE = oVar.e(finderItemF);
                        baseFinderFeedE.D1(showLikeTips);
                        baseFinderFeedE.F1(baseFinderFeed.getShowShareSns());
                    } else {
                        baseFinderFeedE = null;
                    }
                    m2.j("Finder.DefaultLoaderActions", "updateProgressByLoalId " + baseFinderFeed.getFeedObject().getLocalId(), null);
                    oVar.f(i16, 1, new oh5.l(2, 1), baseFinderFeedE);
                }
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
