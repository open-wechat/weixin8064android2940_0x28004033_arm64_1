package ca1;

import com.tencent.mm.modelbase.h3;
import java.util.LinkedList;
import wq4.dg3;

/* loaded from: classes4.dex */
public class h2 implements h3 {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f21156d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f21157e;

    /* renamed from: f */
    public final /* synthetic */ j2 f21158f;

    public h2(j2 j2Var, LinkedList linkedList, LinkedList linkedList2) {
        this.f21158f = j2Var;
        this.f21156d = linkedList;
        this.f21157e = linkedList2;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        dg3 dg3Var = (dg3) oVar.f66621b.f66604a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "getUpdateableMsg errType:%d errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        j2 j2Var = this.f21158f;
        if (i16 == 0 && i17 == 0 && (linkedList = dg3Var.f397357d) != null && linkedList.size() > 0) {
            LinkedList linkedList2 = dg3Var.f397357d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "getUpdateableMsg response.updatable_msg_list.size:%d", Integer.valueOf(linkedList2.size()));
            j2.a(j2Var, linkedList2);
            j2.b(j2Var, linkedList2, 0);
            j2.c(j2Var, linkedList2);
            j2Var.h();
        } else if (i16 == 4) {
            j2.d(j2Var, this.f21156d, this.f21157e);
            j2.e(j2Var);
        }
        return 0;
    }
}
