package n53;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.d51;

/* loaded from: classes.dex */
public final class w0 implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f309019d;

    public w0(di5.l lVar) {
        this.f309019d = lVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        byte[] byteArray = null;
        m2.j("MicroMsg.NativeCgiJavaStatic", "fetchTopicList onCgiBack errType:" + i16 + ", errCode:" + i17, null);
        di5.l lVar = this.f309019d;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            d51 d51Var = fVar instanceof d51 ? (d51) fVar : null;
            if (d51Var != null) {
                try {
                    byteArray = d51Var.toByteArray();
                } catch (Exception e16) {
                    lVar.invoke(new byte[0]);
                    m2.n("MicroMsg.NativeCgiJavaStatic", e16, "fetchTopicList toByteArray", new Object[0]);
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
