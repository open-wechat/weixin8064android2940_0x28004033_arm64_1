package sn0;

import android.database.Cursor;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.plugin.fts.logic.f3;
import com.tencent.mm.plugin.fts.logic.h3;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.t7;
import r53.i3;
import wk5.p0;
import ww.j1;

/* loaded from: classes7.dex */
public final class f0 {

    /* renamed from: a */
    public static final /* synthetic */ f0 f357588a = new f0();

    /* renamed from: b */
    public static final oh5.g f357589b = oh5.h.a(e0.f357586d);

    /* renamed from: c */
    public static final oh5.g f357590c = oh5.h.a(r.f357613d);

    /* renamed from: d */
    public static final oh5.g f357591d = oh5.h.a(u.f357616d);

    /* renamed from: e */
    public static final oh5.g f357592e = oh5.h.a(s.f357614d);

    /* renamed from: f */
    public static final oh5.g f357593f = oh5.h.a(q.f357612d);

    /* renamed from: g */
    public static final oh5.g f357594g = oh5.h.a(t.f357615d);

    /* renamed from: h */
    public static final oh5.g f357595h = oh5.h.a(v.f357617d);

    /* renamed from: i */
    public static final oh5.g f357596i = oh5.h.a(z.f357621d);

    /* renamed from: j */
    public static final oh5.g f357597j = oh5.h.a(a0.f357579d);

    /* renamed from: k */
    public static final oh5.g f357598k = oh5.h.a(y.f357620d);

    /* renamed from: l */
    public static final oh5.g f357599l = oh5.h.a(c0.f357582d);

    /* renamed from: m */
    public static final oh5.g f357600m = oh5.h.a(d0.f357585d);

    /* renamed from: n */
    public static final oh5.g f357601n = oh5.h.a(b0.f357581d);

    /* renamed from: o */
    public static final oh5.g f357602o = oh5.h.a(x.f357619d);

    /* renamed from: p */
    public static final oh5.g f357603p = oh5.h.a(w.f357618d);

    /* JADX WARN: Removed duplicated region for block: B:30:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(java.lang.String r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "talker"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.Class<sn0.g0> r0 = sn0.g0.class
            bv4.m r0 = bv4.n0.c(r0)
            sn0.g0 r0 = (sn0.g0) r0
            r1 = r0
            ww.j1 r1 = (ww.j1) r1
            r1.getClass()
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            r3 = r10
            com.tencent.mm.storage.i8 r0 = sn0.g0.qd(r1, r2, r3, r5, r6, r7)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L39
            java.lang.String r3 = r0.V0()
            boolean r9 = kotlin.jvm.internal.o.b(r3, r9)
            if (r9 == 0) goto L35
            long r3 = r0.getMsgId()
            int r9 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r9 != 0) goto L35
            r9 = r1
            goto L36
        L35:
            r9 = r2
        L36:
            if (r9 == 0) goto L39
            goto L3a
        L39:
            r0 = 0
        L3a:
            if (r0 == 0) goto L3d
            goto L3e
        L3d:
            r1 = r2
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sn0.f0.a(java.lang.String, long):boolean");
    }

    public final int b(String str, long j16) {
        ((j1) ((g0) n0.c(g0.class))).getClass();
        k8 k8VarKa = ((u1) ((i3) rg0.j1.s(i3.class))).Ka();
        boolean zD = g0.U0.d();
        k8VarKa.getClass();
        i8 i8VarCh = g0.ch(str, j16);
        String strV0 = i8VarCh.V0();
        if (zD && !TextUtils.equals(str, strV0)) {
            Throwable th6 = new Throwable();
            boolean z16 = x8.f182599a;
            String strC = c4.c(th6);
            m2.j("MicroMsg.MsgInfoStorage", "found different talker[%s -> %s], stack: %s", strV0, str, strC);
            ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
            errorMsgInfoStruct.f53339e = 3011L;
            errorMsgInfoStruct.r(strC);
            errorMsgInfoStruct.k();
        }
        k8VarKa.f183580s.a((int) (x8.i1() / 86400), i8VarCh.P0(), i8VarCh.getCreateTime() / 1000, true);
        int iDelete = k8VarKa.f183579r.delete(k8VarKa.sa(j16), "msgId=?", new String[]{"" + j16});
        h3 h3Var = (h3) ((t7) n0.c(t7.class));
        h3Var.getClass();
        if (!rg0.j1.a()) {
            throw new nt0.c();
        }
        try {
            com.tencent.mm.plugin.fts.o oVar = ((com.tencent.mm.plugin.fts.d0) n0.c(com.tencent.mm.plugin.fts.d0.class)).f129185f;
            if (oVar != null) {
                oVar.g(j16);
            } else {
                ((com.tencent.mm.plugin.fts.d0) n0.c(com.tencent.mm.plugin.fts.d0.class)).f129183d.b(65536, new f3(h3Var, j16));
                m2.j("MicroMsg.FTS.FTSDeleteMsgLogic", "syncDeleteSingleMsg post task to fts task daemon %d", Long.valueOf(j16));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.FTSDeleteMsgLogic", e16, "syncDeleteSingleMsg", new Object[0]);
        }
        if (iDelete != 0) {
            k8VarKa.doNotify("delete_id " + j16);
            s53.d0 d0Var = new s53.d0(strV0, "delete", i8VarCh, 0, 1);
            d0Var.f351950g = j16;
            d0Var.f351951h = i8VarCh.y0();
            k8VarKa.e0(d0Var);
        } else {
            ql3.f.INSTANCE.idkeyStat(111L, 245L, 1L, false);
        }
        return iDelete;
    }

    public final boolean c(v55.m businessType) {
        kotlin.jvm.internal.o.g(businessType, "businessType");
        return businessType == v55.m.f378939i && ((Boolean) ((oh5.n) f357603p).getValue()).booleanValue();
    }

    public final boolean d() {
        return ((Boolean) ((oh5.n) f357595h).getValue()).booleanValue();
    }

    public final boolean e() {
        return ((Boolean) ((oh5.n) f357602o).getValue()).booleanValue();
    }

    public final boolean f() {
        return ((Boolean) ((oh5.n) f357598k).getValue()).booleanValue();
    }

    public final boolean g() {
        return ((Boolean) ((oh5.n) f357596i).getValue()).booleanValue();
    }

    public final boolean h() {
        return ((Boolean) ((oh5.n) f357597j).getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) ((oh5.n) f357599l).getValue()).booleanValue();
    }

    public final boolean j() {
        return ((Boolean) ((oh5.n) f357600m).getValue()).booleanValue();
    }

    public final i8 k(String str, long j16) {
        bv4.m mVarC = n0.c(g0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        i8 i8VarQd = g0.qd((g0) mVarC, str, j16, null, 4, null);
        if (i8VarQd != null) {
            if (i8VarQd.getMsgId() == j16 && kotlin.jvm.internal.o.b(i8VarQd.V0(), str) && i8VarQd.getMsgId() != 0) {
                return i8VarQd;
            }
        }
        return null;
    }

    public final i8 l(String str, long j16) {
        ((j1) ((g0) n0.c(g0.class))).getClass();
        i8 i8VarH2 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(str, j16);
        if (i8VarH2.P0() == j16 && kotlin.jvm.internal.o.b(i8VarH2.V0(), str) && i8VarH2.getMsgId() != 0) {
            return i8VarH2;
        }
        return null;
    }

    public final i8 m(g73.a msgIdTalker) {
        kotlin.jvm.internal.o.g(msgIdTalker, "msgIdTalker");
        bv4.m mVarC = n0.c(g0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return g0.qd((g0) mVarC, msgIdTalker.a(), msgIdTalker.f236580a, null, 4, null);
    }

    public final i8 n(String str, long j16) {
        bv4.m mVarC = n0.c(g0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        return g0.qd((g0) mVarC, str, j16, null, 4, null);
    }

    public final i8 o(String str, long j16, boolean z16) {
        return ((j1) ((g0) n0.c(g0.class))).aa(str, j16, Boolean.valueOf(z16));
    }

    public final String p(Throwable throwable) {
        kotlin.jvm.internal.o.g(throwable, "throwable");
        return p0.y0(oh5.a.b(throwable), 1000);
    }

    public final long q(String str, long j16) {
        ((j1) ((g0) n0.c(g0.class))).getClass();
        Cursor cursorK = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().f183579r.k(((u1) ((i3) rg0.j1.s(i3.class))).Ka().sa(j16), new String[]{"msgSvrId"}, "msgId=?", new String[]{"" + j16}, null, null, null, 2);
        kotlin.jvm.internal.o.f(cursorK, "query(...)");
        long j17 = cursorK.moveToFirst() ? cursorK.getLong(0) : 0L;
        cursorK.close();
        return j17;
    }

    public final long r(g73.f simpleMsgInfo) {
        String string;
        kotlin.jvm.internal.o.g(simpleMsgInfo, "simpleMsgInfo");
        ((j1) ((g0) n0.c(g0.class))).getClass();
        i8 i8Var = new i8();
        int i16 = simpleMsgInfo.f236587d;
        i8Var.setMsgId(simpleMsgInfo.getLong(i16 + 0));
        i8Var.v1(simpleMsgInfo.getLong(i16 + 1));
        i8Var.G1(simpleMsgInfo.getString(i16 + 3));
        i8Var.h1(simpleMsgInfo.getLong(i16 + 2));
        i8Var.p1(simpleMsgInfo.getInteger(i16 + 9));
        i8Var.r3(simpleMsgInfo.getString(i16 + 12));
        i8Var.setType(simpleMsgInfo.getInteger(i16 + 4));
        i8Var.C1(simpleMsgInfo.getInteger(i16 + 7));
        i8Var.i1(simpleMsgInfo.getInteger(i16 + 10));
        int i17 = i16 + 11;
        if (wk5.n0.K(simpleMsgInfo.getString(i17))) {
            string = simpleMsgInfo.getString(i16 + 13);
        } else {
            string = simpleMsgInfo.getString(i17) + ":\n" + simpleMsgInfo.getString(i16 + 13);
        }
        i8Var.g1(string);
        return ((u1) ((i3) rg0.j1.s(i3.class))).Ka().Ka(i8Var);
    }

    public final int s(String str, long j16, i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        ((j1) ((g0) n0.c(g0.class))).getClass();
        return ((u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j16, msgInfo, true);
    }
}
