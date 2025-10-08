package d32;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.biz.FinderBizProfileLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import g32.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class y extends com.tencent.mm.plugin.finder.feed.model.internal.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBizProfileLoader f207785d;

    public y(FinderBizProfileLoader finderBizProfileLoader) {
        this.f207785d = finderBizProfileLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse callInit() {
        m2.j(getTAG(), "fetchInit initCount ", null);
        z zVar = new z(0, 0, "");
        FinderBizProfileLoader finderBizProfileLoader = this.f207785d;
        if (finderBizProfileLoader.f97278e) {
            s9 cache = finderBizProfileLoader.getCache();
            zVar.setIncrementList(cache != null ? cache.f102466a : null);
            s9 cache2 = finderBizProfileLoader.getCache();
            zVar.setLastBuffer(cache2 != null ? cache2.f102467b : null);
        } else {
            cl2.d0 d0Var = cl2.e0.f24667a;
            finderBizProfileLoader.getClass();
            zVar.setIncrementList(d0Var.h(21, finderBizProfileLoader.f97277d));
        }
        return zVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public IResponse dealOnSceneEnd(int i16, int i17, String str, n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        ArrayList arrayList = null;
        if (!(scene instanceof r6)) {
            return null;
        }
        boolean z16 = (i16 == 0 && i17 == 0) ? ((r6) scene).f235687r : true;
        z zVar = new z(i16, i17, str);
        r6 r6Var = (r6) scene;
        List list = r6Var.f235686q;
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(dl2.t.f214868a.p((FinderItem) it.next()));
            }
        }
        zVar.setIncrementList(arrayList);
        int i18 = r6Var.f235689t;
        zVar.setPullType(i18);
        zVar.setHasMore(z16);
        zVar.setLastBuffer(r6Var.Q());
        if (i18 == 1) {
            int i19 = r6Var.f235695z;
            FinderBizProfileLoader finderBizProfileLoader = this.f207785d;
            finderBizProfileLoader.f97283m = i19;
            finderBizProfileLoader.f97282i = r6Var.f235694y;
        }
        return zVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public n1 genLoadMoreNetScene() {
        FinderBizProfileLoader finderBizProfileLoader = this.f207785d;
        return new r6("", finderBizProfileLoader.getLastItem(), finderBizProfileLoader.getLastBuffer(), 2, finderBizProfileLoader.getContextObj(), 0, 0L, false, finderBizProfileLoader.f97277d, finderBizProfileLoader.f97280g, null, null, null, finderBizProfileLoader.f97279f, false, null, false, null, 253152, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public n1 genRefreshNetScene() {
        FinderBizProfileLoader finderBizProfileLoader = this.f207785d;
        return new r6("", 0L, null, 1, finderBizProfileLoader.getContextObj(), 0, 0L, false, finderBizProfileLoader.f97277d, finderBizProfileLoader.f97280g, null, null, null, finderBizProfileLoader.f97279f, false, null, false, null, 253152, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.y
    public List getCmdIds() {
        return ph5.b0.c(3736);
    }
}
