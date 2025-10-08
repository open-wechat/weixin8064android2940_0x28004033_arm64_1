package j42;

import b32.s1;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.k04;
import wq4.kt2;

/* loaded from: classes2.dex */
public abstract class r {
    public static final boolean a(s1 s1Var) {
        return (s1Var == null || (s1Var.field_extFlag & 16384) == 0) ? false : true;
    }

    public static final boolean b() {
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, bVar.A(), false, 2, null);
        return ((bVarT != null ? bVarT.field_extFlag : 0) & 1024) != 0;
    }

    public static final boolean c(s1 s1Var) {
        return ((s1Var != null ? s1Var.field_additionalFlag : 0L) & 1024) == 1024;
    }

    public static final boolean d(s1 s1Var, long j16) {
        if (s1Var != null) {
            return ((((j16 > 1L ? 1 : (j16 == 1L ? 0 : -1)) == 0 || (j16 > 2L ? 1 : (j16 == 2L ? 0 : -1)) == 0) || (j16 > 4L ? 1 : (j16 == 4L ? 0 : -1)) == 0) && (s1Var.field_messageStatus & j16) == j16) ? false : true;
        }
        return true;
    }

    public static final boolean e(s1 s1Var) {
        long j16 = s1Var != null ? s1Var.field_additionalFlag : 0L;
        return (j16 & 1) == 1 && (j16 & 2) == 2;
    }

    public static final boolean f(s1 s1Var) {
        if (kotlin.jvm.internal.o.b(s1Var != null ? s1Var.O0() : null, k12.b.f285577e.A())) {
            return b();
        }
        return ((s1Var != null ? s1Var.field_extFlag : 0) & 1024) != 0;
    }

    public static final boolean g() {
        kt2 kt2Var;
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((o32.g) ((oh5.n) a20.K0).getValue()).p()).booleanValue()) {
            return false;
        }
        k12.b bVar = k12.b.f285577e;
        q12.b bVarT = k12.a.T(bVar, bVar.A(), false, 2, null);
        return bVarT != null && (kt2Var = (kt2) bVarT.D0().getCustom(52)) != null && kt2Var.getInteger(1) == 1;
    }

    public static final FinderContact h(k04 k04Var) {
        kotlin.jvm.internal.o.g(k04Var, "<this>");
        FinderContact finderContact = new FinderContact();
        finderContact.setUsername(k04Var.getString(0));
        finderContact.setHeadUrl(k04Var.getString(1));
        finderContact.setNickname(k04Var.getString(2));
        finderContact.setAuthInfo((FinderAuthInfo) k04Var.getCustom(3));
        finderContact.setUser_flag(k04Var.getInteger(7));
        return finderContact;
    }

    public static final k04 i(FinderContact finderContact) {
        if (finderContact == null) {
            return null;
        }
        k04 k04Var = new k04();
        k04Var.set(0, finderContact.getUsername());
        k04Var.set(2, finderContact.getNickname());
        k04Var.set(1, finderContact.getHeadUrl());
        k04Var.set(3, finderContact.getAuthInfo());
        k04Var.set(7, Integer.valueOf(finderContact.getUser_flag()));
        return k04Var;
    }
}
