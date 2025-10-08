package e42;

import ah0.v;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.x;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import fk2.f3;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.d0;
import wq4.al2;
import wq4.n31;
import wq4.o31;
import wq4.rq0;
import zo.c0;

/* loaded from: classes2.dex */
public final class k extends x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNativeDramaTimelineFeedLoader f218478d;

    public k(FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader) {
        this.f218478d = finderNativeDramaTimelineFeedLoader;
    }

    public final String b() {
        FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader = this.f218478d;
        if (finderNativeDramaTimelineFeedLoader.f99525i == 0 || finderNativeDramaTimelineFeedLoader.f99526m == -1) {
            return null;
        }
        return ((f3) n0.c(f3.class)).Md(finderNativeDramaTimelineFeedLoader.f99525i, finderNativeDramaTimelineFeedLoader.f99526m);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        rq0 rq0Var;
        if (!(iVar instanceof c0) || !(fVar instanceof o31)) {
            return null;
        }
        o31 o31Var = (o31) fVar;
        int i18 = 5;
        j jVar = new j(i16, i17, str, o31Var.getByteString(2), o31Var.getByteString(3), o31Var.getBoolean(5), o31Var.getBoolean(4), o31Var.getLong(6));
        LinkedList<FinderObject> list = o31Var.getList(1);
        o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            o.d(finderObject);
            FinderItem finderItemA = o30Var.a(finderObject, 1);
            m mVarC = n0.c(f3.class);
            o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            al2 contextObj = this.f218478d.getContextObj();
            f3Var.se(finderObject, contextObj != null ? contextObj.getInteger(i18) : 0, null);
            cl2.k kVar = cl2.k.f24702a;
            com.tencent.mm.modelbase.o oVar = ((c0) iVar).f66557f;
            int i19 = oVar != null ? oVar.f66623d : 0;
            com.tencent.mm.protobuf.f fVar2 = oVar != null ? oVar.f66620a.f66594a : null;
            n31 n31Var = fVar2 instanceof n31 ? (n31) fVar2 : null;
            kVar.n(finderItemA, new cl2.i(i19, (n31Var == null || (rq0Var = (rq0) n31Var.getCustom(1)) == null) ? 0L : rq0Var.getLong(i18)));
            if (!finderItemA.isNativeDramaFeed()) {
                m2.s(getTAG(), "not native drama feed ".concat(v.t(finderItemA.getFeedObject().getId())), null);
            }
            arrayList.add(t.f214868a.p(finderItemA));
            i18 = 5;
        }
        jVar.setIncrementList(arrayList);
        c0 c0Var = (c0) iVar;
        jVar.setPullType(c0Var.f446418o);
        if (i16 == 0 && i17 == 0) {
            if (c0Var.f446418o == 1) {
                jVar.setHasMore(o31Var.getBoolean(5));
            } else {
                jVar.setHasMore(o31Var.getBoolean(4));
            }
        }
        return jVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader = this.f218478d;
        return new c0(finderNativeDramaTimelineFeedLoader.getContextObj(), finderNativeDramaTimelineFeedLoader.f99520d, finderNativeDramaTimelineFeedLoader.f99521e, finderNativeDramaTimelineFeedLoader.f99524h, finderNativeDramaTimelineFeedLoader.f99522f, finderNativeDramaTimelineFeedLoader.f99523g, 2, finderNativeDramaTimelineFeedLoader.f99528o, finderNativeDramaTimelineFeedLoader.f99529p, finderNativeDramaTimelineFeedLoader.f99525i, b(), finderNativeDramaTimelineFeedLoader.f99527n);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        FinderNativeDramaTimelineFeedLoader finderNativeDramaTimelineFeedLoader = this.f218478d;
        return new c0(finderNativeDramaTimelineFeedLoader.getContextObj(), finderNativeDramaTimelineFeedLoader.f99520d, finderNativeDramaTimelineFeedLoader.f99521e, finderNativeDramaTimelineFeedLoader.f99524h, finderNativeDramaTimelineFeedLoader.f99522f, finderNativeDramaTimelineFeedLoader.f99523g, finderNativeDramaTimelineFeedLoader.f99528o == null ? 0 : 1, finderNativeDramaTimelineFeedLoader.f99528o, finderNativeDramaTimelineFeedLoader.f99529p, finderNativeDramaTimelineFeedLoader.f99525i, b(), finderNativeDramaTimelineFeedLoader.f99527n);
    }
}
