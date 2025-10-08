package y62;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import wq4.cu2;
import wq4.yn1;

/* loaded from: classes3.dex */
public final class bb implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ cb f430288a;

    public bb(cb cbVar) {
        this.f430288a = cbVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        cu2 cu2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (cu2Var = (cu2) ((yn1) fVar.f66523d).getCustom(3)) != null) {
            j11.w0 w0VarC = uk2.b2.f373613a.c(cu2Var, 1177, null, "", null, true);
            cb cbVar = this.f430288a;
            Context contextB3 = cbVar.B3();
            MMActivity mMActivity = contextB3 instanceof MMActivity ? (MMActivity) contextB3 : null;
            if (mMActivity != null) {
                qb2.d4 d4Var = qb2.d4.f334257a;
                tb2.e liveRoomData = cbVar.getStore().getLiveRoomData();
                com.tencent.mm.plugin.finder.live.view.kc kcVar = cbVar.f208501e;
                d4Var.o(mMActivity, liveRoomData, w0VarC, kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null);
            }
        }
        return oh5.f0.f319900a;
    }
}
