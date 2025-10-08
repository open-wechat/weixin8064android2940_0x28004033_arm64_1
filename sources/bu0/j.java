package bu0;

import android.net.Uri;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import nt0.g9;
import nt0.o9;

/* loaded from: classes7.dex */
public final class j {

    /* renamed from: a */
    public static final j f17871a = new j();

    /* renamed from: b */
    public static final rj.j f17872b = new rj.l(20);

    public static g e(j jVar, i8 i8Var, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        jVar.getClass();
        if (i8Var.w2()) {
            LinkedList linkedList = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j()).f347349i;
            if (!x8.L0(linkedList) && i16 < linkedList.size()) {
                rn0.q0 q0Var = (rn0.q0) linkedList.get(i16);
                if (!x8.K0(q0Var.f347509e)) {
                    try {
                        Uri uri = Uri.parse(q0Var.f347509e);
                        long jU = x8.U(uri.getQueryParameter("mid"), 0L);
                        int iO = x8.O(uri.getQueryParameter("idx"), 0);
                        byte[] bArrDecode = Base64.decode(uri.getQueryParameter("__biz"), 2);
                        kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
                        return new g(jU, iO, x8.U(new String(bArrDecode, wk5.c.f393260a), 0L));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return null;
    }

    public final void a(int i16, String str, i8 i8Var, f fVar, g gVar, long j16, int i17, Long l16, int i18, Integer num) {
        int i19;
        String strValueOf = String.valueOf(j16);
        if (i16 != 5 || i8Var == null) {
            i19 = -1;
        } else {
            int type = i8Var.getType();
            i19 = i8Var.getType() == 49 ? rn0.q.u(i8Var.j()).f347435i : -1;
            i = type;
        }
        long jCurrentTimeMillis = i16 == 4 ? System.currentTimeMillis() : -1L;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[20];
        objArr[0] = str;
        objArr[1] = fVar != null ? Integer.valueOf(fVar.f17818a) : null;
        objArr[2] = fVar != null ? fVar.f17820c : null;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = num;
        objArr[5] = i8Var != null ? Long.valueOf(i8Var.getCreateTime()) : null;
        objArr[6] = Long.valueOf(j16);
        objArr[7] = fVar != null ? Integer.valueOf(fVar.f17819b) : null;
        objArr[8] = i8Var != null ? Long.valueOf(i8Var.P0()) : null;
        objArr[9] = Integer.valueOf(i17);
        objArr[10] = strValueOf;
        objArr[11] = gVar != null ? Long.valueOf(gVar.f17826c) : null;
        objArr[12] = gVar != null ? Long.valueOf(gVar.f17824a) : null;
        objArr[13] = gVar != null ? Integer.valueOf(gVar.f17825b) : null;
        objArr[14] = Long.valueOf(jCurrentTimeMillis);
        objArr[15] = fVar != null ? Integer.valueOf(fVar.f17821d) : null;
        objArr[16] = Integer.valueOf(i);
        objArr[17] = Integer.valueOf(i19);
        objArr[18] = l16;
        objArr[19] = Integer.valueOf(i18);
        g0Var.c(19202, objArr);
    }

    public final void c(i8 i8Var, f fVar) {
        if (x8.K0(i8Var.G)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizChattingItemReportHelper", "fillReportMsgSendType msg source null", null);
            return;
        }
        if (i8Var.getType() == 318767153) {
            fVar.f17819b = 2;
        }
        o9 o9VarW = g9.w(i8Var.G);
        if (o9VarW == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizChattingItemReportHelper", "fillReportMsgSendType msg source value null", null);
            return;
        }
        int i16 = o9VarW.f314367d;
        fVar.f17821d = i16;
        if (o9VarW.f314365b == 3) {
            fVar.f17819b = 1;
        }
        if (i16 >= 4 && i16 <= 6) {
            fVar.f17819b = 5;
        }
        if (a0.y0(i8Var)) {
            fVar.f17819b = 4;
        }
        if (x8.K0(i8Var.U1())) {
            return;
        }
        fVar.f17819b = 3;
    }

    public final void d(i8 i8Var, f fVar) {
        rn0.q qVarU;
        i8Var.T1();
        fVar.getClass();
        i8Var.U1();
        if (i8Var.a3()) {
            fVar.f17818a = 1;
        } else if (i8Var.e3()) {
            fVar.f17818a = 9;
        } else if (i8Var.L2()) {
            fVar.f17818a = 2;
        } else if (i8Var.isVideo()) {
            fVar.f17818a = 5;
        } else if (i8Var.getType() == 452984881 || i8Var.getType() == 520093745) {
            fVar.f17818a = 6;
        } else {
            if (i8Var.w2()) {
                fVar.f17818a = 3;
                LinkedList linkedList = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j()).f347349i;
                if (!x8.L0(linkedList)) {
                    String str = ((rn0.q0) linkedList.get(0)).f347509e;
                    fVar.f17820c = str != null ? str : "";
                }
            } else if (i8Var.Z2()) {
                fVar.f17818a = 10;
            } else if (i8Var.n2() && i8Var.j() != null && (qVarU = rn0.q.u(i8Var.j())) != null) {
                int i16 = qVarU.f347435i;
                if (i16 == 33 || i16 == 36) {
                    fVar.f17818a = 4;
                    String str2 = qVarU.f347439j;
                    fVar.f17820c = str2 != null ? str2 : "";
                    String str3 = qVarU.f347434h2;
                    fVar.getClass();
                } else if (i16 == 5) {
                    fVar.f17818a = 7;
                } else if (i16 == 3) {
                    fVar.f17818a = 8;
                }
            }
        }
        if (fVar.f17820c.length() > 0) {
            String strA = ba.a(fVar.f17820c);
            kotlin.jvm.internal.o.f(strA, "doUrlEncode(...)");
            fVar.f17820c = strA;
        }
    }
}
