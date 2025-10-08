package ca1;

import com.tencent.mm.modelbase.h3;
import java.util.LinkedList;
import wq4.a43;

/* loaded from: classes4.dex */
public class i2 implements h3 {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f21160d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f21161e;

    /* renamed from: f */
    public final /* synthetic */ j2 f21162f;

    public i2(j2 j2Var, LinkedList linkedList, LinkedList linkedList2) {
        this.f21162f = j2Var;
        this.f21160d = linkedList;
        this.f21161e = linkedList2;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        a43 a43Var = (a43) oVar.f66621b.f66604a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "GetChatToolMsg errType:%d errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        j2 j2Var = this.f21162f;
        if (i16 != 0 || i17 != 0 || (linkedList = a43Var.f394425d) == null || linkedList.size() <= 0) {
            if (i16 != 4) {
                return 0;
            }
            j2.d(j2Var, this.f21160d, this.f21161e);
            j2.e(j2Var);
            return 0;
        }
        LinkedList linkedList2 = a43Var.f394425d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaUpdateableMsgService", "GetChatToolMsg response.updatable_msg_list.size:%d", Integer.valueOf(linkedList2.size()));
        j2.a(j2Var, linkedList2);
        j2.b(j2Var, linkedList2, 1);
        j2.c(j2Var, linkedList2);
        j2Var.h();
        return 0;
    }
}
