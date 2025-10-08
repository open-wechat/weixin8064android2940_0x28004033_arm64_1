package dv0;

import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import wq4.nh5;
import wq4.xb;

/* loaded from: classes11.dex */
public class d0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f216273d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.network.v0 f216274e;

    /* renamed from: f, reason: collision with root package name */
    public final int f216275f;

    /* renamed from: g, reason: collision with root package name */
    public int f216276g;

    /* renamed from: h, reason: collision with root package name */
    public final String f216277h;

    /* renamed from: i, reason: collision with root package name */
    public final int f216278i;

    /* renamed from: m, reason: collision with root package name */
    public final String f216279m;

    /* renamed from: n, reason: collision with root package name */
    public final int f216280n;

    /* renamed from: o, reason: collision with root package name */
    public final nh5 f216281o;

    /* renamed from: p, reason: collision with root package name */
    public final byte[] f216282p;

    /* renamed from: q, reason: collision with root package name */
    public final long f216283q;

    public d0(int i16, int i17, String str, int i18, nh5 nh5Var, byte[] bArr, int i19, long j16) {
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(i17);
        objArr[1] = str;
        objArr[2] = Integer.valueOf(i18);
        objArr[3] = Integer.valueOf(nh5Var == null ? -1 : nh5Var.f405658d);
        objArr[4] = Integer.valueOf(bArr != null ? bArr.length : -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetAxAuth", "summerauthax NetsceneAxAuth funcId[%d] uri[%s], bType[%d] ticket[%d] randomKey[%d]", objArr);
        this.f216275f = i16;
        this.f216278i = i17;
        this.f216279m = str;
        this.f216280n = i18;
        this.f216281o = nh5Var;
        this.f216282p = bArr;
        this.f216274e = new a0(i17, str, i18, nh5Var, bArr);
        this.f216276g = i19;
        this.f216277h = str;
        this.f216283q = j16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f216273d = u0Var;
        int i16 = this.f216276g + 1;
        this.f216276g = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetAxAuth", "summerauthax doScene callback[%s] retry count %d , uri %s ", u0Var, Integer.valueOf(i16), this.f216277h);
        int i17 = this.f216278i;
        com.tencent.mm.network.v0 v0Var = this.f216274e;
        if (i17 == 799) {
            v0Var.setNewDNSBusinessType(2);
        }
        ql3.f.INSTANCE.idkeyStat(148L, 129L, 1L, false);
        return dispatch(sVar, v0Var, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return ((a0) this.f216274e).f216237c;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetAxAuth", "summerauthax type [%d], onGYNetEnd [%d, %d, %s], retry count %d, uri %s ", Integer.valueOf(getType()), Integer.valueOf(i17), Integer.valueOf(i18), str, Integer.valueOf(this.f216276g), this.f216277h);
        if (i17 == 0 && i18 == 0) {
            xb xbVar = ((z) v0Var.getRespObj()).f216465a;
            try {
                u2.c().f67861n.V0(this.f216275f, xbVar.toByteArray(), bArr, this.f216283q);
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(this.f216275f);
                byte[] byteArray = xbVar.toByteArray();
                boolean z16 = x8.f182599a;
                objArr[1] = Integer.valueOf(byteArray == null ? -1 : byteArray.length);
                objArr[2] = Integer.valueOf(bArr == null ? -1 : bArr.length);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetAxAuth", "set axauth session btype[%d], session length [%d], cookie length[%d]", objArr);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetAxAuth", e16, "", new Object[0]);
            }
            u2.c().f67861n.K0(this.f216275f, false, this.f216283q);
        } else {
            int i19 = this.f216276g;
            if (i19 >= 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetAxAuth", "axauth retry reach max times %d, uri is %s ", Integer.valueOf(i19), this.f216277h);
                u2.c().f67861n.K0(this.f216275f, false, this.f216283q);
            } else if (v0Var == null || v0Var.getRespObj() == null || !(v0Var.getRespObj().getRetCode() == -1 || v0Var.getRespObj().getRetCode() == -446)) {
                u2.c().f67861n.K0(this.f216275f, false, this.f216283q);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetAxAuth", "summerauth retry NetsceneAxAuth:%d", Integer.valueOf(this.f216276g));
                ((rd5.t0) rd5.t0.f344539d).k(new Runnable() { // from class: dv0.d0$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        d0 d0Var = this.f216284d;
                        d0Var.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetAxAuth", "summerauth do NetsceneAxAuth", null);
                        if (new d0(d0Var.f216275f, d0Var.f216278i, d0Var.f216279m, d0Var.f216280n, d0Var.f216281o, d0Var.f216282p, d0Var.f216276g, d0Var.f216283q).doScene(u2.c(), new d0$$b()) < 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetAxAuth", "send axauth failed %s ", d0Var.f216277h);
                            d0Var.f216273d.onSceneEnd(3, -1, "", d0Var);
                            u2.c().f67861n.K0(d0Var.f216275f, false, d0Var.f216283q);
                        }
                    }
                }, 30000L, "axauth");
            }
        }
        this.f216273d.onSceneEnd(i17, i18, str, this);
        if (i18 == -446) {
            ql3.f.INSTANCE.idkeyStat(148L, 137L, 1L, false);
        } else if (i18 == -104) {
            ql3.f.INSTANCE.idkeyStat(148L, 136L, 1L, false);
        } else if (i18 == -13) {
            ql3.f.INSTANCE.idkeyStat(148L, 135L, 1L, false);
        } else if (i18 == -3) {
            ql3.f.INSTANCE.idkeyStat(148L, 134L, 1L, false);
        } else if (i18 == -2) {
            ql3.f.INSTANCE.idkeyStat(148L, 133L, 1L, false);
        } else if (i18 == -1) {
            ql3.f.INSTANCE.idkeyStat(148L, 132L, 1L, false);
        } else if (i18 != 0) {
            ql3.f.INSTANCE.idkeyStat(148L, 138L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(148L, 130L, 1L, false);
        }
        if (i17 != 0) {
            ql3.f.INSTANCE.idkeyStat(148L, 131L, 1L, false);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }
}
