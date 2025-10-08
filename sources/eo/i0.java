package eo;

/* loaded from: classes2.dex */
public abstract class i0 {
    public static final byte[] a(com.tencent.mm.protobuf.f fVar) {
        byte[] bArrInitialProtobufBytes;
        if (fVar != null && (bArrInitialProtobufBytes = fVar.initialProtobufBytes()) != null) {
            return bArrInitialProtobufBytes;
        }
        if (fVar != null) {
            return fVar.toByteArray();
        }
        return null;
    }
}
