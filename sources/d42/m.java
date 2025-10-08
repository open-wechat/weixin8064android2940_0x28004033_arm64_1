package d42;

import bv4.n0;
import com.tencent.mm.plugin.finder.drama.promotion.FinderNativeDramaPromotionFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.x;
import com.tencent.mm.plugin.finder.feed.model.r;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import d05.u;
import dl2.t;
import dz0.w6;
import fk2.f3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.d0;
import to2.c0;
import to2.i2;
import wq4.al2;
import wq4.bj2;
import wq4.cj2;
import wq4.gj2;
import wq4.hj2;
import wq4.rq0;
import wq4.zd2;
import zo.l0;

/* loaded from: classes2.dex */
public final class m extends x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNativeDramaPromotionFeedLoader f208102d;

    public m(FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader) {
        this.f208102d = finderNativeDramaPromotionFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse callInit() {
        r rVar = new r(0, 0, "");
        s9 cache = this.f208102d.getCache();
        if (cache != null) {
            rVar.setIncrementList(cache.f102466a);
            rVar.setLastBuffer(cache.f102467b);
        }
        return rVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        rq0 rq0Var;
        rq0 rq0Var2;
        bj2 bj2Var;
        cj2 cj2Var;
        bj2 bj2Var2;
        cj2 cj2Var2;
        if (!(iVar instanceof l0) || !(fVar instanceof hj2)) {
            return null;
        }
        n nVar = new n(i16, i17, str);
        hj2 hj2Var = (hj2) fVar;
        LinkedList list = hj2Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            FinderObject finderObject = (FinderObject) it.next();
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            FinderItem finderItemA = o30Var.a(finderObject, 1);
            String tag = getTAG();
            StringBuilder sb6 = new StringBuilder("getPromotionFeed ");
            sb6.append(finderObject.getId());
            sb6.append(" adDuration ");
            zd2 object_extend = finderObject.getObject_extend();
            sb6.append((object_extend == null || (bj2Var2 = (bj2) object_extend.getCustom(53)) == null || (cj2Var2 = (cj2) bj2Var2.getCustom(0)) == null) ? null : Integer.valueOf(cj2Var2.getInteger(0)));
            sb6.append(" preload ");
            zd2 object_extend2 = finderObject.getObject_extend();
            sb6.append((object_extend2 == null || (bj2Var = (bj2) object_extend2.getCustom(53)) == null || (cj2Var = (cj2) bj2Var.getCustom(0)) == null) ? null : Integer.valueOf(cj2Var.getInteger(1)));
            vc5.g.c(tag, sb6.toString());
            bv4.m mVarC = n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f3 f3Var = (f3) mVarC;
            al2 contextObj = this.f208102d.getContextObj();
            f3Var.se(finderObject, contextObj != null ? contextObj.getInteger(5) : 0, null);
            l0 l0Var = (l0) iVar;
            com.tencent.mm.modelbase.o oVar = l0Var.f66557f;
            com.tencent.mm.protobuf.f fVar2 = oVar != null ? oVar.f66620a.f66594a : null;
            gj2 gj2Var = fVar2 instanceof gj2 ? (gj2) fVar2 : null;
            if (gj2Var != null && (rq0Var2 = (rq0) gj2Var.getCustom(1)) != null) {
                rq0Var2.getLong(5);
            }
            cl2.k kVar = cl2.k.f24702a;
            com.tencent.mm.modelbase.o oVar2 = l0Var.f66557f;
            int i18 = oVar2 != null ? oVar2.f66623d : 0;
            com.tencent.mm.protobuf.f fVar3 = oVar2 != null ? oVar2.f66620a.f66594a : null;
            gj2 gj2Var2 = fVar3 instanceof gj2 ? (gj2) fVar3 : null;
            kVar.n(finderItemA, new cl2.i(i18, (gj2Var2 == null || (rq0Var = (rq0) gj2Var2.getCustom(1)) == null) ? 0L : rq0Var.getLong(5)));
            ((i2) u.f207372a.e(w6.class).a(i2.class)).A3(finderItemA.getId());
            arrayList.add(t.f214868a.p(finderItemA));
        }
        nVar.setIncrementList(arrayList);
        nVar.setPullType(((l0) iVar).f446429o);
        nVar.setHasMore(hj2Var.getInteger(3) == 1);
        nVar.setLastBuffer(hj2Var.getByteString(2));
        return nVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        oh5.l lVarC3 = ((c0) u.f207372a.e(w6.class).a(c0.class)).C3();
        float fFloatValue = ((Number) lVarC3.f319907d).floatValue();
        float fFloatValue2 = ((Number) lVarC3.f319908e).floatValue();
        FinderNativeDramaPromotionFeedLoader finderNativeDramaPromotionFeedLoader = this.f208102d;
        return new l0(finderNativeDramaPromotionFeedLoader.getContextObj(), 1, finderNativeDramaPromotionFeedLoader.getLastBuffer(), finderNativeDramaPromotionFeedLoader.f99511e, fFloatValue, fFloatValue2, 0, 0, com.tencent.mm.plugin.appbrand.jsapi.nfc.j.CTRL_INDEX, null);
    }
}
