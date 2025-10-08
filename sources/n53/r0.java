package n53;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.bb;

/* loaded from: classes.dex */
public final class r0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f308993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f308994e;

    public r0(int i16, di5.l lVar) {
        this.f308993d = i16;
        this.f308994e = lVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        byte[] byteArray = null;
        m2.j("MicroMsg.NativeCgiJavaStatic", "fetchRelatedList onCgiBack pullType:" + this.f308993d + ", errType:" + i16 + ", errCode:" + i17, null);
        di5.l lVar = this.f308994e;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            bb bbVar = fVar instanceof bb ? (bb) fVar : null;
            if (bbVar != null) {
                try {
                    byteArray = bbVar.toByteArray();
                } catch (Exception e16) {
                    lVar.invoke(new byte[0]);
                    m2.n("MicroMsg.NativeCgiJavaStatic", e16, "fetchChannelFlow toByteArray", new Object[0]);
                }
            }
            if (byteArray == null) {
                byteArray = new byte[0];
            }
            lVar.invoke(byteArray);
        } else {
            lVar.invoke(new byte[0]);
        }
        return 0;
    }
}
