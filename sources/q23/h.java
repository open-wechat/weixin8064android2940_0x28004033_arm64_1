package q23;

import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class h implements x7.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332599a;

    public h(b1 b1Var) {
        this.f332599a = b1Var;
    }

    @Override // x7.c
    public String a() {
        return "appbrand_file";
    }

    @Override // x7.c
    public boolean accept(Object obj) {
        return true;
    }

    @Override // x7.c
    public x7.b b(Object obj, ImageDecodeConfig imageDecodeConfig) {
        x7.b bVar = new x7.b();
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        b1 b1Var = this.f332599a;
        m2.j(b1Var.L, "fetch data ".concat(str), null);
        b43.g0 g0Var = b43.g0.f11874a;
        j23.t tVar = b1Var.f332565p;
        if (tVar == null) {
            kotlin.jvm.internal.o.o("pkgManagement");
            throw null;
        }
        ByteBuffer byteBufferC = g0Var.c(tVar, str);
        if (byteBufferC != null) {
            bVar.f421181a = new ue.a(byteBufferC);
        } else {
            m2.e(b1Var.L, "fetch " + str + " failed", null);
            bVar.f421182b = "Read file " + str + " failed";
        }
        return bVar;
    }
}
