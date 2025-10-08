package et1;

import com.tencent.unit_rc.UnitRCLog;

/* loaded from: classes9.dex */
public abstract class i {
    public static final com.tencent.mm.protobuf.f a(byte[] bArr, com.tencent.mm.protobuf.f message) {
        kotlin.jvm.internal.o.g(bArr, "<this>");
        kotlin.jvm.internal.o.g(message, "message");
        com.tencent.mm.protobuf.f fVarB = b(bArr, message);
        return fVarB == null ? message : fVarB;
    }

    public static final com.tencent.mm.protobuf.f b(byte[] bArr, com.tencent.mm.protobuf.f fVar) {
        kotlin.jvm.internal.o.g(bArr, "<this>");
        if (fVar != null) {
            try {
                fVar.parseFrom(bArr);
            } catch (jl5.b e16) {
                UnitRCLog.error("toMessage error: " + e16.getMessage() + ", " + oh5.a.b(e16));
                return null;
            }
        }
        return fVar;
    }
}
