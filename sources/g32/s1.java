package g32;

import java.util.LinkedList;
import wq4.kd;
import wq4.l12;
import wq4.m12;
import wq4.oh5;

/* loaded from: classes3.dex */
public final class s1 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(int i16, String finderUsername, LinkedList sensitiveWords) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(sensitiveWords, "sensitiveWords");
        l12 l12Var = new l12();
        l12Var.set(1, i4.f235504a.a(11726));
        l12Var.set(2, Integer.valueOf(i16));
        l12Var.set(4, finderUsername);
        l12Var.set(3, sensitiveWords);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = l12Var;
        m12 m12Var = new m12();
        m12Var.set(0, new kd());
        kd kdVar = (kd) m12Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = m12Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivesensitivewordmanage";
        lVar.f66577d = 11726;
        k(lVar.a());
    }
}
