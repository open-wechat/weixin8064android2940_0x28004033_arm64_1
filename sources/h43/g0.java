package h43;

import android.content.ContentValues;
import aw0.u2;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.vfs.w6;
import dw0.v0;
import nt0.n8;
import p53.t0;
import wq4.a84;
import wq4.nh5;
import wq4.z74;

/* loaded from: classes7.dex */
public class g0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f259006d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f259007e;

    /* renamed from: f, reason: collision with root package name */
    public final y f259008f;

    /* renamed from: g, reason: collision with root package name */
    public final int f259009g;

    /* renamed from: h, reason: collision with root package name */
    public final eo.j f259010h;

    /* renamed from: i, reason: collision with root package name */
    public int f259011i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f259012m = false;

    public g0(y yVar, boolean z16, int i16) {
        this.f259008f = null;
        this.f259010h = null;
        this.f259011i = 0;
        this.f259008f = yVar;
        this.f259009g = i16;
        boolean z17 = x8.f182599a;
        yVar.f259049f = System.currentTimeMillis();
        int i17 = yVar.f259055o;
        if (i17 == 43) {
            yVar.f259048e = 104;
            yVar.f259060t = u2.q(((y40.b) ((t0) bv4.n0.c(t0.class))).lb(null, yVar.d(), false));
            yVar.f259058r = u2.q(((y40.b) ((t0) bv4.n0.c(t0.class))).cb(null, v55.w.f378991s, yVar.d(), false));
            this.f259011i = 2500;
            if (yVar.f259061u == 2) {
                this.f259011i = 2500;
            }
        } else if (i17 == 34) {
            this.f259011i = 40;
            yVar.f259048e = 104;
            yVar.f259058r = v0.c(null, yVar.d());
            yVar.f259060t = 0;
        } else {
            int i18 = 1;
            if (i17 == 3) {
                this.f259011i = 40;
                if (i16 == 1) {
                    this.f259011i = 1250;
                } else {
                    i18 = 0;
                }
                yVar.f259062v = i18;
                yVar.f259048e = 104;
                yVar.f259060t = 0;
                yVar.f259058r = (int) w6.l(f0.a() + yVar.d());
            } else if (i17 == 49) {
                this.f259011i = 1;
                yVar.f259048e = 104;
                yVar.f259058r = yVar.d().getBytes().length;
                yVar.f259060t = 0;
            } else if (i17 == 47) {
                this.f259011i = 1;
                yVar.f259048e = 104;
                byte[] bArr = yVar.f259065y;
                yVar.f259058r = (bArr == null ? new byte[0] : bArr).length;
                yVar.f259060t = 0;
            } else if (i17 == 1) {
                this.f259011i = 1;
                yVar.f259048e = 104;
                yVar.f259058r = yVar.d().getBytes().length;
                yVar.f259060t = 0;
            } else {
                nh5.a.g("error msgtype:" + yVar.f259055o, false);
            }
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new z74();
        lVar.f66575b = new a84();
        lVar.f66576c = "/cgi-bin/micromsg-bin/masssend";
        lVar.f66577d = 193;
        lVar.f66578e = 84;
        lVar.f66579f = 1000000084;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f259007e = oVarA;
        z74 z74Var = (z74) oVarA.f66620a.f66594a;
        z74Var.f415780e = rj.k.g(yVar.e().getBytes());
        z74Var.f415792t = yVar.f259054n;
        z74Var.f415779d = yVar.e();
        yVar.f259047d = "" + System.currentTimeMillis();
        z74Var.f415781f = yVar.c();
        z74Var.f415782g = yVar.f259055o;
        z74Var.f415783h = yVar.f259056p;
        z74Var.f415793u = z16 ? 1 : 0;
        z74Var.f415794v = i16;
        this.f259010h = new eo.j();
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        this.f259012m = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0381 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02e6 A[RETURN] */
    @Override // com.tencent.mm.modelbase.n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int doScene(com.tencent.mm.network.s r17, com.tencent.mm.modelbase.u0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1057
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h43.g0.doScene(com.tencent.mm.network.s, com.tencent.mm.modelbase.u0):int");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 193;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        nh5 nh5Var;
        com.tencent.mm.protobuf.g gVar;
        nh5 nh5Var2;
        com.tencent.mm.protobuf.g gVar2;
        updateDispatchId(i16);
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneMasSend", "ERR: onGYNetEnd FAILED errtype:" + i17 + " errCode:" + i18, null);
            eo.k.a();
            this.f259006d.onSceneEnd(i17, i18, str, this);
            return;
        }
        y yVar = this.f259008f;
        if (yVar == null) {
            m2.e("MicroMsg.NetSceneMasSend", "ERR: onGYNetEnd Get INFO FAILED :", null);
            eo.k.a();
            this.f259006d.onSceneEnd(i17, i18, str, this);
            return;
        }
        int i19 = yVar.f259048e;
        if (i19 != 104 && i19 != 103) {
            m2.e("MicroMsg.NetSceneMasSend", "ERR: onGYNetEnd STATUS ERR: status:" + yVar.f259048e, null);
            eo.k.a();
            this.f259006d.onSceneEnd(i17, i18, str, this);
            return;
        }
        com.tencent.mm.modelbase.o oVar = this.f259007e;
        a84 a84Var = (a84) oVar.f66621b.f66604a;
        z74 z74Var = (z74) oVar.f66620a.f66594a;
        if (z74Var.f415787o > 0 && (nh5Var2 = z74Var.f415789q) != null && (gVar2 = nh5Var2.f405660f) != null && !x8.M0(gVar2.g()) && z74Var.f415788p != a84Var.f394525e - z74Var.f415789q.f405658d) {
            m2.e("MicroMsg.NetSceneMasSend", "onGYNetEnd Err Thumb ", null);
            eo.k.a();
            this.f259006d.onSceneEnd(3, -1, "doScene failed", this);
            return;
        }
        if (z74Var.f415786n > 0 && (nh5Var = z74Var.f415784i) != null && (gVar = nh5Var.f405660f) != null && !x8.M0(gVar.g()) && z74Var.f415785m != a84Var.f394524d - z74Var.f415784i.f405658d) {
            m2.e("MicroMsg.NetSceneMasSend", "onGYNetEnd Err Data ", null);
            eo.k.a();
            this.f259006d.onSceneEnd(3, -1, "doScene failed", this);
            return;
        }
        yVar.f259050g = x8.i1();
        int i26 = yVar.f259048e;
        if (i26 == 103) {
            int i27 = z74Var.f415788p + z74Var.f415789q.f405658d;
            yVar.f259059s = i27;
            if (i27 >= yVar.f259060t) {
                yVar.f259048e = 199;
            }
        } else {
            if (i26 != 104) {
                m2.e("MicroMsg.NetSceneMasSend", "onGYNetEnd ERROR STATUS:" + i26, null);
                eo.k.a();
                this.f259006d.onSceneEnd(3, -1, "doScene failed", this);
                return;
            }
            int i28 = z74Var.f415785m + z74Var.f415784i.f405658d;
            yVar.f259057q = i28;
            if (i28 >= yVar.f259058r) {
                if (yVar.f259060t > 0) {
                    yVar.f259048e = 103;
                } else {
                    yVar.f259048e = 199;
                }
            }
        }
        if (yVar.f259048e != 199) {
            if (doScene(dispatcher(), this.f259006d) == -1) {
                eo.k.a();
                this.f259006d.onSceneEnd(3, -1, "doScene failed", this);
                return;
            }
            return;
        }
        yVar.f259063w = Long.toString(a84Var.f394527g);
        z zVarDa = k0.da();
        zVarDa.getClass();
        yVar.f259066z = -1;
        ContentValues contentValues = new ContentValues();
        if ((yVar.f259066z & 1) != 0) {
            contentValues.put("clientid", yVar.c());
        }
        if ((yVar.f259066z & 2) != 0) {
            contentValues.put("status", Integer.valueOf(yVar.f259048e));
        }
        if ((yVar.f259066z & 4) != 0) {
            contentValues.put("createtime", Long.valueOf(yVar.f259049f));
        }
        if ((yVar.f259066z & 8) != 0) {
            contentValues.put("lastmodifytime", Long.valueOf(yVar.f259050g));
        }
        if ((yVar.f259066z & 16) != 0) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_FILENAME, yVar.d());
        }
        if ((yVar.f259066z & 32) != 0) {
            String str2 = yVar.f259052i;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("thumbfilename", str2);
        }
        if ((yVar.f259066z & 64) != 0) {
            contentValues.put("tolist", yVar.e());
        }
        if ((yVar.f259066z & 128) != 0) {
            contentValues.put("tolistcount", Integer.valueOf(yVar.f259054n));
        }
        if ((yVar.f259066z & 256) != 0) {
            contentValues.put("msgtype", Integer.valueOf(yVar.f259055o));
        }
        if ((yVar.f259066z & 512) != 0) {
            contentValues.put("mediatime", Integer.valueOf(yVar.f259056p));
        }
        if ((yVar.f259066z & 1024) != 0) {
            contentValues.put("datanetoffset", Integer.valueOf(yVar.f259057q));
        }
        if ((yVar.f259066z & 2048) != 0) {
            contentValues.put("datalen", Integer.valueOf(yVar.f259058r));
        }
        if ((yVar.f259066z & 4096) != 0) {
            contentValues.put("thumbnetoffset", Integer.valueOf(yVar.f259059s));
        }
        if ((yVar.f259066z & 8192) != 0) {
            contentValues.put("thumbtotallen", Integer.valueOf(yVar.f259060t));
        }
        if ((yVar.f259066z & 16384) != 0) {
            contentValues.put("reserved1", Integer.valueOf(yVar.f259061u));
        }
        if ((yVar.f259066z & 32768) != 0) {
            contentValues.put("reserved2", Integer.valueOf(yVar.f259062v));
        }
        if ((yVar.f259066z & 65536) != 0) {
            String str3 = yVar.f259063w;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("reserved3", str3);
        }
        if ((yVar.f259066z & 131072) != 0) {
            String str4 = yVar.f259064x;
            contentValues.put("reserved4", str4 != null ? str4 : "");
        }
        if (((int) zVarDa.f259068d.y("massendinfo", "clientid", contentValues, false)) != -1) {
            boolean z16 = ((q3) n8.b().s()).p("masssendapp") == null;
            p3 p3Var = new p3();
            p3Var.e2("masssendapp");
            p3Var.t1(zVarDa.x0(yVar));
            p3Var.u1(yVar.f259049f);
            p3Var.P1(0);
            p3Var.b2(0);
            p3Var.W1(null);
            if (z16) {
                ((q3) n8.b().s()).I(p3Var);
            } else {
                ((q3) n8.b().s()).Y(p3Var, "masssendapp");
            }
            zVarDa.doNotify();
        }
        eo.j jVar = this.f259010h;
        if (jVar != null) {
            jVar.a();
        }
        this.f259006d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 2500;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
    }
}
