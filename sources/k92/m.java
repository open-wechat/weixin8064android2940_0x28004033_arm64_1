package k92;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.live.loader.FinderLivePurchaseContentListLoader;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import i62.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.j0;
import sf2.e2;
import sf2.o2;
import wq4.f92;
import wq4.i41;
import wq4.iw0;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class m extends com.tencent.mm.plugin.finder.feed.model.internal.x {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePurchaseContentListLoader f287820d;

    public m(FinderLivePurchaseContentListLoader finderLivePurchaseContentListLoader) {
        this.f287820d = finderLivePurchaseContentListLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.i iVar, com.tencent.mm.protobuf.f fVar) {
        jp1 liveInfo;
        iw0 iw0Var;
        FinderLivePurchaseContentListLoader finderLivePurchaseContentListLoader = this.f287820d;
        n nVar = new n(finderLivePurchaseContentListLoader, i16, i17, str);
        if (fVar instanceof i41) {
            LinkedList<f92> linkedList = new LinkedList();
            if (finderLivePurchaseContentListLoader.getDataListJustForAdapter().isEmpty()) {
                linkedList.addAll(((i41) fVar).getList(1));
            } else {
                List listG = j0.G(finderLivePurchaseContentListLoader.getDataListJustForAdapter(), o2.class);
                LinkedList<f92> list = ((i41) fVar).getList(1);
                kotlin.jvm.internal.o.f(list, "getObjects(...)");
                for (f92 f92Var : list) {
                    Iterator it = ((ArrayList) listG).iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i18 = -1;
                            break;
                        }
                        o2 o2Var = (o2) it.next();
                        FinderObject finderObject = (FinderObject) f92Var.getCustom(1);
                        Long lValueOf = (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0));
                        jp1 liveInfo2 = o2Var.f355502n.getLiveInfo();
                        if (kotlin.jvm.internal.o.b(lValueOf, liveInfo2 != null ? Long.valueOf(liveInfo2.getLong(0)) : null)) {
                            break;
                        }
                        i18++;
                    }
                    if (i18 != -1) {
                        String tag = getTAG();
                        StringBuilder sb6 = new StringBuilder("repeat feed:");
                        FinderObject finderObject2 = (FinderObject) f92Var.getCustom(1);
                        sb6.append(finderObject2 != null ? qd2.a.f335566a.x(finderObject2, -1) : null);
                        m2.j(tag, sb6.toString(), null);
                    } else {
                        linkedList.add(f92Var);
                    }
                }
            }
            LinkedList linkedList2 = new LinkedList();
            for (f92 f92Var2 : linkedList) {
                int integer = f92Var2.getInteger(0);
                if (integer == 1) {
                    FinderObject finderObject3 = (FinderObject) f92Var2.getCustom(1);
                    if (finderObject3 != null) {
                        o2 o2Var2 = new o2(finderObject3, 0);
                        o2Var2.f355503o = f92Var2.getInteger(3);
                        linkedList2.add(o2Var2);
                    }
                } else if (integer == 2 && (iw0Var = (iw0) f92Var2.getCustom(2)) != null) {
                    e2 e2Var = new e2(iw0Var);
                    e2Var.f355328e = f92Var2.getInteger(3);
                    linkedList2.add(e2Var);
                }
            }
            nVar.setIncrementList(linkedList2);
            i41 i41Var = (i41) fVar;
            i41Var.getInteger(4);
            nVar.setLastBuffer(i41Var.getByteString(2));
            nVar.setHasMore(i41Var.getInteger(3) == 1);
            nVar.setPullType(2);
        }
        return nVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genLoadMoreCgi() {
        return new z(this.f287820d.getLastBuffer());
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public com.tencent.mm.modelbase.i genRefreshCgi() {
        return new z(this.f287820d.getLastBuffer());
    }
}
