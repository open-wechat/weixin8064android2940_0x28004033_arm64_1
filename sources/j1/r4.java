package j1;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import java.util.Collection;

/* loaded from: classes12.dex */
public abstract class r4 {
    public static final d5 a(di5.a calculation) {
        b5 b5Var = s4.f275790a;
        kotlin.jvm.internal.o.g(calculation, "calculation");
        return new w1(calculation);
    }

    public static final u2 b(Object obj, q4 policy) {
        kotlin.jvm.internal.o.g(policy, "policy");
        int i16 = c.f275567a;
        return new ParcelableSnapshotMutableState(obj, policy);
    }

    public static /* synthetic */ u2 c(Object obj, q4 q4Var, int i16, Object obj2) {
        if ((i16 & 2) != 0) {
            q4Var = g5.f275617a;
        }
        return b(obj, q4Var);
    }

    public static final void d(di5.l start, di5.l done, di5.a block) {
        b5 b5Var = s4.f275790a;
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(done, "done");
        kotlin.jvm.internal.o.g(block, "block");
        b5 b5Var2 = s4.f275790a;
        l1.e eVar = (l1.e) b5Var2.a();
        try {
            Collection collection = (l1.e) b5Var2.a();
            if (collection == null) {
                collection = m1.l.f301921f;
            }
            b5Var2.b(collection.add((Object) new oh5.l(start, done)));
            block.invoke();
        } finally {
            b5Var2.b(eVar);
        }
    }

    public static final d5 e(Object obj, o oVar, int i16) {
        y0 y0Var = (y0) oVar;
        y0Var.U(-1058319986);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i17 = o.f275753a;
        if (objY == n.f275719a) {
            objY = c(obj, null, 2, null);
            y0Var.g0(objY);
        }
        y0Var.o(false);
        u2 u2Var = (u2) objY;
        u2Var.setValue(obj);
        y0Var.o(false);
        return u2Var;
    }

    public static final kotlinx.coroutines.flow.j f(di5.a block) {
        kotlin.jvm.internal.o.g(block, "block");
        return new kotlinx.coroutines.flow.l2(new a5(block, null));
    }
}
