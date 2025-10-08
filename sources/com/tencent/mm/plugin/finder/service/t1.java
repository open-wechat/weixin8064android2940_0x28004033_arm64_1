package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.plugin.finder.storage.t40;
import com.tencent.mm.plugin.finder.storage.u40;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import pp2.g5;
import pp2.h5;
import pp2.i5;
import pp2.ua;
import pp2.x7;
import wq4.al2;
import wq4.cy0;
import wq4.eu0;
import wq4.mj;

@cv4.b
/* loaded from: classes9.dex */
public final class t1 extends bv4.w implements i5 {

    /* renamed from: d */
    public final oh5.g f118765d = oh5.h.a(r1.f118746d);

    /* renamed from: e */
    public final oh5.g f118766e = oh5.h.a(s1.f118752d);

    /* renamed from: f */
    public final oh5.g f118767f = oh5.h.a(c1.f118571d);

    /* renamed from: g */
    public final oh5.g f118768g = oh5.h.a(h1.f118622d);

    /* renamed from: h */
    public final Map f118769h = Collections.synchronizedMap(new HashMap());

    /* renamed from: i */
    public final ConcurrentHashMap f118770i = new ConcurrentHashMap();

    public static boolean Ta(t1 t1Var, ua uaVar, boolean z16, long j16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            j16 = -1;
        }
        t1Var.getClass();
        long j17 = uaVar != null ? ((b32.s1) uaVar).field_updateTime : 0L;
        long jCurrentTimeMillis = System.currentTimeMillis() - j17;
        if (j16 == -1) {
            j16 = !z16 ? 86400000L : 120000L;
        }
        boolean z17 = jCurrentTimeMillis >= j16;
        if (z17) {
            StringBuilder sb6 = new StringBuilder("[isContactExpired] current=");
            long j18 = 1000;
            sb6.append(x8.v(System.currentTimeMillis() / j18));
            sb6.append(" time=");
            sb6.append(x8.v(j17 / j18));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", sb6.toString(), null);
        }
        return z17;
    }

    public void Ba(List usernameList, long j16, h5 h5Var) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        if (h5Var == null) {
            h5Var = new h5() { // from class: com.tencent.mm.plugin.finder.service.FinderContactService$getFinderContact$1
                @Override // pp2.h5
                public final void onDone(List<ua> list) {
                }
            };
        }
        Fa(usernameList, h5Var, 0, j16);
    }

    public final h32.p Ca() {
        return (h32.p) ((oh5.n) this.f118768g).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Fa(final java.util.List r22, final pp2.h5 r23, int r24, long r25) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.service.t1.Fa(java.util.List, pp2.h5, int, long):void");
    }

    public void Ia(String str, String str2, g5 g5Var) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ContactService", "username is null.", null);
            if (g5Var != null) {
                g5Var.a(new b32.s1());
                return;
            }
            return;
        }
        if (str2 == null || str2.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ContactService", "sessionId is null.", null);
            if (g5Var != null) {
                g5Var.a(new b32.s1());
                return;
            }
            return;
        }
        b32.s1 s1VarX0 = Ra().x0(str);
        if (s1VarX0 != null) {
            if (!(s1VarX0.G0().length() == 0) && !Ta(this, s1VarX0, false, 0L, 6, null)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", "[getFinderMsgStrangerContact] local completed! result=" + s1VarX0.O0() + '=' + s1VarX0.G0(), null);
                if (g5Var != null) {
                    g5Var.a(s1VarX0);
                    return;
                }
                return;
            }
        }
        if (!cb(s1VarX0) || Ta(this, s1VarX0, false, 0L, 6, null)) {
            h32.p pVarCa = Ca();
            eu0 eu0Var = new eu0();
            eu0Var.set(0, str);
            eu0Var.set(1, str2);
            pVarCa.c(eu0Var, new p1(g5Var));
            return;
        }
        StringBuilder sb6 = new StringBuilder("[getFinderContact] isContactRetryLimited contact=");
        sb6.append(s1VarX0 != null ? s1VarX0.O0() : null);
        com.tencent.mm.sdk.platformtools.m2.e("Finder.ContactService", sb6.toString(), null);
        if (g5Var != null) {
            if (s1VarX0 == null) {
                s1VarX0 = new b32.s1(str);
            }
            g5Var.a(s1VarX0);
        }
    }

    public ua Ka(String str) {
        if (str == null) {
            return null;
        }
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        if (com.tencent.mm.storage.d3.L3(str)) {
            return Ma(str);
        }
        if (com.tencent.mm.storage.d3.N3(str)) {
            return Pa(str);
        }
        if (com.tencent.mm.storage.d3.M3(str)) {
            return Na(str);
        }
        return null;
    }

    public ua Ma(String str) {
        if (str != null) {
            return b32.h.f11556a.b(str);
        }
        return null;
    }

    public ua Na(String str) {
        oh5.f0 f0Var;
        if (str == null) {
            return null;
        }
        b32.s1 s1VarX0 = ((t40) ((oh5.n) this.f118767f).getValue()).x0(str);
        if (s1VarX0 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", "[getLocalFinderMsgAliasContact] " + s1VarX0.O0() + '=' + s1VarX0.G0(), null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", "[getLocalFinderMsgAliasContact] get contact return null. ".concat(str), null);
        }
        return s1VarX0;
    }

    public ua Pa(String str) {
        oh5.f0 f0Var;
        if (str == null) {
            return null;
        }
        b32.s1 s1VarX0 = Ra().x0(str);
        if (s1VarX0 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", "[getLocalFinderStrangerContact] " + s1VarX0.O0() + '=' + s1VarX0.G0(), null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", "[getLocalFinderStrangerContact] get contact return null. ".concat(str), null);
        }
        return s1VarX0;
    }

    public final u40 Ra() {
        return (u40) ((oh5.n) this.f118766e).getValue();
    }

    public void Sa(ua contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        String strO0 = ((b32.s1) contact).O0();
        if (!(strO0.length() > 0)) {
            strO0 = null;
        }
        if (strO0 != null) {
            if (!(contact instanceof b32.s1)) {
                contact = null;
            }
            if (contact != null) {
                b32.s1 s1Var = (b32.s1) contact;
                if (com.tencent.mm.storage.d3.L3(strO0)) {
                    b32.h.f11556a.j(s1Var);
                    return;
                }
                if (com.tencent.mm.storage.d3.N3(strO0)) {
                    Ra().R0(s1Var, true);
                } else if (com.tencent.mm.storage.d3.M3(strO0)) {
                    x7.K((t40) ((oh5.n) this.f118767f).getValue(), s1Var, false, 2, null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.ContactService", "[insertOrUpdateContact] illegel contact", null);
                }
            }
        }
    }

    public void aa(ht4.o0 o0Var) {
        if (o0Var != null) {
            ((w6) bv4.n0.c(w6.class)).yc().add(o0Var);
            ((w6) bv4.n0.c(w6.class)).Zd().add(o0Var);
            ((w6) bv4.n0.c(w6.class)).Xd().add(o0Var);
        }
    }

    public final boolean cb(ua uaVar) {
        return (uaVar != null ? ((b32.s1) uaVar).field_retryCount : 0) >= 3;
    }

    public FinderAuthInfo da(ua uaVar) {
        FinderAuthInfo finderAuthInfoE;
        boolean z16 = uaVar instanceof b32.s1;
        b32.s1 s1Var = z16 ? (b32.s1) uaVar : null;
        mj mjVarA = s1Var != null ? b32.d.a(s1Var, false) : null;
        if (mjVarA != null && (finderAuthInfoE = b32.d.e(mjVarA)) != null) {
            return finderAuthInfoE;
        }
        b32.s1 s1Var2 = z16 ? (b32.s1) uaVar : null;
        if (s1Var2 != null) {
            return s1Var2.field_authInfo;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fa(java.lang.String r23, boolean r24) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.service.t1.fa(java.lang.String, boolean):void");
    }

    public void ga(String str, int i16, long j16, boolean z16, int i17, int i18, int i19, String str2) {
        if (str != null) {
            jm2.d0 d0Var = jm2.d0.f281076e;
            jm2.d0 d0Var2 = jm2.d0.f281076e;
            al2 al2Var = new al2();
            al2Var.set(7, Integer.valueOf(i17));
            al2Var.set(11, str2);
            al2Var.set(5, Integer.valueOf(i19));
            d0Var2.a(str, i16, j16, al2Var, z16, (7904 & 32) != 0 ? 0 : 0, (7904 & 64) != 0 ? "" : null, (7904 & 128) != 0 ? null : null, (7904 & 256) != 0 ? 0 : Integer.valueOf(i18), (7904 & 512) != 0 ? null : null, (7904 & 1024) != 0 ? null : null, (7904 & 2048) != 0 ? 0 : 0, (7904 & 4096) != 0 ? new cy0() : null);
        }
    }

    public void hb(ht4.o0 o0Var) {
        if (o0Var != null) {
            ((w6) bv4.n0.c(w6.class)).yc().remove(o0Var);
            ((w6) bv4.n0.c(w6.class)).Zd().remove(o0Var);
            ((w6) bv4.n0.c(w6.class)).Xd().remove(o0Var);
        }
    }

    public void ma(String str, int i16, Long l16, boolean z16, int i17, int i18) {
        ga(str, i16, l16.longValue(), z16, i17, i18, 0, null);
    }

    public void sa(String username, final g5 callback) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(callback, "callback");
        Fa(ph5.n0.T0(ph5.b0.c(username)), new h5() { // from class: com.tencent.mm.plugin.finder.service.FinderContactService$getFinderContact$2
            @Override // pp2.h5
            public final void onDone(List<ua> list) {
                g5 g5Var = callback;
                kotlin.jvm.internal.o.d(list);
                g5Var.a((ua) ph5.n0.X(list));
            }
        }, 0, -1L);
    }

    public void ya(String str, final g5 callback, int i16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (str != null) {
            Fa(ph5.n0.T0(ph5.b0.c(str)), new h5() { // from class: com.tencent.mm.plugin.finder.service.FinderContactService$getFinderContact$3$1
                @Override // pp2.h5
                public final void onDone(List<ua> list) {
                    g5 g5Var = callback;
                    kotlin.jvm.internal.o.d(list);
                    g5Var.a((ua) ph5.n0.X(list));
                }
            }, i16, -1L);
        }
    }
}
