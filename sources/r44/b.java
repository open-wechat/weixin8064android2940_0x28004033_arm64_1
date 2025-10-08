package r44;

import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public interface b {
    static /* synthetic */ void o(b bVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reqGetSelfInfo");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        bVar.q(z16);
    }

    static /* synthetic */ long p(b bVar, String str, String str2, e64.b0 b0Var, int i16, String str3, long j16, float f16, e64.s sVar, e64.r rVar, boolean z16, int i17, Object obj) {
        if (obj == null) {
            return bVar.f(str, str2, b0Var, (i17 & 8) != 0 ? 0 : i16, (i17 & 16) != 0 ? "NOT_SET" : str3, (i17 & 32) != 0 ? 0L : j16, (i17 & 64) != 0 ? 0.0f : f16, (i17 & 128) != 0 ? null : sVar, (i17 & 256) != 0 ? null : rVar, (i17 & 512) != 0 ? true : z16);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateStatus");
    }

    b64.g A(String str, String str2);

    void B(Map map);

    List C();

    List D();

    b64.f E();

    void F(int i16);

    boolean G(b64.g gVar);

    j54.a H();

    boolean I(int i16, String str, int i17);

    void J(String str);

    void K(h54.b bVar, h54.b bVar2);

    List L();

    b64.f M(String str);

    List N();

    xu4.a0 a();

    void b();

    int c();

    boolean d(b64.g gVar);

    List e();

    long f(String str, String str2, e64.b0 b0Var, int i16, String str3, long j16, float f16, e64.s sVar, e64.r rVar, boolean z16);

    boolean g(b64.g gVar);

    void h();

    void i();

    int j(int i16);

    w54.b k();

    int l();

    List m();

    List n();

    void q(boolean z16);

    void r(h54.b bVar, h54.b bVar2);

    boolean s(b64.d dVar);

    void t();

    boolean u(String str);

    boolean v();

    boolean w(b64.d dVar);

    boolean x(String str, boolean z16);

    List y();

    boolean z();
}
