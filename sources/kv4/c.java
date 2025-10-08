package kv4;

import com.google.protobuf.n8;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public n8 f294315a;

    public final n8 a() {
        n8 n8Var = this.f294315a;
        if (n8Var != null) {
            return n8Var;
        }
        o.o("innerBuilder");
        throw null;
    }

    public byte[] b() {
        n8 n8Var = this.f294315a;
        if (n8Var == null) {
            o.o("innerBuilder");
            throw null;
        }
        byte[] byteArray = n8Var.build().toByteArray();
        o.c(byteArray, "innerBuilder.build().toByteArray()");
        return byteArray;
    }
}
