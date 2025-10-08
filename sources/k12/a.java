package k12;

import android.content.Context;
import d05.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import q12.c;
import q12.e;
import q12.f;
import q12.i;
import q12.j;
import wq4.z61;

/* loaded from: classes9.dex */
public interface a extends d {
    static /* synthetic */ List J0(a aVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFinderAccounts");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return aVar.m1(z16);
    }

    static /* synthetic */ String N0(a aVar, String str, String str2, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWxDisplayName");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        return aVar.i3(str, str2, z16);
    }

    static /* synthetic */ q12.b T(a aVar, String str, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFinderAccountBy");
        }
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        return aVar.r0(str, z16);
    }

    static /* synthetic */ q12.b q(a aVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFinderMasterAccount");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return aVar.k3(z16);
    }

    static /* synthetic */ q12.b v2(a aVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFinderDefaultAccount");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return aVar.J1(z16);
    }

    String A();

    z61 A2();

    boolean B0(f fVar, j jVar);

    String D2(Context context);

    boolean E();

    void F(j jVar);

    boolean H1(String str);

    q12.b J1(boolean z16);

    i O2(String str);

    boolean P2(c cVar, j jVar);

    Object Q0(int i16, Continuation continuation);

    void U0(String str);

    void V2(Context context);

    Object Y(q12.a aVar, Continuation continuation);

    void Z(Context context, String str);

    boolean h(String str);

    com.tencent.mm.modelbase.i i0(int i16);

    String i3(String str, String str2, boolean z16);

    q12.b k3(boolean z16);

    void l0(String str, String str2);

    String m0();

    List m1(boolean z16);

    void q2(j jVar);

    q12.b r0(String str, boolean z16);

    Object r2(String str, Continuation continuation);

    void s0(String str, j jVar);

    ArrayList s2();

    e u1();

    boolean u2();

    void w3(String str, i iVar);

    void x1(boolean z16);

    com.tencent.mm.modelbase.i z1(String str);

    List z3(boolean z16);
}
