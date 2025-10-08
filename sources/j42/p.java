package j42;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.ag2;
import wq4.nu0;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public abstract class p {
    public static final qi2.m a(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        zd2 object_extend = finderObject.getObject_extend();
        nu0 nu0Var = object_extend != null ? (nu0) object_extend.getCustom(32) : null;
        zd2 object_extend2 = finderObject.getObject_extend();
        ag2 ag2Var = object_extend2 != null ? (ag2) object_extend2.getCustom(39) : null;
        qi2.m mVar = ag2Var != null ? new qi2.m(ag2Var) : nu0Var != null ? dl2.d0.f214826a.d(nu0Var) : null;
        if (mVar == null || mVar.m() == 0) {
            return null;
        }
        return mVar;
    }

    public static final boolean b(ss0 ss0Var) {
        if (ss0Var != null && ss0Var.getInteger(21) == 23) {
            return true;
        }
        return ss0Var != null && ss0Var.getInteger(21) == 24;
    }
}
