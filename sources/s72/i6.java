package s72;

import wq4.b66;

/* loaded from: classes.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final i6 f353016d = new i6();

    public i6() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b66 b66Var = (b66) obj;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(b66Var.getInteger(0));
        sb6.append(':');
        com.tencent.mm.protobuf.g byteString = b66Var.getByteString(2);
        sb6.append(byteString != null ? byteString.hashCode() : 0);
        sb6.append(", ");
        return sb6.toString();
    }
}
