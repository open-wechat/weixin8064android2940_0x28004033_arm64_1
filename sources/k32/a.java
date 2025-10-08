package k32;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.al2;
import wq4.mf2;
import wq4.ms0;
import wq4.nf2;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class a extends qp2.j {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public a(String username, List cmdList, boolean z16, int i16, String str, int i17, kotlin.jvm.internal.i iVar) {
        ?? r102 = (i17 & 4) != 0 ? 0 : z16;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        al2 al2Var = null;
        boolean z17 = false;
        boolean z18 = false;
        str = (i17 & 16) != 0 ? null : str;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdList, "cmdList");
        super(al2Var, z18 ? 1 : 0, 3, z17 ? 1 : 0);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderoplog";
        lVar.f66577d = 3870;
        mf2 mf2Var = new mf2();
        boolean z19 = true;
        mf2Var.set(1, username);
        mf2Var.getList(2).addAll(cmdList);
        mf2Var.set(3, i4.f235504a.a(3870));
        rq0 rq0Var = (rq0) mf2Var.getCustom(3);
        if (rq0Var != null) {
            rq0Var.set(1, Integer.valueOf((int) r102));
        }
        if (i16 != 0) {
            mf2Var.set(5, Integer.valueOf(i16));
        }
        if (str != null && str.length() != 0) {
            z19 = false;
        }
        if (!z19) {
            mf2Var.set(6, str);
        }
        lVar.f66574a = mf2Var;
        lVar.f66575b = new nf2();
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("[init] username:");
        sb6.append(username);
        sb6.append(", opScene:");
        sb6.append(i16);
        sb6.append(", opUsername");
        sb6.append(str);
        sb6.append(", isMegaVideo:");
        sb6.append((boolean) r102);
        sb6.append(", cmdList:");
        ArrayList arrayList = new ArrayList(ph5.d0.q(cmdList, 10));
        Iterator it = cmdList.iterator();
        while (it.hasNext()) {
            ms0 ms0Var = (ms0) it.next();
            arrayList.add("cmdId:" + ms0Var.getInteger(0) + "#finderUsername:" + ms0Var.getString(2));
        }
        sb6.append(arrayList);
        m2.j("CgiFinderOpLog", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        nf2 resp = (nf2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j("CgiFinderOpLog", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + '}', null);
    }
}
