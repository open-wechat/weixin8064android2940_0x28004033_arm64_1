package uo0;

import android.view.MenuItem;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import tw4.t4;

/* loaded from: classes6.dex */
public final class u implements t4 {

    /* renamed from: d */
    public final /* synthetic */ f0 f374614d;

    public u(f0 f0Var) {
        this.f374614d = f0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        pq0.a0 a0VarF4;
        int itemId = menuItem.getItemId();
        f0 f0Var = this.f374614d;
        if (itemId == 1) {
            pq0.a0 a0VarF42 = f0Var.f4();
            if (a0VarF42 == null) {
                return;
            }
            Object objP3 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.P3(f0Var, "key_dest_segment_id", null, 2, null);
            pq0.r rVarK = a0VarF42.K(objP3 instanceof MJID ? (MJID) objP3 : null);
            pq0.f fVar = rVarK instanceof pq0.f ? (pq0.f) rVarK : null;
            if (fVar == null) {
                return;
            }
            MJTime mJTimeAdd = fVar.h().add(fVar.g());
            kotlin.jvm.internal.o.f(mJTimeAdd, "add(...)");
            fVar.w(mJTimeAdd);
            fVar.v(a0VarF42.f329777g.c());
            kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new c(f0Var, null), 3, null);
            return;
        }
        if (itemId == 2 && (a0VarF4 = f0Var.f4()) != null) {
            Object objP32 = com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.P3(f0Var, "key_dest_segment_id", null, 2, null);
            pq0.r rVarK2 = a0VarF4.K(objP32 instanceof MJID ? (MJID) objP32 : null);
            pq0.f fVar2 = rVarK2 instanceof pq0.f ? (pq0.f) rVarK2 : null;
            if (fVar2 == null) {
                return;
            }
            MJTime mJTimeY3 = f0Var.G3().Y3();
            pq0.v vVar = a0VarF4.f329777g;
            pq0.r rVarF = vVar.f(mJTimeY3);
            if (rVarF == null) {
                return;
            }
            MJTime mJTimeAdd2 = fVar2.h().add(fVar2.g());
            kotlin.jvm.internal.o.f(mJTimeAdd2, "add(...)");
            fVar2.w(mJTimeAdd2);
            fVar2.v(vVar.c());
            MJTime endTime = rVarF.i().getEndTime();
            kotlin.jvm.internal.o.f(endTime, "getEndTime(...)");
            fVar2.v(endTime);
            fVar2.w(rVarF.f());
            kotlinx.coroutines.l.d(f0Var.getMainScope(), null, null, new b(f0Var, null), 3, null);
        }
    }
}
