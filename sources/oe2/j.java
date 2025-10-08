package oe2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.loader.FinderAtFeedLoader;
import g32.o5;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class j extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedLoader f318970d;

    public j(FinderAtFeedLoader finderAtFeedLoader) {
        this.f318970d = finderAtFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() throws Throwable {
        FinderAtFeedLoader finderAtFeedLoader = this.f318970d;
        s9 cache = finderAtFeedLoader.getCache();
        if (cache != null && cache.f102466a != null) {
            o oVar = new o(0, 0, "");
            s9 cache2 = finderAtFeedLoader.getCache();
            oVar.setIncrementList(cache2 != null ? cache2.f102466a : null);
            s9 cache3 = finderAtFeedLoader.getCache();
            oVar.setLastBuffer(cache3 != null ? cache3.f102467b : null);
            oVar.setHasMore(true);
            return oVar;
        }
        int iOrdinal = finderAtFeedLoader.f113901d.ordinal();
        String str = finderAtFeedLoader.f113902e;
        switch (iOrdinal) {
            case 16:
            case 17:
                o oVar2 = new o(0, 0, "");
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "[callInit] init list=0", null);
                oVar2.setIncrementList(new LinkedList());
                oVar2.setLastBuffer(null);
                oVar2.setHasMore(true);
                return oVar2;
            case 18:
                o oVar3 = new o(0, 0, "");
                List listH = cl2.e0.f24667a.h(18, str);
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "[callInit] page list=" + ((LinkedList) listH).size(), null);
                oVar3.setIncrementList(listH);
                oVar3.setLastBuffer(null);
                oVar3.setHasMore(true);
                return oVar3;
            default:
                o oVar4 = new o(0, 0, "");
                List listH2 = cl2.e0.f24667a.h(14, str);
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "[callInit] page list=" + ((LinkedList) listH2).size(), null);
                oVar4.setIncrementList(listH2);
                oVar4.setLastBuffer(null);
                oVar4.setHasMore(true);
                return oVar4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.feed.model.internal.IResponse dealOnSceneEnd(int r10, int r11, java.lang.String r12, com.tencent.mm.modelbase.n1 r13) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oe2.j.dealOnSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):com.tencent.mm.plugin.finder.feed.model.internal.IResponse");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.fetch(obj, callback, z16);
        p pVar = p.f319048e;
        FinderAtFeedLoader finderAtFeedLoader = this.f318970d;
        finderAtFeedLoader.getClass();
        finderAtFeedLoader.f113906i = pVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genLoadMoreNetScene() {
        FinderAtFeedLoader finderAtFeedLoader = this.f318970d;
        int iOrdinal = finderAtFeedLoader.f113901d.ordinal();
        if (iOrdinal == 8 || iOrdinal == 16) {
            o5 o5Var = new o5(finderAtFeedLoader.f113902e, finderAtFeedLoader.getLastBuffer(), 2);
            o5Var.f235620n = 2;
            return o5Var;
        }
        if (iOrdinal == 18) {
            o5 o5Var2 = new o5(finderAtFeedLoader.f113902e, finderAtFeedLoader.getLastBuffer(), 1);
            o5Var2.f235620n = 2;
            return o5Var2;
        }
        if (iOrdinal != 20) {
            o5 o5Var3 = new o5(finderAtFeedLoader.f113902e, finderAtFeedLoader.getLastBuffer(), 0, 4, null);
            o5Var3.f235620n = 2;
            return o5Var3;
        }
        int i16 = finderAtFeedLoader.f113908n;
        com.tencent.mm.plugin.finder.feed.model.internal.l0 l0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e;
        if (i16 != 108) {
            com.tencent.mm.plugin.finder.feed.model.internal.l0 l0Var2 = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e;
            if (i16 != 100) {
                o5 o5Var4 = new o5(finderAtFeedLoader.f113902e, finderAtFeedLoader.getLastBuffer(), 1);
                o5Var4.f235620n = 2;
                return o5Var4;
            }
        }
        o5 o5Var5 = new o5(finderAtFeedLoader.f113902e, finderAtFeedLoader.getLastBuffer(), 2);
        o5Var5.f235620n = 2;
        return o5Var5;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public com.tencent.mm.modelbase.n1 genRefreshNetScene() {
        FinderAtFeedLoader finderAtFeedLoader = this.f318970d;
        int iOrdinal = finderAtFeedLoader.f113901d.ordinal();
        com.tencent.mm.protobuf.g lastBuffer = null;
        if (iOrdinal != 8) {
            if (iOrdinal == 20) {
                int i16 = finderAtFeedLoader.f113908n;
                com.tencent.mm.plugin.finder.feed.model.internal.l0 l0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e;
                if (i16 != 108) {
                    com.tencent.mm.plugin.finder.feed.model.internal.l0 l0Var2 = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e;
                    if (i16 != 100) {
                        o5 o5Var = new o5(finderAtFeedLoader.f113902e, finderAtFeedLoader.getLastBuffer(), 1);
                        o5Var.f235620n = 1;
                        return o5Var;
                    }
                }
                o5 o5Var2 = new o5(finderAtFeedLoader.f113902e, finderAtFeedLoader.getLastBuffer(), 2);
                o5Var2.f235620n = 1;
                return o5Var2;
            }
            switch (iOrdinal) {
                case 16:
                case 17:
                    break;
                case 18:
                    o5 o5Var3 = new o5(finderAtFeedLoader.f113902e, null, 1);
                    o5Var3.f235620n = 1;
                    return o5Var3;
                default:
                    o5 o5Var4 = new o5(finderAtFeedLoader.f113902e, finderAtFeedLoader.getLastBuffer(), 0, 4, null);
                    o5Var4.f235620n = 1;
                    return o5Var4;
            }
        }
        String str = finderAtFeedLoader.f113902e;
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = finderAtFeedLoader.f113901d;
        if (m0Var != com.tencent.mm.plugin.finder.feed.model.internal.m0.f102171y && m0Var != com.tencent.mm.plugin.finder.feed.model.internal.m0.f102172z) {
            lastBuffer = finderAtFeedLoader.getLastBuffer();
        }
        o5 o5Var5 = new o5(str, lastBuffer, 2);
        o5Var5.f235620n = 1;
        return o5Var5;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(3810);
    }
}
