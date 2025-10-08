package hi2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import sf2.j5;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f261842d;

    /* renamed from: e */
    public final /* synthetic */ boolean f261843e;

    /* renamed from: f */
    public final /* synthetic */ o f261844f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(BaseFinderFeed baseFinderFeed, boolean z16, o oVar) {
        super(1);
        this.f261842d = baseFinderFeed;
        this.f261843e = z16;
        this.f261844f = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List dataList = (List) obj;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        int i16 = 0;
        for (Object obj2 : dataList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            j5 j5Var = (j5) obj2;
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                long localId = baseFinderFeed.getFeedObject().getLocalId();
                BaseFinderFeed baseFinderFeed2 = this.f261842d;
                if (localId == baseFinderFeed2.getFeedObject().getLocalId()) {
                    baseFinderFeed2.D1(baseFinderFeed.getShowLikeTips());
                    baseFinderFeed2.F1(baseFinderFeed.getShowShareSns());
                    if (this.f261843e) {
                        m2.j("Finder.DefaultLoaderActions", "updateByLocalId " + baseFinderFeed2.getFeedObject().getLocalId(), null);
                        o oVar = this.f261844f;
                        oVar.getClass();
                        oVar.f(i16, 1, 1, baseFinderFeed2);
                    }
                }
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
