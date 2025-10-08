package q23;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class k implements kg.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332607a;

    public k(b1 b1Var) {
        this.f332607a = b1Var;
    }

    @Override // kg.a
    public void a(String path, di5.l callback) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(callback, "callback");
    }

    @Override // kg.a
    public byte[] readDataFromURLSync(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        b43.g0 g0Var = b43.g0.f11874a;
        j23.t tVar = this.f332607a.f332565p;
        if (tVar == null) {
            kotlin.jvm.internal.o.o("pkgManagement");
            throw null;
        }
        ByteBuffer byteBufferC = g0Var.c(tVar, path);
        if (byteBufferC == null) {
            return new byte[0];
        }
        byte[] bArr = new byte[byteBufferC.remaining()];
        byteBufferC.get(bArr);
        return bArr;
    }
}
