package wb3;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.id2;
import wq4.le2;
import wq4.ve2;
import wq4.zd2;

/* loaded from: classes2.dex */
public abstract class d0 {
    public static final id2 a(le2 le2Var) {
        kotlin.jvm.internal.o.g(le2Var, "<this>");
        id2 id2Var = (id2) le2Var.getCustom(0);
        if (id2Var != null) {
            return id2Var;
        }
        id2 id2Var2 = new id2();
        le2Var.set(0, id2Var2);
        return id2Var2;
    }

    public static final le2 b(zd2 zd2Var) {
        kotlin.jvm.internal.o.g(zd2Var, "<this>");
        le2 le2Var = (le2) zd2Var.getCustom(12);
        if (le2Var != null) {
            return le2Var;
        }
        le2 le2Var2 = new le2();
        zd2Var.set(12, le2Var2);
        return le2Var2;
    }

    public static final zd2 c(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        zd2 object_extend = finderObject.getObject_extend();
        if (object_extend != null) {
            return object_extend;
        }
        zd2 zd2Var = new zd2();
        finderObject.setObject_extend(zd2Var);
        return zd2Var;
    }

    public static final void d(FinderObject finderObject, boolean z16) {
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        le2 le2VarB = b(c(finderObject));
        ve2 ve2Var = (ve2) le2VarB.getCustom(5);
        if (ve2Var == null) {
            ve2Var = new ve2();
            le2VarB.set(5, ve2Var);
        }
        ve2Var.set(0, Integer.valueOf(z16 ? 1 : 0));
    }
}
