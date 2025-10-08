package qb2;

import wq4.c66;

/* loaded from: classes.dex */
public final class e9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e9 f334304d = new e9();

    public e9() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c66 it = (c66) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(it.getInteger(0));
        sb6.append(':');
        com.tencent.mm.protobuf.g byteString = it.getByteString(4);
        sb6.append(byteString != null ? byteString.hashCode() : 0);
        sb6.append(", ");
        return sb6.toString();
    }
}
