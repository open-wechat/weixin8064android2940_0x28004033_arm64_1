package n53;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.po;
import gf5.sj;
import java.util.LinkedList;
import urgen.ur_54A4.UR_1007;

/* loaded from: classes2.dex */
public final class n0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f308969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ po f308970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f308971f;

    public n0(int i16, po poVar, di5.l lVar) {
        this.f308969d = i16;
        this.f308970e = poVar;
        this.f308971f = lVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        LinkedList linkedList2;
        m2.j("MicroMsg.NativeCgiJavaStatic", "fetchChannelFlow onCgiBack pullType:" + this.f308969d + ", errType:" + i16 + ", errCode:" + i17, null);
        di5.l lVar = this.f308971f;
        if (i16 == 0 && i17 == 0 && oVar.f66621b.f66604a != null) {
            p1 p1Var = (p1) p1.f308979d.a();
            po poVar = this.f308970e;
            UR_1007.UR_7A24(p1Var.getCppPointer(), poVar != null ? poVar.toByteArray() : null);
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            sj sjVar = fVar instanceof sj ? (sj) fVar : null;
            try {
                StringBuilder sb6 = new StringBuilder("mainFlowResp:");
                sb6.append((sjVar == null || (linkedList2 = sjVar.f244292e) == null) ? null : Integer.valueOf(linkedList2.size()));
                m2.j("MicroMsg.NativeCgiJavaStatic", sb6.toString(), null);
                if ((sjVar == null || (linkedList = sjVar.f244292e) == null || linkedList.size() != 0) ? false : true) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.E(31240, 10022, 7);
                }
                byte[] byteArray = sjVar != null ? sjVar.toByteArray() : null;
                if (byteArray == null) {
                    byteArray = new byte[0];
                }
                lVar.invoke(byteArray);
            } catch (Exception e16) {
                lVar.invoke(new byte[0]);
                m2.n("MicroMsg.NativeCgiJavaStatic", e16, "fetchChannelFlow toByteArray", new Object[0]);
            }
        } else {
            lVar.invoke(new byte[0]);
        }
        return 0;
    }
}
