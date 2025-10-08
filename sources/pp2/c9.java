package pp2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;
import wq4.dl2;
import wq4.fl2;
import wq4.hu2;
import wq4.jk2;
import wq4.kr2;
import wq4.lk2;
import wq4.nc2;
import wq4.nk2;
import wq4.o61;
import wq4.qw0;

/* loaded from: classes9.dex */
public interface c9 {
    static /* synthetic */ Set B(c9 c9Var, String str, di5.l lVar, boolean z16, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disposeRedDotAtPath");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            str2 = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(null);
        }
        return c9Var.o(str, lVar, z16, str2);
    }

    static /* synthetic */ Set O(c9 c9Var, String str, dl2 dl2Var, LinkedList linkedList, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: revokePathRedDot");
        }
        if ((i16 & 4) != 0) {
            linkedList = null;
        }
        return c9Var.d0(str, dl2Var, linkedList);
    }

    static /* synthetic */ List T0(c9 c9Var, String str, String str2, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: revokeRedDot");
        }
        if ((i16 & 4) != 0) {
            lVar = b9.f329410d;
        }
        return c9Var.L(str, str2, lVar);
    }

    static /* synthetic */ void X(c9 c9Var, String str, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkPathAndNotify");
        }
        if ((i16 & 2) != 0) {
            str2 = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(null);
        }
        c9Var.V(str, str2);
    }

    static /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra r(c9 c9Var, String str, String str2, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ctrlInfoAtPath");
        }
        if ((i16 & 2) != 0) {
            str2 = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(null);
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            z17 = true;
        }
        return c9Var.i(str, str2, z16, z17);
    }

    boolean A();

    LinkedList C(String str);

    Set D(String str, String str2);

    void E(String str, String str2, com.tencent.mm.plugin.finder.extension.reddot.ra raVar);

    String E0(int i16);

    void F(int i16);

    void F0(int i16, int i17, int i18, int i19, String str);

    void G(jk2 jk2Var);

    boolean H();

    void H0(fl2 fl2Var);

    int I();

    void J();

    void J0(o61 o61Var);

    void K(boolean z16);

    List L(String str, String str2, di5.l lVar);

    void M(lk2 lk2Var, String str);

    void N(String str, LinkedList linkedList);

    boolean N0(hu2 hu2Var);

    oh5.l P(lk2 lk2Var);

    int P0();

    Set R(String str, int[] iArr, String str2);

    Set R0(String str, int[] iArr);

    nk2 S(String str);

    int S0(String str);

    void T(boolean z16);

    z7 U();

    String U0(String str);

    void V(String str, String str2);

    int V0();

    Set Y();

    void a0(com.tencent.mm.plugin.finder.extension.reddot.ra raVar);

    boolean b(String str, List list);

    kr2 b0(String str, String str2);

    void c0();

    Set d0(String str, dl2 dl2Var, LinkedList linkedList);

    LinkedList e(int i16, String str);

    boolean f0();

    boolean h0(int i16);

    com.tencent.mm.plugin.finder.extension.reddot.ra i(String str, String str2, boolean z16, boolean z17);

    g9 j0();

    void k(RecyclerView recyclerView, int i16);

    void l(int i16, int i17, int i18, String str);

    boolean l0(String str);

    void m(qw0 qw0Var);

    void m0(String str, com.tencent.mm.plugin.finder.extension.reddot.ra raVar);

    Set o(String str, di5.l lVar, boolean z16, String str2);

    nk2 o0(String str, String str2);

    oh5.l p(String str);

    FinderTipsShowEntranceExtInfo p0(int i16);

    com.tencent.mm.plugin.finder.extension.reddot.ra s0();

    void t0();

    JSONObject w0(lk2 lk2Var);

    void x(nc2 nc2Var);

    void x0(boolean z16);

    void y0(boolean z16, String str, h9 h9Var);

    FinderTipsShowEntranceExtInfo z(String str);

    boolean z0();
}
