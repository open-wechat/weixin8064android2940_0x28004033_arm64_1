package eg1;

import com.tencent.mm.storage.i8;
import dg1.i;
import java.util.LinkedList;
import wq4.gc;

/* loaded from: classes7.dex */
public class f implements i {
    @Override // dg1.i
    public boolean a(gc gcVar, i8 i8Var) {
        return false;
    }

    @Override // dg1.i
    public int b(String str, gc gcVar, i8 i8Var, dg1.a aVar) {
        String str2 = gcVar.f399771h.f406577d;
        if (str2 != null) {
            i8Var.g1(str2);
        }
        if (gcVar.f399767d != 50) {
            return 1;
        }
        i8Var.C1(6);
        return 1;
    }

    @Override // dg1.i
    public int c(gc gcVar, boolean z16, i8 i8Var, String str, LinkedList linkedList, boolean z17) {
        if (i8Var.getType() == 10000 && i8Var.F0() == 2097152) {
            return -1;
        }
        if (i8Var.j() == null) {
            return 0;
        }
        return i8Var.j().getBytes().length;
    }
}
