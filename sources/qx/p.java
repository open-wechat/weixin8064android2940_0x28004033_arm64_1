package qx;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.o40;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class p implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ r f340810a;

    public p(r rVar) {
        this.f340810a = rVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        LinkedList linkedList;
        m2.j("RequestProductCardTask", "batchRequestProductCardInfo: errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str, null);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        o40 o40Var = fVar instanceof o40 ? (o40) fVar : null;
        boolean z16 = false;
        r rVar = this.f340810a;
        if (o40Var != null && (linkedList = o40Var.f242914d) != null && linkedList.size() == rVar.c()) {
            z16 = true;
        }
        if (z16) {
            di5.l lVar = rVar.f340815d;
            if (lVar != null) {
                lVar.invoke(o40Var.f242914d);
                return;
            }
            return;
        }
        di5.l lVar2 = rVar.f340815d;
        if (lVar2 != null) {
            lVar2.invoke(null);
        }
    }
}
