package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import nt0.w1;
import wq4.nh5;
import wq4.oh5;
import wq4.pk6;
import wq4.qk6;

/* loaded from: classes11.dex */
public class m1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67230d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67231e;

    /* renamed from: f */
    public final long f67232f;

    public m1(int i16, String str, String str2, String str3, String str4, boolean z16) {
        this(i16, str, str2, str3, str4, z16, 0);
    }

    public String K() {
        try {
            return ((qk6) this.f67231e.f66621b.f66604a).f408370f;
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneVerifyPswd", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67230d = u0Var;
        return dispatch(sVar, this.f67231e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 384;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        com.tencent.mm.modelbase.o oVar = this.f67231e;
        pk6 pk6Var = (pk6) oVar.f66620a.f66594a;
        qk6 qk6Var = (qk6) oVar.f66621b.f66604a;
        nh5 nh5Var = qk6Var.f408375n;
        if (nh5Var != null && nh5Var.f405658d > 0) {
            m2.j("MicroMsg.NetSceneVerifyPswd", "summerauth parseRet[%b], len[%d]", Boolean.valueOf(rg0.j1.b().l().f(this.f67232f, yy0.j1.d(qk6Var.f408375n))), Integer.valueOf(qk6Var.f408375n.f405658d));
            if (rg0.j1.a()) {
                rg0.j1.u().d().x(y2.USERINFO_MANUAL_AUTH_AS_QQ_ACCOUNT_BOOLEAN_SYNC, Boolean.TRUE);
            }
        }
        if (i17 == 0 && i18 == 0) {
            rg0.j1.u().d().w(77830, qk6Var.f408370f);
            rg0.j1.u().d().w(32, pk6Var.f407426e);
            rg0.j1.u().d().w(33, pk6Var.f407427f);
            rg0.j1.u().d().w(46, x8.l(yy0.j1.d(qk6Var.f408372h)));
            String strL = x8.l(yy0.j1.d(pk6Var.f407431m));
            rg0.j1.u().d().w(47, strL);
            rg0.j1.u().f345454a.f(18, strL);
            rg0.j1.u().d().w(-1535680990, qk6Var.f408374m);
            nh5 nh5Var2 = qk6Var.f408372h;
            int i19 = nh5Var2 == null ? 0 : nh5Var2.f405658d;
            String str2 = qk6Var.f408374m;
            int length = str2 == null ? 0 : str2.length();
            String str3 = qk6Var.f408370f;
            m2.j("MicroMsg.NetSceneVerifyPswd", "A2Key.len %d, authKey.len: %d, ticketLen:%d", Integer.valueOf(i19), Integer.valueOf(length), Integer.valueOf(str3 != null ? str3.length() : 0));
        } else if (i17 == 4) {
            rg0.j1.u().d().w(32, "");
            rg0.j1.u().d().w(33, "");
        }
        this.f67230d.onSceneEnd(i17, i18, str, this);
    }

    public m1(int i16, String str, String str2, String str3, String str4, boolean z16, int i17) {
        this(i16, str, str2, str3, str4, z16, i17, true);
    }

    public m1(int i16, String str, String str2, String str3, String str4, boolean z16, int i17, boolean z17) {
        byte[] bArrD;
        this.f67232f = 0L;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pk6();
        lVar.f66575b = new qk6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/newverifypasswd";
        lVar.f66577d = 384;
        lVar.f66578e = 182;
        lVar.f66579f = 1000000182;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67231e = oVarA;
        pk6 pk6Var = (pk6) oVarA.f66620a.f66594a;
        pk6Var.f407425d = i16;
        pk6Var.f407432n = i17;
        pk6Var.f407426e = rj.k.g(str.getBytes());
        pk6Var.f407427f = x8.A(str);
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str2;
        oh5Var.f406578e = true;
        pk6Var.f407428g = oh5Var;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = str3;
        oh5Var2.f406578e = true;
        pk6Var.f407429h = oh5Var2;
        oh5 oh5Var3 = new oh5();
        oh5Var3.f406577d = str4;
        oh5Var3.f406578e = true;
        pk6Var.f407430i = oh5Var3;
        if (i16 == 5 || i16 == 2) {
            long jLongValue = new rj.v(w1.g()).longValue();
            this.f67232f = jLongValue;
            if (z16) {
                bArrD = rg0.j1.b().l().c(jLongValue, str3);
            } else {
                bArrD = rg0.j1.b().l().d(jLongValue, rj.k.g(str.getBytes()), z17);
            }
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrD);
            pk6Var.f407433o = nh5Var;
        }
        String str5 = (String) rg0.j1.u().d().l(47, null);
        str5 = str5 == null ? "" : str5;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(x8.h(str5));
        pk6Var.f407431m = nh5Var2;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(pk6Var.f407425d);
        objArr[1] = Boolean.valueOf(z16);
        objArr[2] = Boolean.valueOf(z17);
        nh5 nh5Var3 = pk6Var.f407433o;
        objArr[3] = Integer.valueOf(nh5Var3 == null ? -1 : nh5Var3.f405658d);
        nh5 nh5Var4 = pk6Var.f407433o;
        objArr[4] = nh5Var4 == null ? "null" : x8.G1(x8.j(nh5Var4.f405660f.f181696a));
        m2.j("MicroMsg.NetSceneVerifyPswd", "summerauth opCode[%d], hasSecCode[%b], isManualAuth[%b], len:%d, content:[%s]", objArr);
    }
}
