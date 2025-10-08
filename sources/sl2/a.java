package sl2;

import bv4.n0;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.plugin.fav.ui.b3;
import com.tencent.mm.plugin.fav.ui.x2;
import com.tencent.mm.plugin.finder.ui.fav.ui.FinderLocalFeedLoader;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oh5.l;
import ph5.c0;
import ph5.d0;
import vz1.o3;
import wq4.um2;

/* loaded from: classes2.dex */
public final class a extends c {

    /* renamed from: e */
    public final /* synthetic */ FinderLocalFeedLoader f357219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderLocalFeedLoader finderLocalFeedLoader) {
        super(finderLocalFeedLoader);
        this.f357219e = finderLocalFeedLoader;
    }

    @Override // sl2.c
    public i b() {
        o3 o3Var = (o3) n0.c(o3.class);
        FinderLocalFeedLoader finderLocalFeedLoader = this.f357219e;
        int iH = c0.h(finderLocalFeedLoader.f121535d);
        ((x2) o3Var).getClass();
        l lVarC = b3.f94946c.a().c(iH, finderLocalFeedLoader.f121537f);
        boolean zBooleanValue = ((Boolean) lVarC.f319907d).booleanValue();
        List list = (List) lVarC.f319908e;
        if (list.isEmpty() && !zBooleanValue) {
            return null;
        }
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(x8.p0(((um2) it.next()).getString(0), 0L)));
        }
        finderLocalFeedLoader.f121535d.addAll(arrayList);
        finderLocalFeedLoader.f121542n = zBooleanValue;
        return genLoadMoreCgi();
    }
}
