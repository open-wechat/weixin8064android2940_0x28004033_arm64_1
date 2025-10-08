package k32;

import b32.s1;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import pp2.xa;
import wq4.au0;
import wq4.ns0;
import wq4.ta2;
import wq4.z43;

/* loaded from: classes9.dex */
public final class q0 extends u0 implements bv4.m {

    /* renamed from: e */
    public static final q0 f286042e = new q0();

    /* renamed from: f */
    public static final String f286043f = "Finder.FinderModifyUserService";

    @Override // k32.u0
    public com.tencent.mm.protobuf.g f(Object obj) {
        ta2 cmdBufItem = (ta2) obj;
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        return com.tencent.mm.protobuf.g.b(cmdBufItem.toByteArray());
    }

    @Override // k32.u0
    public int o() {
        return 1;
    }

    @Override // k32.u0
    public String p() {
        return f286043f;
    }

    @Override // k32.u0
    public void q(String username, Object obj, ns0 cmdRef) {
        b32.g gVar;
        s1 s1VarB;
        ta2 cmdBufItem = (ta2) obj;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(cmdBufItem, "cmdBufItem");
        kotlin.jvm.internal.o.g(cmdRef, "cmdRef");
        int integer = cmdRef.getInteger(1);
        String str = f286043f;
        m2.j(str, "[handleUpdateResult] username=" + username + ", retCode=" + integer, null);
        if (integer != 0 || (s1VarB = (gVar = b32.h.f11556a).b(username)) == null) {
            return;
        }
        q12.c cVar = new q12.c(username);
        String string = cmdBufItem.getString(0);
        if (string != null) {
            s1VarB.field_nickname = string;
            cVar.field_nickname = string;
        }
        String string2 = cmdBufItem.getString(1);
        if (string2 != null) {
            s1VarB.field_signature = string2;
            cVar.field_signature = string2;
        }
        String string3 = cmdBufItem.getString(3);
        if (string3 != null) {
            s1VarB.field_avatarUrl = string3;
            cVar.field_avatarUrl = string3;
        }
        k12.b bVar = k12.b.f285577e;
        bVar.P2(cVar, q12.j.f332228g);
        gVar.o(s1VarB);
        String field_username = s1VarB.field_username;
        kotlin.jvm.internal.o.f(field_username, "field_username");
        q12.b bVarT = k12.a.T(bVar, field_username, false, 2, null);
        int i16 = bVarT != null ? bVarT.field_extFlag : 0;
        if (cmdBufItem.getInteger(18) == 1) {
            i16 |= 262144;
            m2.j(str, "showFinderInWxSwitch turn on", null);
        } else if (cmdBufItem.getInteger(18) == 2) {
            i16 &= -262145;
            m2.j(str, "showFinderInWxSwitch turn off", null);
        }
        q12.c cVar2 = new q12.c(s1VarB.O0());
        cVar2.field_extFlag = i16;
        bVar.P2(cVar2, q12.j.f332234p);
    }

    public void s(boolean z16, xa xaVar, String str) {
        ta2 ta2Var = new ta2();
        ta2Var.set(29, Integer.valueOf(z16 ? 1 : 2));
        if (str != null) {
            u0.b(f286042e, str, ta2Var, xaVar, false, true, 8, null);
        }
    }

    public void t(boolean z16, xa xaVar, String str) {
        ta2 ta2Var = new ta2();
        ta2Var.set(26, Integer.valueOf(z16 ? 1 : 2));
        if (str != null) {
            u0.b(f286042e, str, ta2Var, xaVar, false, false, 24, null);
        }
    }

    public void u(String coverUrl, xa xaVar, String str) {
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        ta2 ta2Var = new ta2();
        ta2Var.set(20, coverUrl);
        if (str != null) {
            u0.b(f286042e, str, ta2Var, xaVar, false, true, 8, null);
        }
    }

    public void v(String country, String province, String city, int i16, xa xaVar, String str) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(country, "country");
        kotlin.jvm.internal.o.g(province, "province");
        kotlin.jvm.internal.o.g(city, "city");
        ta2 ta2Var = new ta2();
        ta2Var.set(4, country);
        ta2Var.set(5, province);
        ta2Var.set(6, city);
        ta2Var.set(11, Integer.valueOf(i16));
        z43 z43Var = ((to2.c0) d05.u.f207372a.e(w6.class).a(to2.c0.class)).f366176e;
        if (z43Var != null) {
            ta2Var.set(17, new au0());
            au0 au0Var = (au0) ta2Var.getCustom(17);
            if (au0Var != null) {
                au0Var.set(0, z43Var.f415729d);
            }
            au0 au0Var2 = (au0) ta2Var.getCustom(17);
            if (au0Var2 != null) {
                au0Var2.set(1, z43Var.f415730e);
            }
            au0 au0Var3 = (au0) ta2Var.getCustom(17);
            if (au0Var3 != null) {
                au0Var3.set(2, z43Var.f415731f);
            }
            if (str != null) {
                u0.b(f286042e, str, ta2Var, xaVar, false, false, 24, null);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                return;
            }
        }
        if (str != null) {
            u0.b(this, str, ta2Var, xaVar, false, false, 24, null);
        }
    }

    public void w(int i16, int i17, xa xaVar, String str) {
        ta2 ta2Var = new ta2();
        if (i17 == 0) {
            ta2Var.set(23, Integer.valueOf(i16));
        } else if (i17 == 1) {
            ta2Var.set(28, Integer.valueOf(i16));
        } else if (i17 == 2) {
            ta2Var.set(27, Integer.valueOf(i16));
        }
        if (str != null) {
            u0.b(f286042e, str, ta2Var, xaVar, false, false, 24, null);
        }
    }

    public void x(int i16, int i17, xa xaVar, String str) {
        ta2 ta2Var = new ta2();
        ta2Var.set(7, Integer.valueOf(i16));
        ta2Var.set(12, Integer.valueOf(i17));
        if (str != null) {
            u0.b(f286042e, str, ta2Var, xaVar, false, false, 24, null);
        }
    }

    public void y(boolean z16, xa xaVar, String str) {
        ta2 ta2Var = new ta2();
        ta2Var.set(18, Integer.valueOf(z16 ? 1 : 2));
        if (str != null) {
            u0.b(f286042e, str, ta2Var, xaVar, false, false, 24, null);
        }
    }
}
