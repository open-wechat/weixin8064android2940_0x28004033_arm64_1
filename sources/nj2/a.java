package nj2;

import gf5.jx;
import kotlin.jvm.internal.o;
import wq4.e54;

/* loaded from: classes2.dex */
public abstract class a {
    public static final jx a(e54 e54Var) {
        o.g(e54Var, "<this>");
        jx jxVar = new jx();
        byte[] bArrInitialProtobufBytes = e54Var.initialProtobufBytes();
        if (bArrInitialProtobufBytes == null) {
            bArrInitialProtobufBytes = e54Var.toByteArray();
        }
        jx from = jxVar.parseFrom(bArrInitialProtobufBytes);
        o.f(from, "parseFrom(...)");
        return from;
    }
}
