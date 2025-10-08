package p53;

import com.tencent.mm.autogen.mmdata.rpt.MsgRefactorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.l8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.wcdb.support.CancellationSignal;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.kc;
import r53.i3;

/* loaded from: classes7.dex */
public final class n1 {
    public n1(kotlin.jvm.internal.i iVar) {
    }

    public static void a(n1 n1Var, CancellationSignal cancellationSignal, int i16, int i17, Object obj) throws NoSuchAlgorithmException {
        if ((i17 & 1) != 0) {
            cancellationSignal = null;
        }
        if ((i17 & 2) != 0) {
            i16 = 14;
        }
        n1Var.getClass();
        sn0.g0.U0.getClass();
        if (!((Boolean) ((oh5.n) sn0.f0.f357590c).getValue()).booleanValue()) {
            m2.j("MicroMsg.MsgProcessingManager", "autoCleanC2CEmptyDir is close", null);
        } else if (((Number) ((oh5.n) sn0.f0.f357594g).getValue()).intValue() == 0) {
            n1Var.c("msg_c2c_path_clean_for_auto_scan");
        } else {
            n1Var.b(cancellationSignal, i16, false);
        }
    }

    public static void g(n1 n1Var, CancellationSignal cancellationSignal, int i16, int i17, Object obj) throws NoSuchAlgorithmException {
        if ((i17 & 1) != 0) {
            cancellationSignal = null;
        }
        if ((i17 & 2) != 0) {
            i16 = 14;
        }
        n1Var.getClass();
        sn0.g0.U0.getClass();
        if (!((Boolean) ((oh5.n) sn0.f0.f357591d).getValue()).booleanValue()) {
            m2.j("MicroMsg.MsgProcessingManager", "manualCleanC2CEmptyDir is close", null);
        } else if (((Number) ((oh5.n) sn0.f0.f357594g).getValue()).intValue() == 0) {
            n1Var.c("msg_c2c_path_clean_for_manual_scan");
        } else {
            n1Var.b(cancellationSignal, i16, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x014f  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.wcdb.support.CancellationSignal r26, int r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p53.n1.b(com.tencent.wcdb.support.CancellationSignal, int, boolean):void");
    }

    public final void c(String str) throws NoSuchAlgorithmException {
        ph5.h hVar = (ph5.h) v55.m.f378945r;
        hVar.getClass();
        ph5.e eVar = new ph5.e(hVar);
        while (eVar.hasNext()) {
            v55.m mVar = (v55.m) eVar.next();
            if (mVar != v55.m.f378943p) {
                h(mVar, false, str);
                h(mVar, true, str);
            }
        }
        sn0.g0.U0.getClass();
        if (!((Boolean) ((oh5.n) sn0.f0.f357593f).getValue()).booleanValue()) {
            m2.j("MicroMsg.MsgProcessingManager", "cleanC2CDirtyDataForScanV2 close, return", null);
            return;
        }
        String str2 = rg0.j1.b().h() + "_cleanC2CDirtyDataForScan_" + str;
        if (r4.G().i(str2, false)) {
            m2.j("MicroMsg.MsgProcessingManager", "has hasCleanC2CDirtyDataForScanV2 done, return", null);
            return;
        }
        m2.j("MicroMsg.MsgProcessingManager", "privateCleanC2CDirtyDataForScanV2 start", null);
        long jC = kc.c();
        Iterator it = ((ArrayList) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().q(ph5.p0.f327427d)).iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            n1 n1Var = o1.f324448a;
            v55.m mVar2 = v55.m.f378937g;
            kotlin.jvm.internal.o.d(str3);
            n1Var.i(mVar2, true, str3);
            n1Var.i(mVar2, false, str3);
            v55.m mVar3 = v55.m.f378936f;
            n1Var.i(mVar3, true, str3);
            n1Var.i(mVar3, false, str3);
        }
        r4.G().C(str2, true);
        m2.j("MicroMsg.MsgProcessingManager", "cleanC2CDirtyDataForScanV2 done, time cost: " + (kc.c() - jC), null);
        MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
        msgRefactorReportStruct.p(str + "_v2");
        msgRefactorReportStruct.q(com.tencent.mm.sdk.platformtools.z.f182620e);
        msgRefactorReportStruct.k();
    }

    public final l8 d(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        l8 l8VarE = e(msgInfo.V0(), msgInfo.getMsgId());
        return l8VarE == null ? new l8() : l8VarE;
    }

    public final l8 e(String str, long j16) {
        if (!(str == null || str.length() == 0) && j16 > 0) {
            String strF = f(str, j16);
            com.tencent.mm.sdk.platformtools.c0 c0Var = o1.f324451d;
            l8 l8Var = (l8) c0Var.b(strF);
            if (l8Var != null) {
                return l8Var;
            }
            byte[] bArrJ = ((r4) ((oh5.n) o1.f324450c).getValue()).j(strF);
            if (bArrJ != null) {
                try {
                    com.tencent.mm.protobuf.f from = new l8().parseFrom(bArrJ);
                    kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.storage.MsgProcessingInfo");
                    l8 l8Var2 = (l8) from;
                    c0Var.d(strF, l8Var2);
                    return l8Var2;
                } catch (IOException unused) {
                    m2.e("MicroMsg.MsgProcessingManager", "chris: can not parse from mmkv data!", null);
                } catch (ClassCastException unused2) {
                    m2.e("MicroMsg.MsgProcessingManager", "chris: can not parse to msg processing info", null);
                    return null;
                }
            }
        }
        return null;
    }

    public final String f(String str, long j16) {
        return str + '_' + j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(v55.m r26, boolean r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p53.n1.h(v55.m, boolean, java.lang.String):void");
    }

    public final boolean i(v55.m mVar, boolean z16, String str) throws NoSuchAlgorithmException {
        Iterable<x1> iterableT;
        Long l16;
        String strE = v55.t.f378974a.e(mVar, str, z16, false, false);
        Iterable<x1> iterableT2 = w6.t(strE, false);
        if (iterableT2 != null) {
            for (x1 x1Var : iterableT2) {
                if (x1Var != null && x1Var.f199922f && (iterableT = w6.t(new r6(strE, x1Var.f199918b).o(), false)) != null) {
                    for (x1 x1Var2 : iterableT) {
                        boolean z17 = true;
                        if (z16) {
                            String name = x1Var2.f199918b;
                            kotlin.jvm.internal.o.f(name, "name");
                            Long lH = wk5.h0.h(wk5.n0.m0(name, "_", name));
                            if (lH != null) {
                                l16 = (lH.longValue() > 0L ? 1 : (lH.longValue() == 0L ? 0 : -1)) > 0 ? lH : null;
                                if (l16 != null) {
                                    i8 i8VarK = sn0.g0.U0.k(str, l16.longValue());
                                    if (i8VarK != null) {
                                        String strI0 = i8VarK.I0();
                                        if (strI0 != null && strI0.length() != 0) {
                                            z17 = false;
                                        }
                                        if (!z17) {
                                            if (mVar == v55.m.f378936f) {
                                                ((y40.b) ((t0) bv4.n0.c(t0.class))).fa(i8VarK);
                                            } else if (mVar == v55.m.f378937g) {
                                                ((y40.b) ((t0) bv4.n0.c(t0.class))).ga(i8VarK);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            String name2 = x1Var2.f199918b;
                            kotlin.jvm.internal.o.f(name2, "name");
                            Long lH2 = wk5.h0.h(wk5.n0.m0(name2, "_", name2));
                            if (lH2 != null) {
                                l16 = (lH2.longValue() > 0L ? 1 : (lH2.longValue() == 0L ? 0 : -1)) > 0 ? lH2 : null;
                                if (l16 != null) {
                                    i8 i8VarL = sn0.g0.U0.l(str, l16.longValue());
                                    if (i8VarL != null) {
                                        String strI02 = i8VarL.I0();
                                        if (strI02 != null && strI02.length() != 0) {
                                            z17 = false;
                                        }
                                        if (!z17) {
                                            if (mVar == v55.m.f378936f) {
                                                ((y40.b) ((t0) bv4.n0.c(t0.class))).fa(i8VarL);
                                            } else if (mVar == v55.m.f378937g) {
                                                ((y40.b) ((t0) bv4.n0.c(t0.class))).ga(i8VarL);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void j(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        String strV0 = msgInfo.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        k(strV0, msgInfo.getMsgId());
    }

    public final void k(String msgTalker, long j16) {
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        String strF = f(msgTalker, j16);
        o1.f324451d.e(strF);
        ((r4) ((oh5.n) o1.f324450c).getValue()).remove(strF);
    }
}
