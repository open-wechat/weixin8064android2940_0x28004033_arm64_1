package rl1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import nt0.u6;
import q90.b5;
import r90.t4;
import sn0.g0;
import un4.b;
import un4.c;
import un4.t;
import zu4.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a */
    public static final a f346846a = new a();

    /* renamed from: b */
    public static boolean f346847b = false;

    /* renamed from: c */
    public static int f346848c = 2;

    public final String a(long j16, String str, String str2) {
        return "msg_" + j16 + '|' + str + '|' + str2;
    }

    public final String b(String str, u6 u6Var) {
        i8 i8VarN;
        m2.j("MicroMsg.MsgTraceHelper", "tryInsertMessageTracebackInfo :" + u6Var, null);
        if (u6Var == null) {
            return str == null ? "" : str;
        }
        b bVar = new b();
        if (!(str == null || str.length() == 0)) {
            bVar.fromXml(str);
        }
        t tVarW = bVar.w();
        if (tVarW == null) {
            tVarW = new t();
            bVar.K(tVarW);
        }
        long j16 = u6Var.f314487b;
        if (j16 != 0) {
            try {
                i8VarN = g0.U0.n(u6Var.f314488c, j16);
            } catch (AssertionError unused) {
                i8VarN = null;
            }
            if (i8VarN != null && i8VarN.G != null) {
                tVarW.m(a(i8VarN.P0(), o.c(i8VarN), o.b(i8VarN)));
                b bVar2 = new b();
                String str2 = i8VarN.G;
                kotlin.jvm.internal.o.f(str2, "getMsgSource(...)");
                bVar2.fromXml(str2);
                bVar.G(bVar2.t());
            }
        } else if (!x8.K0(u6Var.f314489d)) {
            String strFa = ((b5) ((t4) n0.c(t4.class))).fa(u6Var.f314489d);
            kotlin.jvm.internal.o.f(strFa, "getSnsAuthor(...)");
            String strGa = ((b5) ((t4) n0.c(t4.class))).ga(u6Var.f314489d);
            kotlin.jvm.internal.o.f(strGa, "getSnsPublishId(...)");
            if (!x8.N0(strFa, strGa)) {
                tVarW.m(strGa + '|' + strFa);
            }
        }
        if (bVar.k() == null) {
            bVar.z(new c());
        }
        if (f346848c != 2) {
            c cVarK = bVar.k();
            kotlin.jvm.internal.o.d(cVarK);
            cVarK.k(f346848c);
        } else {
            c cVarK2 = bVar.k();
            kotlin.jvm.internal.o.d(cVarK2);
            cVarK2.k(2);
        }
        if (!f346847b) {
            bVar.K(new t());
        }
        String xml = bVar.toXml();
        m2.j("MicroMsg.MsgTraceHelper", xml, null);
        return xml;
    }
}
