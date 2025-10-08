package p24;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.RandomAccessFile;
import wq4.cb3;
import wq4.db3;
import wq4.nh5;

/* loaded from: classes4.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public u0 f323950d;

    /* renamed from: e */
    public final String f323951e;

    /* renamed from: h */
    public int f323954h = 0;

    /* renamed from: i */
    public int f323955i = 0;

    /* renamed from: f */
    public String f323952f = null;

    /* renamed from: g */
    public RandomAccessFile f323953g = null;

    public e(String str) {
        this.f323951e = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f323950d = u0Var;
        l lVar = new l();
        lVar.f66574a = new cb3();
        lVar.f66575b = new db3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getpsmimg";
        lVar.f66577d = 141;
        lVar.f66578e = 29;
        lVar.f66579f = 1000000029;
        o oVarA = lVar.a();
        cb3 cb3Var = (cb3) oVarA.f66620a.f66594a;
        cb3Var.f396292d = this.f323951e;
        cb3Var.f396293e = this.f323954h;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 141;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws IOException {
        if (i17 != 0 || i18 != 0) {
            m2.e("MicroMsg.NetSceneGetPSMImg", "onGYNetEnd  errType:" + i17 + " errCode:" + i18, null);
            this.f323950d.onSceneEnd(i17, i18, str, this);
            return;
        }
        db3 db3Var = (db3) ((o) v0Var).f66621b.f66604a;
        int i19 = this.f323954h;
        int i26 = db3Var.f397268e;
        nh5 nh5Var = db3Var.f397267d;
        int i27 = nh5Var.f405658d;
        if (i26 > 0) {
            this.f323955i = i26;
        }
        byte[] bArr2 = nh5Var.f405660f.f181696a;
        boolean z16 = true;
        if (i19 != 0) {
            try {
                this.f323953g.seek(i19);
                this.f323953g.write(bArr2, 0, bArr2.length);
            } catch (IOException e16) {
                m2.e("MicroMsg.NetSceneGetPSMImg", "writeFile write file error [" + this.f323952f + "]  e:" + e16.getMessage(), null);
            }
        } else {
            if (this.f323953g == null && this.f323952f == null) {
                String str2 = this.f323951e;
                String strB = vp4.b.b(str2);
                this.f323952f = strB;
                if (strB == null) {
                    m2.e("MicroMsg.NetSceneGetPSMImg", "writeFile getPath From url failed:[" + str2 + "]", null);
                } else {
                    try {
                        this.f323953g = w6.C(strB, true);
                        this.f323953g.seek(i19);
                        this.f323953g.write(bArr2, 0, bArr2.length);
                    } catch (Exception e17) {
                        m2.e("MicroMsg.NetSceneGetPSMImg", "writeFile open file error [" + this.f323952f + "] e:" + e17.getMessage(), null);
                    }
                }
            } else {
                m2.e("MicroMsg.NetSceneGetPSMImg", "writeFile param error", null);
            }
            z16 = false;
        }
        if (!z16) {
            this.f323950d.onSceneEnd(3, -1, str, this);
            return;
        }
        int i28 = this.f323954h + db3Var.f397267d.f405658d;
        this.f323954h = i28;
        if (this.f323955i <= i28) {
            this.f323950d.onSceneEnd(i17, i18, str, this);
        } else if (doScene(dispatcher(), this.f323950d) < 0) {
            this.f323950d.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 10;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        int i16;
        String str = ((cb3) ((o) v0Var).f66620a.f66594a).f396292d;
        boolean z16 = false;
        if (str != null && str.indexOf("weixin://") == 0) {
            z16 = true;
        }
        p1 p1Var = p1.EFailed;
        if (!z16) {
            m2.e("MicroMsg.NetSceneGetPSMImg", "security checked failed : url invalid:" + this.f323951e, null);
            return p1Var;
        }
        int i17 = this.f323954h;
        if (i17 < 0 || (i16 = this.f323955i) < 0) {
            m2.e("MicroMsg.NetSceneGetPSMImg", "security checked failed : offset:" + this.f323954h + " total:" + this.f323955i, null);
            return p1Var;
        }
        if (i17 == 0) {
            if (i16 != 0) {
                m2.e("MicroMsg.NetSceneGetPSMImg", "security checked failed : offset:" + this.f323954h + " total:" + this.f323955i, null);
                return p1Var;
            }
        } else if (i17 >= i16) {
            m2.e("MicroMsg.NetSceneGetPSMImg", "security checked failed : offset:" + this.f323954h + " total:" + this.f323955i, null);
            return p1Var;
        }
        return p1.EOk;
    }
}
