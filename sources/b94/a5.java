package b94;

import com.tencent.unit_rc.UnitRCLog;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public abstract class a5 {
    public static final byte[][] a(com.tencent.mm.protobuf.f[] fVarArr) {
        kotlin.jvm.internal.o.g(fVarArr, "<this>");
        ArrayList arrayList = new ArrayList(fVarArr.length);
        int length = fVarArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            com.tencent.mm.protobuf.f fVar = fVarArr[i16];
            byte[] byteArray = fVar != null ? fVar.toByteArray() : null;
            if (byteArray == null) {
                byteArray = new byte[0];
            }
            arrayList.add(byteArray);
        }
        return (byte[][]) arrayList.toArray(new byte[0][]);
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

    public static final com.tencent.mm.protobuf.f[] c(byte[][] bArr, com.tencent.mm.protobuf.f[] message) {
        kotlin.jvm.internal.o.g(bArr, "<this>");
        kotlin.jvm.internal.o.g(message, "message");
        int length = message.length;
        for (int i16 = 0; i16 < length; i16++) {
            b(bArr[i16], message[i16]);
        }
        return message;
    }

    public static final com.tencent.mm.protobuf.f d(byte[] bArr, com.tencent.mm.protobuf.f message) {
        kotlin.jvm.internal.o.g(bArr, "<this>");
        kotlin.jvm.internal.o.g(message, "message");
        com.tencent.mm.protobuf.f fVarB = b(bArr, message);
        return fVarB == null ? message : fVarB;
    }
}
