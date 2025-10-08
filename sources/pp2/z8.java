package pp2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import wq4.kr2;
import wq4.lk2;
import wq4.qk2;

/* loaded from: classes9.dex */
public interface z8 extends f9, c9 {
    static /* synthetic */ void A0(z8 z8Var, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, String str, boolean z16, String str2, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disposeShowInfoAtCtrlInfo");
        }
        if ((i16 & 8) != 0) {
            str2 = "";
        }
        z8Var.g0(raVar, str, z16, str2);
    }

    static /* synthetic */ List O0(z8 z8Var, String str, String str2, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCtrlInfoByPath");
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if ((i16 & 8) != 0) {
            z17 = true;
        }
        return z8Var.v0(str, str2, z16, z17);
    }

    static /* synthetic */ boolean Q0(z8 z8Var, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, String str, long j16, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setExposeExpiredInfo");
        }
        if ((i16 & 8) != 0) {
            z16 = false;
        }
        return z8Var.h(raVar, str, j16, z16);
    }

    static /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra u0(z8 z8Var, lk2 lk2Var, String str, HashSet hashSet, boolean z16, oh5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addNewRedDotCtrlInfo");
        }
        if ((i16 & 4) != 0) {
            hashSet = new HashSet();
        }
        HashSet hashSet2 = hashSet;
        if ((i16 & 8) != 0) {
            z16 = true;
        }
        boolean z17 = z16;
        if ((i16 & 16) != 0) {
            lVar = null;
        }
        return z8Var.C0(lk2Var, str, hashSet2, z17, lVar);
    }

    static /* synthetic */ boolean y(z8 z8Var, int i16, String str, di5.l lVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearCtrlInfo");
        }
        if ((i17 & 2) != 0) {
            str = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(null);
        }
        if ((i17 & 4) != 0) {
            lVar = y8.f329647d;
        }
        return z8Var.g(i16, str, lVar);
    }

    com.tencent.mm.plugin.finder.extension.reddot.ra C0(lk2 lk2Var, String str, HashSet hashSet, boolean z16, oh5.l lVar);

    void D0(lk2 lk2Var, String str);

    kr2 G0(String str);

    com.tencent.mm.plugin.finder.extension.reddot.ra I0(String str);

    CopyOnWriteArraySet L0();

    Set Q(String str);

    com.tencent.mm.plugin.finder.extension.reddot.ra a(String str, String str2, boolean z16, boolean z17);

    com.tencent.mm.plugin.finder.extension.reddot.ra c(String str);

    void f(String str);

    boolean g(int i16, String str, di5.l lVar);

    void g0(com.tencent.mm.plugin.finder.extension.reddot.ra raVar, String str, boolean z16, String str2);

    boolean h(com.tencent.mm.plugin.finder.extension.reddot.ra raVar, String str, long j16, boolean z16);

    HashMap i0(String str, String str2, String str3, String str4);

    qk2 r0(int i16);

    boolean s(String str, com.tencent.mm.plugin.finder.extension.reddot.ra raVar);

    List v0(String str, String str2, boolean z16, boolean z17);
}
