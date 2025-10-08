package th4;

import wq4.ae3;
import wq4.be3;
import wq4.ef0;
import wq4.xj5;

/* loaded from: classes9.dex */
public interface p extends ti4.n {
    void D5(ef0 ef0Var);

    void E(String str);

    default void S1(String params) {
        kotlin.jvm.internal.o.g(params, "params");
    }

    void a6(xj5 xj5Var, ae3 ae3Var, byte[] bArr);

    @Override // ti4.n, ti4.m, ti4.o
    sh4.d c();

    default String c4() {
        return "";
    }

    @Override // ti4.n, ti4.m, ti4.o
    sh4.h d();

    void u5(be3 be3Var, String str);
}
