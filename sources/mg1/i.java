package mg1;

import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.HashMap;
import java.util.LinkedList;
import s53.e0;
import wq4.gc;

/* loaded from: classes7.dex */
public class i implements p {
    @Override // mg1.p
    public int a(String str, gc gcVar, i8 i8Var) {
        String str2 = new String(gcVar.f399771h.f406577d);
        e0 e0VarG = pg1.k.g().h().g();
        i8Var.g1(str2);
        if (gcVar.f399767d == 50) {
            i8Var.C1(6);
        }
        if (i8Var.getMsgId() == 0) {
            pg1.o.c(i8Var);
            return 0;
        }
        ((k8) e0VarG).Db(gcVar.f399782v, i8Var);
        return 0;
    }

    @Override // mg1.p
    public int b(gc gcVar, boolean z16, i8 i8Var, String str, LinkedList linkedList, HashMap map, boolean z17, long j16) {
        if (i8Var.j() == null) {
            return 0;
        }
        return i8Var.j().getBytes().length;
    }
}
