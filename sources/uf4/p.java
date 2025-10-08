package uf4;

import android.database.Cursor;
import android.net.Uri;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.wallet_core.ui.r1;
import gl.rb;
import gl.sb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import lt4.d0;
import lt4.e0;
import lt4.g0;
import lt4.h0;
import nt0.w1;
import pb0.a3;
import ph5.c0;
import r53.i3;
import rd5.t0;
import rf4.k1;
import rg0.j1;
import wk5.i0;

/* loaded from: classes10.dex */
public final class p {

    /* renamed from: f */
    public static final h f372672f = new h(null);

    /* renamed from: g */
    public static final Map f372673g = new LinkedHashMap();

    /* renamed from: a */
    public final String f372674a;

    /* renamed from: b */
    public int f372675b = 1;

    /* renamed from: c */
    public final List f372676c = new ArrayList();

    /* renamed from: d */
    public final kotlinx.coroutines.sync.m f372677d;

    /* renamed from: e */
    public i f372678e;

    public p(String str, kotlin.jvm.internal.i iVar) {
        this.f372674a = str;
        int i16 = kotlinx.coroutines.sync.p.f293316a;
        this.f372677d = new kotlinx.coroutines.sync.o(3, 0);
    }

    public static final void a(p pVar, long j16, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        String str;
        Cursor cursorA;
        pVar.getClass();
        m2.j("MicroMsg.WalletLedgerDataCenter", "start build table fromTime:" + j16 + " isDesc:" + z16, null);
        if (j16 < 10000000000L) {
            j16 *= 1000;
        }
        long j17 = 1000;
        long j18 = z16 ? j16 + j17 : j16 - j17;
        int count = 0;
        do {
            if (j18 <= 10000) {
                str = " ";
            } else if (z16) {
                str = " createTime < " + j18 + " AND ";
            } else {
                str = " createTime > " + j18 + " AND ";
            }
            String str2 = z16 ? " DESC " : " ASC ";
            k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
            String str3 = pVar.f372674a;
            String strYa = k8VarKa.ya(str3);
            kotlin.jvm.internal.o.f(strYa, "getTableNameByTalker(...)");
            cursorA = k8VarKa.f183579r.a("select * from " + strYa + " where" + str + k8VarKa.Ba(str3) + " AND type IN (436207665,419430449) order by createTime" + str2 + " limit 100 OFFSET " + count, null, 0);
            kotlin.jvm.internal.o.f(cursorA, "rawQuery(...)");
            StringBuilder sb6 = new StringBuilder("getC2CMsg offset:");
            sb6.append(count);
            sb6.append(", result count:");
            sb6.append(cursorA.getCount());
            m2.j("MicroMsg.WalletLedgerDataCenter", sb6.toString(), null);
            count += cursorA.getCount();
            if (cursorA.getCount() > 10) {
                pVar.s(4);
            }
            while (cursorA.moveToNext()) {
                try {
                    i8 i8Var = new i8();
                    i8Var.convertFrom(cursorA);
                    String strJ = i8Var.j();
                    rn0.q qVarU = rn0.q.u(strJ);
                    if (strJ == null || qVarU == null) {
                        m2.e("MicroMsg.WalletLedgerDataCenter", "msgid:" + i8Var.getMsgId() + " xml or content is null!", null);
                    } else {
                        boolean z17 = true;
                        if (419430449 == i8Var.getType() && qVarU.f347435i != 2011) {
                            pVar.g(i8Var, qVarU);
                        } else if (kotlin.jvm.internal.o.b("1001", qVarU.f347461o1)) {
                            pVar.e(i8Var, qVarU);
                        } else {
                            String str4 = qVarU.f347461o1;
                            if (!kotlin.jvm.internal.o.b("1002", str4) && !kotlin.jvm.internal.o.b("1005", str4)) {
                                z17 = false;
                            }
                            if (z17) {
                                pVar.f(i8Var, qVarU);
                            } else {
                                m2.e("MicroMsg.WalletLedgerDataCenter", "msgid:" + i8Var.getMsgId() + " undefine type:" + i8Var + ".type scene:" + qVarU + ".c2cSceneId", null);
                            }
                        }
                    }
                } finally {
                }
            }
            ai5.b.a(cursorA, null);
        } while (cursorA.getCount() >= 100);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x029c -> B:131:0x02a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x02f1 -> B:138:0x02f5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(uf4.p r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uf4.p.b(uf4.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x00ee -> B:109:0x0136). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:151:0x0389 -> B:152:0x038b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(uf4.p r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uf4.p.c(uf4.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void d(p pVar) {
        m2.j("MicroMsg.WalletLedgerDataCenter", "try initComplete cgi:" + ((ArrayList) pVar.f372676c).size(), null);
        if (((ArrayList) pVar.f372676c).isEmpty()) {
            h hVar = f372672f;
            String talker = pVar.f372674a;
            synchronized (hVar) {
                kotlin.jvm.internal.o.g(talker, "talker");
                Map map = f372673g;
                if (map.containsKey(talker)) {
                    map.remove(talker);
                }
            }
            pVar.s(3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e(com.tencent.mm.storage.i8 r10, rn0.q r11) {
        /*
            r9 = this;
            java.lang.String r0 = r11.f347497x1
            boolean r0 = r9.o(r0)
            r1 = 0
            java.lang.String r2 = "MicroMsg.WalletLedgerDataCenter"
            r3 = 0
            if (r0 == 0) goto L31
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "aa hasRecord msgid:"
            r0.<init>(r4)
            long r4 = r10.getMsgId()
            r0.append(r4)
            java.lang.String r10 = " transferId:"
            r0.append(r10)
            java.lang.String r10 = r11.f347497x1
            r0.append(r10)
            r10 = 33
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r10, r3)
            return r1
        L31:
            gl.sb r0 = new gl.sb
            r0.<init>()
            java.lang.String r4 = r11.f347497x1
            r0.c1(r4)
            java.lang.String r4 = r9.f372674a
            r0.S0(r4)
            long r4 = r10.getCreateTime()
            r0.R0(r4)
            long r4 = r10.getCreateTime()
            int r4 = com.tencent.mm.wallet_core.ui.r1.t(r4)
            r0.P0(r4)
            long r4 = r10.getMsgId()
            r0.Q0(r4)
            r10 = 101(0x65, float:1.42E-43)
            r0.Y0(r10)
            com.tencent.mm.wallet_core.ui.m1 r10 = com.tencent.mm.wallet_core.ui.r1.B(r11)
            int r4 = r10.f200848a
            r5 = 1
            if (r4 != r5) goto L6b
            r0.W0(r5)
            goto Lc9
        L6b:
            r4 = 3
            int r10 = r10.f200849b
            if (r10 == r4) goto Lcd
            r6 = 4
            if (r10 != r6) goto L74
            goto Lcd
        L74:
            java.util.List r10 = r11.B1
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.L0(r10)
            r7 = 2
            if (r10 != 0) goto Lb7
            java.util.List r10 = r11.B1
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            java.util.Iterator r10 = r10.iterator()
        L85:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto Lb7
            java.lang.Object r11 = r10.next()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r8 = ","
            java.lang.String[] r11 = r11.split(r8)
            int r8 = r11.length
            if (r8 != r6) goto L85
            r10 = r11[r5]
            r6 = -1
            int r10 = com.tencent.mm.sdk.platformtools.x8.O(r10, r6)
            r8 = r11[r7]
            int r8 = com.tencent.mm.sdk.platformtools.x8.O(r8, r6)
            r4 = r11[r4]
            int r4 = com.tencent.mm.sdk.platformtools.x8.O(r4, r6)
            com.tencent.mm.wallet_core.ui.m1 r6 = new com.tencent.mm.wallet_core.ui.m1
            r6.<init>(r5, r10, r8, r4)
            r10 = r11[r1]
            r6.f200850c = r10
            goto Lb8
        Lb7:
            r6 = r3
        Lb8:
            if (r6 != 0) goto Lbf
            java.lang.String r10 = "[convertGroupAARecord] AARole is null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r10, r3)
        Lbf:
            if (r6 == 0) goto Lc3
            java.lang.String r3 = r6.f200850c
        Lc3:
            r0.Z0(r3)
            r0.W0(r7)
        Lc9:
            r9.q(r0, r5)
            return r5
        Lcd:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "transferId:"
            r0.<init>(r4)
            java.lang.String r11 = r11.f347497x1
            r0.append(r11)
            java.lang.String r11 = ", payer state is "
            r0.append(r11)
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r2, r10, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: uf4.p.e(com.tencent.mm.storage.i8, rn0.q):boolean");
    }

    public final boolean f(i8 i8Var, rn0.q qVar) {
        int i16;
        String queryParameter;
        String str = null;
        if (x8.K0(qVar.f347465p1)) {
            m2.e("MicroMsg.WalletLedgerDataCenter", "msgid:" + i8Var.getMsgId() + " content.c2cNativeUrl is null!", null);
            return false;
        }
        String str2 = qVar.f347465p1;
        if (str2 == null) {
            str2 = "";
        }
        Uri uri = Uri.parse(str2);
        try {
            queryParameter = uri.getQueryParameter("sendid");
            try {
            } catch (Exception e16) {
                e = e16;
                i16 = 0;
                str = "";
                m2.n("MicroMsg.WalletLedgerDataCenter", e, str, new Object[i16]);
                return true;
            }
        } catch (Exception e17) {
            e = e17;
            str = "";
        }
        if (o(queryParameter)) {
            m2.j("MicroMsg.WalletLedgerDataCenter", "hongbao hasRecord msgid:" + i8Var.getMsgId() + " transferId:" + queryParameter + '!', null);
            return false;
        }
        String queryParameter2 = uri.getQueryParameter("sendusername");
        if (x8.K0(queryParameter2)) {
            m2.j("MicroMsg.WalletLedgerDataCenter", "msgid:" + i8Var.getMsgId() + " transferId:" + queryParameter + " sendUserName is null!", null);
            return false;
        }
        sb sbVar = new sb();
        sbVar.c1(queryParameter);
        sbVar.S0(this.f372674a);
        sbVar.R0(i8Var.getCreateTime());
        sbVar.P0(r1.t(i8Var.getCreateTime()));
        sbVar.Q0(i8Var.getMsgId());
        sbVar.Y0(201);
        rn0.c cVar = (rn0.c) qVar.x(rn0.c.class);
        if (i0.o(queryParameter2, w1.s(), false, 2, null)) {
            if (!x8.K0(cVar.f347228n)) {
                sbVar.Z0(cVar.f347228n);
            }
            sbVar.W0(2);
            q(sbVar, true);
        } else {
            sbVar.Z0(queryParameter2);
            sbVar.W0(1);
            k1 k1VarO0 = ((a3) n0.c(a3.class)).Ba().O0(qVar.f347465p1);
            try {
                if (k1VarO0 == null) {
                    str = "";
                    sbVar.V0(0L);
                } else {
                    if (k1VarO0.field_hbStatus == 5) {
                        m2.j("MicroMsg.WalletLedgerDataCenter", "msgid:" + i8Var.getMsgId() + " transferId:" + queryParameter + " hongbao expired", null);
                        return false;
                    }
                    if (k1VarO0.field_receiveTime > 0) {
                        str = "";
                        long j16 = k1VarO0.field_receiveAmount;
                        if (j16 > 0) {
                            sbVar.V0(j16);
                            sbVar.R0(k1VarO0.field_receiveTime);
                            sbVar.P0(r1.t(k1VarO0.field_receiveTime));
                            m2.j("MicroMsg.WalletLedgerDataCenter", "receive hongbao msgid:" + i8Var.getMsgId() + " transferId:" + queryParameter + " amount:" + sbVar.G0() + " time:" + k1VarO0.field_receiveTime, null);
                        }
                    } else {
                        str = "";
                    }
                    sbVar.V0(0L);
                    m2.j("MicroMsg.WalletLedgerDataCenter", "receive hongbao msgid:" + i8Var.getMsgId() + " transferId:" + queryParameter + " invalid time:" + k1VarO0.field_receiveTime, null);
                }
                q(sbVar, true);
            } catch (Exception e18) {
                e = e18;
                i16 = 0;
                m2.n("MicroMsg.WalletLedgerDataCenter", e, str, new Object[i16]);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g(com.tencent.mm.storage.i8 r13, rn0.q r14) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uf4.p.g(com.tencent.mm.storage.i8, rn0.q):boolean");
    }

    public final long h(String str) {
        if (x8.K0(str)) {
            return -1L;
        }
        String strSubstring = str.substring(1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return r1.G0(Double.parseDouble(strSubstring));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v16, types: [lt4.i] */
    public final int i(String username, int i16) {
        lt4.u uVarD;
        c1 c1VarA;
        kotlin.jvm.internal.o.g(username, "username");
        if (x8.K0(username)) {
            uVarD = sb.f252517r.j(this.f372674a).d(sb.f252523x.o(0));
        } else {
            lt4.u uVar = (lt4.u) sb.f252517r.j(this.f372674a).d(sb.f252521v.j(username));
            uVar.f(sb.f252523x.o(0));
            uVarD = uVar;
        }
        if (i16 > 0) {
            uVarD = uVarD;
            uVarD.f(sb.f252522w.i(Integer.valueOf(i16)));
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(sb.f252519t);
        linkedList.add(sb.f252523x);
        linkedList.add(sb.f252523x);
        linkedList2.add(sb.f252518s.v());
        e0 e0Var = new e0(2, 0);
        d0 d0VarG = sb.f252515p.g(linkedList);
        d0VarG.f300465d = uVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        d0VarG.c(e0Var.f300477a, e0Var.f300478b);
        g0 g0VarA = d0VarG.a();
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        for (sb sbVar : g0VarA.k(((of4.b) c1VarA).L2(), sb.class)) {
            if (sbVar.y0() > 0) {
                return sbVar.y0();
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v14, types: [lt4.i] */
    public final int j(String username) {
        lt4.u uVarD;
        c1 c1VarA;
        kotlin.jvm.internal.o.g(username, "username");
        if (x8.K0(username)) {
            uVarD = sb.f252517r.j(this.f372674a).d(sb.f252523x.o(0));
        } else {
            lt4.u uVar = (lt4.u) sb.f252517r.j(this.f372674a).d(sb.f252521v.j(username));
            uVar.f(sb.f252523x.o(0));
            uVarD = uVar;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(sb.f252519t);
        linkedList2.add(sb.f252518s.u());
        e0 e0Var = new e0(2, 0);
        d0 d0VarG = sb.f252515p.g(linkedList);
        d0VarG.f300465d = uVarD;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        d0VarG.c(e0Var.f300477a, e0Var.f300478b);
        g0 g0VarA = d0VarG.a();
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        for (sb sbVar : g0VarA.k(((of4.b) c1VarA).L2(), sb.class)) {
            if (sbVar.y0() > 0) {
                return sbVar.y0();
            }
        }
        return 0;
    }

    public final s k(int i16, String username, int i17, int i18) {
        c1 c1VarA;
        kotlin.jvm.internal.o.g(username, "username");
        s sVar = new s();
        sVar.f372688a = i17;
        sVar.f372689b = i18;
        h0 h0VarJ = sb.f252517r.j(this.f372674a);
        lt4.a aVar = sb.f252519t;
        lt4.i iVarD = h0VarJ.d(aVar.w(Integer.valueOf(sVar.f372689b)).d(aVar.n(Integer.valueOf(sVar.f372688a))));
        lt4.a aVar2 = sb.f252523x;
        lt4.u uVar = (lt4.u) iVarD;
        uVar.f(aVar2.o(0));
        if (i16 > 0) {
            uVar.f(sb.f252522w.i(Integer.valueOf(i16)));
        }
        if (!x8.K0(username)) {
            uVar.f(sb.f252521v.j(username));
        }
        rb rbVar = new rb();
        rbVar.d();
        ((LinkedList) rbVar.f252301a).add(aVar);
        rbVar.f();
        ((LinkedList) rbVar.f252301a).add(sb.f252522w);
        ((LinkedList) rbVar.f252301a).add(aVar2);
        rbVar.c();
        rbVar.e();
        rbVar.f252302b = uVar;
        rbVar.b();
        g0 g0VarA = rbVar.a();
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        Iterator it = ((ArrayList) g0VarA.k(((of4.b) c1VarA).L2(), sb.class)).iterator();
        while (it.hasNext()) {
            sb sbVar = (sb) it.next();
            u uVar2 = new u();
            uVar2.f372698a = sbVar.y0();
            String strK0 = sbVar.K0();
            kotlin.jvm.internal.o.f(strK0, "getTradeUser(...)");
            uVar2.f372699b = strK0;
            uVar2.f372701d = sbVar.E0();
            uVar2.f372702e = sbVar.J0();
            uVar2.f372703f = sbVar.D0();
            if (sbVar.I0() == 1) {
                sVar.f372691d += sbVar.G0();
                uVar2.f372700c += sbVar.G0();
            } else {
                sVar.f372690c -= sbVar.G0();
                uVar2.f372700c -= sbVar.G0();
            }
            ((ArrayList) sVar.f372692e).add(uVar2);
        }
        return sVar;
    }

    public final List l(int i16, List sections) {
        c1 c1VarA;
        kotlin.jvm.internal.o.g(sections, "sections");
        ArrayList arrayList = new ArrayList();
        Iterator it = sections.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            h0 h0VarJ = sb.f252517r.j(this.f372674a);
            lt4.a aVar = sb.f252519t;
            lt4.i iVarD = h0VarJ.d(aVar.w(Integer.valueOf(tVar.f372694b)).d(aVar.n(Integer.valueOf(tVar.f372693a))));
            lt4.a aVar2 = sb.f252523x;
            lt4.u uVar = (lt4.u) iVarD;
            uVar.f(aVar2.o(0));
            if (i16 > 0) {
                uVar.f(sb.f252522w.i(Integer.valueOf(i16)));
            }
            rb rbVar = new rb();
            rbVar.c();
            rbVar.d();
            ((LinkedList) rbVar.f252301a).add(aVar);
            rbVar.f();
            ((LinkedList) rbVar.f252301a).add(sb.f252522w);
            ((LinkedList) rbVar.f252301a).add(aVar2);
            rbVar.e();
            rbVar.f252302b = uVar;
            rbVar.b();
            g0 g0VarA = rbVar.a();
            synchronized (ug0.k.f372755i) {
                j1.b().c();
                if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
            }
            Iterator it5 = ((ArrayList) g0VarA.k(((of4.b) c1VarA).L2(), sb.class)).iterator();
            while (it5.hasNext()) {
                sb sbVar = (sb) it5.next();
                q qVar = new q();
                if (tVar.f372697e.containsKey(Integer.valueOf(sbVar.y0()))) {
                    Object obj = tVar.f372697e.get(Integer.valueOf(sbVar.y0()));
                    kotlin.jvm.internal.o.d(obj);
                    qVar = (q) obj;
                }
                qVar.f372679a = sbVar.y0();
                if (sbVar.I0() == 1) {
                    tVar.f372696d += sbVar.G0();
                    qVar.f372681c += sbVar.G0();
                    u uVar2 = new u();
                    if (qVar.f372683e.containsKey(sbVar.K0())) {
                        Object obj2 = qVar.f372683e.get(sbVar.K0());
                        kotlin.jvm.internal.o.d(obj2);
                        uVar2 = (u) obj2;
                    }
                    uVar2.f372703f = sbVar.D0();
                    uVar2.f372698a = sbVar.y0();
                    String strK0 = sbVar.K0();
                    kotlin.jvm.internal.o.f(strK0, "getTradeUser(...)");
                    uVar2.f372699b = strK0;
                    uVar2.f372700c += sbVar.G0();
                    LinkedHashMap linkedHashMap = qVar.f372683e;
                    String strK02 = sbVar.K0();
                    kotlin.jvm.internal.o.f(strK02, "getTradeUser(...)");
                    linkedHashMap.put(strK02, uVar2);
                } else {
                    tVar.f372695c -= sbVar.G0();
                    qVar.f372680b -= sbVar.G0();
                    u uVar3 = new u();
                    if (qVar.f372682d.containsKey(sbVar.K0())) {
                        Object obj3 = qVar.f372682d.get(sbVar.K0());
                        kotlin.jvm.internal.o.d(obj3);
                        uVar3 = (u) obj3;
                    }
                    uVar3.f372703f = sbVar.D0();
                    uVar3.f372698a = sbVar.y0();
                    String strK03 = sbVar.K0();
                    kotlin.jvm.internal.o.f(strK03, "getTradeUser(...)");
                    uVar3.f372699b = strK03;
                    uVar3.f372700c -= sbVar.G0();
                    LinkedHashMap linkedHashMap2 = qVar.f372682d;
                    String strK04 = sbVar.K0();
                    kotlin.jvm.internal.o.f(strK04, "getTradeUser(...)");
                    linkedHashMap2.put(strK04, uVar3);
                }
                tVar.f372697e.put(Integer.valueOf(sbVar.y0()), qVar);
            }
            if (tVar.f372697e.size() > 0) {
                arrayList.add(tVar);
            }
        }
        return arrayList;
    }

    public final List m(int i16, List sections) {
        c1 c1VarA;
        kotlin.jvm.internal.o.g(sections, "sections");
        ArrayList arrayList = new ArrayList();
        Iterator it = sections.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            h0 h0VarJ = sb.f252517r.j(this.f372674a);
            lt4.a aVar = sb.f252519t;
            lt4.i iVarD = h0VarJ.d(aVar.w(Integer.valueOf(tVar.f372694b)).d(aVar.n(Integer.valueOf(tVar.f372693a))));
            lt4.a aVar2 = sb.f252523x;
            lt4.u uVar = (lt4.u) iVarD;
            uVar.f(aVar2.o(0));
            if (i16 > 0) {
                uVar.f(sb.f252522w.i(Integer.valueOf(i16)));
            }
            rb rbVar = new rb();
            rbVar.c();
            rbVar.d();
            ((LinkedList) rbVar.f252301a).add(aVar);
            rbVar.f();
            ((LinkedList) rbVar.f252301a).add(sb.f252522w);
            ((LinkedList) rbVar.f252301a).add(aVar2);
            rbVar.e();
            rbVar.f252302b = uVar;
            rbVar.b();
            g0 g0VarA = rbVar.a();
            synchronized (ug0.k.f372755i) {
                j1.b().c();
                if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
            }
            ArrayList arrayList2 = (ArrayList) g0VarA.k(((of4.b) c1VarA).L2(), sb.class);
            if (arrayList2.size() > 0) {
                q qVar = new q();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    sb sbVar = (sb) it5.next();
                    if (sbVar.I0() == 1) {
                        tVar.f372696d += sbVar.G0();
                        qVar.f372681c += sbVar.G0();
                        u uVar2 = new u();
                        if (qVar.f372683e.containsKey(sbVar.K0())) {
                            Object obj = qVar.f372683e.get(sbVar.K0());
                            kotlin.jvm.internal.o.d(obj);
                            uVar2 = (u) obj;
                        }
                        uVar2.f372703f = sbVar.D0();
                        uVar2.f372698a = sbVar.y0();
                        String strK0 = sbVar.K0();
                        kotlin.jvm.internal.o.f(strK0, "getTradeUser(...)");
                        uVar2.f372699b = strK0;
                        uVar2.f372700c += sbVar.G0();
                        LinkedHashMap linkedHashMap = qVar.f372683e;
                        String strK02 = sbVar.K0();
                        kotlin.jvm.internal.o.f(strK02, "getTradeUser(...)");
                        linkedHashMap.put(strK02, uVar2);
                    } else {
                        tVar.f372695c -= sbVar.G0();
                        qVar.f372680b -= sbVar.G0();
                        u uVar3 = new u();
                        if (qVar.f372682d.containsKey(sbVar.K0())) {
                            Object obj2 = qVar.f372682d.get(sbVar.K0());
                            kotlin.jvm.internal.o.d(obj2);
                            uVar3 = (u) obj2;
                        }
                        uVar3.f372703f = sbVar.D0();
                        uVar3.f372698a = sbVar.y0();
                        String strK03 = sbVar.K0();
                        kotlin.jvm.internal.o.f(strK03, "getTradeUser(...)");
                        uVar3.f372699b = strK03;
                        uVar3.f372700c -= sbVar.G0();
                        LinkedHashMap linkedHashMap2 = qVar.f372682d;
                        String strK04 = sbVar.K0();
                        kotlin.jvm.internal.o.f(strK04, "getTradeUser(...)");
                        linkedHashMap2.put(strK04, uVar3);
                    }
                }
                tVar.f372697e.put(0, qVar);
                arrayList.add(tVar);
            }
        }
        return arrayList;
    }

    public final List n(String username, int i16, int i17, int i18, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        c1 c1VarA;
        kotlin.jvm.internal.o.g(username, "username");
        ArrayList arrayList = new ArrayList();
        String str = z16 ? "<=" : "<";
        List listK = c0.k(this.f372674a, String.valueOf(i17));
        String str2 = "";
        if (i16 > 0) {
            str2 = "AND tradeType = ?";
            listK.add(String.valueOf(i16));
        }
        String str3 = "";
        if (!x8.K0(username)) {
            str3 = "AND tradeUser = ?";
            listK.add(username);
        }
        listK.add(String.valueOf(i18));
        String str4 = String.format("SELECT DISTINCT msgDate FROM WalletLedgerRecord WHERE ((talker = ?) AND msgDate %s ?) AND tradeAmount > 0 %s %s ORDER BY msgTime DESC LIMIT ? OFFSET 0", Arrays.copyOf(new Object[]{str, str2, str3}, 3));
        kotlin.jvm.internal.o.f(str4, "format(...)");
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        ht4.i0 i0VarL2 = ((of4.b) c1VarA).L2();
        Cursor cursorJ = i0VarL2 != null ? i0VarL2.j(str4, (String[]) listK.toArray(new String[0])) : null;
        if (cursorJ != null) {
            while (cursorJ.moveToNext()) {
                try {
                    sb sbVar = new sb();
                    sbVar.convertFrom(cursorJ);
                    u uVar = new u();
                    uVar.f372698a = sbVar.y0();
                    arrayList.add(uVar);
                } finally {
                }
            }
            ai5.b.a(cursorJ, null);
        }
        return arrayList;
    }

    public final boolean o(String str) {
        c1 c1VarA;
        sb sbVar = null;
        if (x8.K0(str)) {
            m2.e("MicroMsg.WalletLedgerDataCenter", "hasRecord transferId is null!", null);
            return true;
        }
        if (str != null) {
            g0 g0VarO0 = sb.O0(str);
            synchronized (ug0.k.f372755i) {
                j1.b().c();
                if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
            }
            sbVar = (sb) g0VarO0.o(((of4.b) c1VarA).L2(), sb.class);
        }
        return sbVar != null;
    }

    public final void p(i listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f372678e = listener;
        int i16 = this.f372675b;
        if (i16 == 2 || i16 == 4) {
            return;
        }
        if (i16 == 3) {
            s(3);
        } else {
            this.f372675b = 2;
            kotlinx.coroutines.l.d(y0.a(p1.f293216c), null, null, new j(this, null), 3, null);
        }
    }

    public final void q(sb sbVar, boolean z16) {
        c1 c1VarA;
        c1 c1VarA2;
        m2.j("MicroMsg.WalletLedgerDataCenter", "isInsert:" + z16 + " type:" + sbVar.J0() + " transferId:" + sbVar.L0() + " amount:" + sbVar.G0() + " msgid:" + sbVar.D0(), null);
        if (z16) {
            synchronized (ug0.k.f372755i) {
                j1.b().c();
                if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA2 = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
            }
            sbVar.insertToDB(((of4.b) c1VarA2).L2(), true);
            return;
        }
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        sbVar.updateToDB(((of4.b) c1VarA).L2(), true);
    }

    public final void r(sb sbVar) {
        c1 c1VarA;
        m2.j("MicroMsg.WalletLedgerDataCenter", "invalidRecord type:" + sbVar.J0() + " transferId:" + sbVar.L0() + " amount:" + sbVar.G0(), null);
        sbVar.S0("");
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        sbVar.updateToDB(((of4.b) c1VarA).L2(), true);
    }

    public final void s(int i16) {
        ((t0) t0.f344539d).B(new k(this, i16));
    }
}
