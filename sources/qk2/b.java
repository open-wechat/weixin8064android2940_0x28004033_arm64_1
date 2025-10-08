package qk2;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.x;
import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import g32.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import sf2.w;
import wq4.nl2;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class b extends x {

    /* renamed from: d */
    public final /* synthetic */ FinderActivitySearchLoader f337759d;

    public b(FinderActivitySearchLoader finderActivitySearchLoader) {
        this.f337759d = finderActivitySearchLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public IResponse dealOnSceneEnd(int i16, int i17, String str, i iVar, com.tencent.mm.protobuf.f fVar) {
        a aVar = new a(i16, i17, str);
        FinderActivitySearchLoader finderActivitySearchLoader = this.f337759d;
        aVar.setLastBuffer(finderActivitySearchLoader.getLastBuffer());
        if ((fVar instanceof nl2) && i16 == 0 && i17 == 0) {
            ArrayList arrayList = new ArrayList();
            nl2 nl2Var = (nl2) fVar;
            LinkedList<sw0> list = nl2Var.getList(2);
            if (list != null) {
                for (sw0 sw0Var : list) {
                    o.d(sw0Var);
                    arrayList.add(new w(sw0Var));
                }
            }
            aVar.setIncrementList(arrayList);
            aVar.setLastBuffer(nl2Var.getByteString(1));
            aVar.setHasMore(nl2Var.getInteger(3) == 1);
            finderActivitySearchLoader.f118239e = nl2Var.getInteger(3);
            m2 m2Var = iVar instanceof m2 ? (m2) iVar : null;
            aVar.setPullType(m2Var != null ? m2Var.f235551u : 0);
        }
        return aVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public i genLoadMoreCgi() {
        FinderActivitySearchLoader finderActivitySearchLoader = this.f337759d;
        m2 m2Var = new m2("", "", finderActivitySearchLoader.f118238d, finderActivitySearchLoader.getLastBuffer(), finderActivitySearchLoader.f118241g);
        m2Var.f235551u = 2;
        return m2Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.x
    public i genRefreshCgi() {
        FinderActivitySearchLoader finderActivitySearchLoader = this.f337759d;
        m2 m2Var = new m2("", "", finderActivitySearchLoader.f118238d, null, finderActivitySearchLoader.f118241g);
        m2Var.f235551u = 4;
        return m2Var;
    }
}
