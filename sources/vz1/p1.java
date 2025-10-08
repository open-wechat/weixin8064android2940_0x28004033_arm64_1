package vz1;

import java.util.LinkedList;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class p1 {
    public p1(kotlin.jvm.internal.i iVar) {
    }

    public final zk0 a(tl0 tl0Var, String dataId) {
        LinkedList<zk0> linkedList;
        zk0 zk0VarA;
        kotlin.jvm.internal.o.g(dataId, "dataId");
        if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
            return null;
        }
        for (zk0 zk0Var : linkedList) {
            if (kotlin.jvm.internal.o.b(zk0Var.T, dataId)) {
                return zk0Var;
            }
            if (zk0Var.I == 17 && (zk0VarA = q1.f387428a.a(zk0Var.f416102p2, dataId)) != null) {
                return zk0VarA;
            }
        }
        return null;
    }
}
