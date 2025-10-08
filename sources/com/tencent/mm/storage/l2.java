package com.tencent.mm.storage;

import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/storage/l2;", "Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Lcom/tencent/mm/storage/k2;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "compose-image-query_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class l2 extends MvvmStorage<k2> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(jt4.b dbProvider) {
        super(dbProvider);
        kotlin.jvm.internal.o.g(dbProvider, "dbProvider");
    }

    @Override // com.tencent.mm.sdk.storage.mvvm.MvvmStorage, ht4.a1
    /* renamed from: B3 */
    public String getF366429h() {
        return "MicroMsg.ClsLabelInfoStorage";
    }

    public final void L3(String roomId) {
        kotlin.jvm.internal.o.g(roomId, "roomId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ClsLabelInfoStorage", "deleteClsByRoomId >> roomId: ".concat(roomId), null);
        lt4.l lVar = lt4.l.f300493e;
        lt4.i0 i0Var = gl.a2.f248120p;
        i0Var.getClass();
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        int iF = new lt4.f(i0Var.c(), "chat_room_id " + lVar + " ?", new String[]{roomId}).f(this.f182664g.L2());
        StringBuilder sb6 = new StringBuilder("deleteClsByRoomId >> result: ");
        sb6.append(iF);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ClsLabelInfoStorage", sb6.toString(), null);
    }

    public final List M3(String roomId, String isRes, int i16, int i17) {
        kotlin.jvm.internal.o.g(roomId, "roomId");
        kotlin.jvm.internal.o.g(isRes, "isRes");
        lt4.i iVarD = new lt4.m0("chat_room_id", roomId).d(new lt4.m0("is_recognize", isRes));
        lt4.d0 d0VarI = gl.a2.f248120p.i();
        d0VarI.f300464c = "MicroMsg.ClsLabelInfoStorage";
        d0VarI.f300465d = iVarD;
        d0VarI.f300467f = ph5.b0.c(gl.a2.f248121q.u());
        d0VarI.c(i17, i16);
        List listK = d0VarI.a().k(this.f182664g.L2(), k2.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ClsLabelInfoStorage", "getClsImageListByIsRec select result: " + ((ArrayList) listK).size(), null);
        return listK;
    }
}
