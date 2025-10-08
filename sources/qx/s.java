package qx;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.s40;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class s implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ u f340817a;

    public s(u uVar) {
        this.f340817a = uVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        LinkedList linkedList;
        m2.j("RequestShopCardTask", "batchRequestShopCardInfo: errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str, null);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        s40 s40Var = fVar instanceof s40 ? (s40) fVar : null;
        boolean z16 = false;
        u uVar = this.f340817a;
        if (s40Var != null && (linkedList = s40Var.f244158d) != null && linkedList.size() == uVar.c()) {
            z16 = true;
        }
        if (z16) {
            di5.l lVar = uVar.f340822d;
            if (lVar != null) {
                lVar.invoke(s40Var.f244158d);
                return;
            }
            return;
        }
        di5.l lVar2 = uVar.f340822d;
        if (lVar2 != null) {
            lVar2.invoke(null);
        }
    }
}
