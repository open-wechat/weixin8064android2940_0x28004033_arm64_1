package u01;

import b32.s1;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import dz0.w6;
import f74.u4;
import gf5.kb0;
import java.util.ArrayList;
import nt0.x1;
import pp2.f5;
import pp2.i5;
import r53.i3;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class e {
    public static final void a(String username, boolean z16, byte[] tingItemData, long j16, String extraInfo, di5.l lVar) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(tingItemData, "tingItemData");
        kotlin.jvm.internal.o.g(extraInfo, "extraInfo");
        try {
            kb0 from = new kb0().parseFrom(tingItemData);
            kotlin.jvm.internal.o.d(from);
            int i16 = u4.g(from) ? 14 : 15;
            i5 i5Var = (i5) bv4.n0.c(i5.class);
            int i17 = z16 ? 2 : 1;
            Long l16 = 0L;
            int i18 = (int) j16;
            t1 t1Var = (t1) i5Var;
            t1Var.getClass();
            t1Var.ga(username, i17, l16.longValue(), false, i18, i16, i18, extraInfo);
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        } catch (Exception e16) {
            m2.e("FlutterTingInteractPlugin", "doFollowFinder exp=" + e16, null);
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        }
    }

    public static final void b(String username, di5.l lVar) {
        kotlin.jvm.internal.o.g(username, "username");
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(username, true);
        gf5.g gVar = new gf5.g();
        gVar.f240165d = username;
        boolean[] zArr = gVar.f240167f;
        zArr[1] = true;
        boolean z16 = false;
        if (d3VarN != null && d3VarN.u2()) {
            z16 = true;
        }
        gVar.f240166e = z16;
        zArr[2] = true;
        if (lVar != null) {
            lVar.invoke(gVar);
        }
    }

    public static final void c(String username, di5.l lVar) {
        com.tencent.mm.modelavatar.r0 r0VarMa;
        com.tencent.mm.modelavatar.q0 q0VarQ0;
        kotlin.jvm.internal.o.g(username, "username");
        String strD = null;
        if (x8.K0(username)) {
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        gf5.h0 h0Var = new gf5.h0();
        h0Var.f240484d = username;
        boolean[] zArr = h0Var.f240488h;
        zArr[1] = true;
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        h0Var.f240485e = x1.c(username);
        zArr[2] = true;
        if (((rt.a0) bv4.n0.c(rt.a0.class)) != null && (r0VarMa = com.tencent.mm.modelavatar.b1.ma()) != null && (q0VarQ0 = r0VarMa.q0(username)) != null) {
            strD = q0VarQ0.d();
        }
        h0Var.f240486f = strD;
        zArr[3] = true;
        if (lVar != null) {
            lVar.invoke(h0Var);
        }
    }

    public static final void d(String[] hashUsernames, di5.l lVar) {
        kotlin.jvm.internal.o.g(hashUsernames, "hashUsernames");
        ArrayList arrayList = new ArrayList();
        for (String str : hashUsernames) {
            wx2.e eVar = (wx2.e) bv4.n0.c(wx2.e.class);
            d3 d3VarAa = eVar != null ? ((vx2.q) eVar).aa(str, 2) : null;
            if (d3VarAa != null) {
                gf5.h0 h0Var = new gf5.h0();
                h0Var.f240484d = d3VarAa.h1();
                boolean[] zArr = h0Var.f240488h;
                zArr[1] = true;
                h0Var.f240485e = d3VarAa.S0();
                zArr[2] = true;
                h0Var.f240487g = str;
                zArr[4] = true;
                arrayList.add(h0Var);
            }
        }
        if (lVar != null) {
            lVar.invoke(arrayList.toArray(new gf5.h0[0]));
        }
    }

    public static final void e(String username, di5.l lVar) {
        String nickname;
        String headUrl;
        kotlin.jvm.internal.o.g(username, "username");
        FinderContact finderContactRd = ((w6) ((f5) bv4.n0.c(f5.class))).rd(username);
        gf5.n nVar = new gf5.n();
        nVar.f242557d = username;
        boolean[] zArr = nVar.f242561h;
        zArr[1] = true;
        boolean z16 = false;
        if (finderContactRd != null) {
            int followFlag = finderContactRd.getFollowFlag();
            ht4.e0 e0Var = s1.E2;
            if (followFlag == s1.G2) {
                z16 = true;
            }
        }
        nVar.f242560g = z16;
        zArr[4] = true;
        String str = "";
        if (finderContactRd == null || (nickname = finderContactRd.getNickname()) == null) {
            nickname = "";
        }
        nVar.f242558e = nickname;
        zArr[2] = true;
        if (finderContactRd != null && (headUrl = finderContactRd.getHeadUrl()) != null) {
            str = headUrl;
        }
        nVar.f242559f = str;
        zArr[3] = true;
        if (lVar != null) {
            lVar.invoke(nVar);
        }
    }

    public static final void f(di5.l lVar) {
        gf5.b0 b0Var = new gf5.b0();
        boolean[] zArr = b0Var.f238433h;
        Object objL = j1.u().d().l(67591, null);
        String str = objL instanceof String ? (String) objL : null;
        if (x8.K0(str)) {
            m2.j("FlutterTingInteractPlugin", "lbs location is null, no cached data!", null);
        } else {
            try {
                kotlin.jvm.internal.o.d(str);
                Integer numValueOf = Integer.valueOf(((String[]) wk5.n0.b0(str, new String[]{","}, false, 0, 6, null).toArray(new String[0]))[0]);
                float fIntValue = Integer.valueOf(r4[2]).intValue() / 1000000.0f;
                b0Var.f238429d = fIntValue;
                zArr[1] = true;
                b0Var.f238430e = Integer.valueOf(r4[3]).intValue() / 1000000.0f;
                zArr[2] = true;
                b0Var.f238431f = numValueOf.intValue();
                zArr[3] = true;
            } catch (Exception e16) {
                m2.e("FlutterTingInteractPlugin", "getCurrentGPSData parse value error.", e16);
            }
        }
        if (lVar != null) {
            lVar.invoke(b0Var);
        }
    }
}
