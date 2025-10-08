package cf2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.m;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.x;
import com.tencent.mm.plugin.finder.megavideo.topstory.seelaterflow.SeeLaterLoader;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dl2.t;
import java.util.ArrayList;
import java.util.LinkedList;
import ph5.d0;
import tq4.og;
import we2.k;
import we2.l;
import wq4.pr2;
import wq4.qr2;

/* loaded from: classes2.dex */
public final class e extends x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeeLaterLoader f23401d;

    public e(SeeLaterLoader seeLaterLoader) {
        this.f23401d = seeLaterLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, i iVar, f fVar) {
        o oVar;
        d dVar = new d(this.f23401d, i16, i17, str);
        if ((fVar instanceof qr2) && i16 == 0 && i17 == 0) {
            qr2 qr2Var = (qr2) fVar;
            dVar.f23400a = qr2Var;
            dVar.setLastBuffer(qr2Var.getByteString(2));
            dVar.setHasMore(qr2Var.getInteger(3) == 1);
            LinkedList<FinderObject> list = qr2Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList = new ArrayList(d0.q(list, 10));
            for (FinderObject finderObject : list) {
                o30 o30Var = FinderItem.Companion;
                kotlin.jvm.internal.o.d(finderObject);
                arrayList.add(t.f214868a.o(o30Var.a(finderObject, 2097152), 11003));
            }
            dVar.setIncrementList(arrayList);
            og reqObj = (iVar == null || (oVar = iVar.f66557f) == null) ? null : oVar.getReqObj();
            m mVar = reqObj instanceof m ? (m) reqObj : null;
            Object obj = mVar != null ? mVar.f66594a : null;
            pr2 pr2Var = obj instanceof pr2 ? (pr2) obj : null;
            dVar.setPullType(pr2Var != null ? pr2Var.getInteger(5) : 0);
            dVar.setRequest(iVar);
        }
        return dVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public i genLoadMoreCgi() {
        k kVar = l.f391354a;
        SeeLaterLoader seeLaterLoader = this.f23401d;
        return k.d(kVar, null, seeLaterLoader.getContextObj(), seeLaterLoader.getLastBuffer(), 24, kVar.a(2), null, 32, null).d();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public i genRefreshCgi() {
        k kVar = l.f391354a;
        SeeLaterLoader seeLaterLoader = this.f23401d;
        return k.d(kVar, null, seeLaterLoader.getContextObj(), seeLaterLoader.getLastBuffer(), 24, kVar.a(1), null, 32, null).d();
    }
}
