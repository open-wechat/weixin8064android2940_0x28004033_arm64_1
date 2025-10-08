package v32;

import android.content.Context;
import c75.r;
import c75.s0;
import com.tencent.mm.plugin.finder.convert.xe;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlinx.coroutines.x0;

/* loaded from: classes2.dex */
public final class k extends u42.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // u42.c
    public void D3() {
        BaseFinderFeed baseFinderFeed;
        FinderItem feedObject;
        FinderObject finderObject;
        x0 x0Var;
        u42.g gVar = this.f369882d;
        s0 s0Var = gVar.f369890i;
        Context context = s0Var != null ? s0Var.f20431e : null;
        if (context == null || (baseFinderFeed = gVar.f369889h) == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (finderObject = feedObject.getFinderObject()) == null) {
            return;
        }
        r rVar = gVar.f369891m;
        xe xeVar = rVar instanceof xe ? (xe) rVar : null;
        if (xeVar == null || (x0Var = gVar.f369888g) == null) {
            return;
        }
        kotlinx.coroutines.l.d(x0Var, null, null, new j(context, finderObject, xeVar, this, null), 3, null);
    }
}
