package n53;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.sj;

/* loaded from: classes.dex */
public final class c1 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f308950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f308951e;

    public c1(int i16, di5.l lVar) {
        this.f308950d = i16;
        this.f308951e = lVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        byte[] byteArray = null;
        m2.j("MicroMsg.NativeCgiJavaStatic", "prefetchChannelFlow onCgiBack pullType:" + this.f308950d + ", errType:" + i16 + ", errCode:" + i17, null);
        di5.l lVar = this.f308951e;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            sj sjVar = fVar instanceof sj ? (sj) fVar : null;
            if (sjVar != null) {
                try {
                    byteArray = sjVar.toByteArray();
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
