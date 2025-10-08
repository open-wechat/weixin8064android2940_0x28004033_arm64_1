package i62;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.s52;

/* loaded from: classes3.dex */
public final class j0 {
    public j0(kotlin.jvm.internal.i iVar) {
    }

    public final com.tencent.mm.protobuf.f a(com.tencent.mm.modelbase.f fVar, com.tencent.mm.protobuf.f resp) {
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        kotlin.jvm.internal.o.g(resp, "resp");
        s52 s52Var = (s52) fVar.f66523d;
        if (s52Var == null || (byteString = s52Var.getByteString(1)) == null) {
            return null;
        }
        try {
            resp.parseFrom(byteString.g());
        } catch (Exception e16) {
            m2.m("safeParser", "", e16);
            resp = null;
        }
        if (resp == null) {
            return null;
        }
        return resp;
    }
}
