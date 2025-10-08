package mp4;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import java.util.Map;
import nt0.w1;
import rn0.q;
import wq4.cx;
import wq4.dx;

/* loaded from: classes7.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public u0 f306162d;

    /* renamed from: e */
    public final o f306163e;

    /* renamed from: f */
    public final d f306164f;

    public e(q qVar, String str, String str2, d dVar) {
        l lVar = new l();
        lVar.f66574a = new cx();
        lVar.f66575b = new dx();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkbigfileupload";
        lVar.f66577d = 727;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f306163e = oVarA;
        cx cxVar = (cx) oVarA.f66620a.f66594a;
        if (qVar == null || x8.K0(qVar.S) || x8.K0(qVar.f347475s)) {
            c3.Ka().getClass();
            cxVar.f396844g = CdnLogic.createAeskey();
            cxVar.f396845h = c3.Ka().d(str);
            cxVar.f396848n = w6.r(str);
            cxVar.f396847m = w6.o(str);
            cxVar.f396843f = w6.l(str);
        } else {
            cxVar.f396844g = qVar.S;
            cxVar.f396845h = qVar.f347475s;
            cxVar.f396848n = qVar.f347423f;
            cxVar.f396847m = qVar.f347455n;
            cxVar.f396843f = qVar.f347447l;
        }
        cxVar.f396846i = 7;
        cxVar.f396842e = str2;
        cxVar.f396841d = w1.s();
        this.f306164f = dVar;
        m2.j("MicroMsg.NetSceneCheckBigFileUpload", "summerbig NetSceneCheckBigFileUpload content[%s], aesKey[%s] md5[%s] FileName[%s] FileSize[%d] FileExt[%s] talker[%s], fromUserName[%s], stack[%s]", qVar, cxVar.f396844g, cxVar.f396845h, cxVar.f396848n, Long.valueOf(cxVar.f396843f), cxVar.f396847m, cxVar.f396842e, cxVar.f396841d, new c4());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f306162d = u0Var;
        return dispatch(sVar, this.f306163e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 727;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        String string;
        d dVar = this.f306164f;
        if (i17 == 0 && i18 == 0) {
            this.f306162d.onSceneEnd(i17, i18, str, this);
            o oVar = (o) v0Var;
            cx cxVar = (cx) oVar.f66620a.f66594a;
            dx dxVar = (dx) oVar.f66621b.f66604a;
            String str2 = dxVar.f397714d;
            if (dVar != null) {
                if (dxVar.getBaseResponse().f403044d != 0) {
                    Map mapC = da.c(dxVar.getBaseResponse().f403045e.f406577d, "e", null);
                    string = mapC == null ? a3.f181960a.getString(R.string.b6u) : (String) mapC.get(".e.Content");
                } else {
                    string = "";
                }
                this.f306164f.a(string, cxVar.f396845h, cxVar.f396844g, dxVar.f397714d, dxVar.f397716f, dxVar.f397717g, cxVar.f396843f);
                return;
            }
            return;
        }
        m2.e("MicroMsg.NetSceneCheckBigFileUpload", "summerbig onGYNetEnd errType = " + i17 + ", errCode = " + i18, null);
        this.f306162d.onSceneEnd(i17, i18, str, this);
        if (dVar != null) {
            String string2 = a3.f181960a.getString(R.string.b6v);
            if (!x8.K0(str)) {
                Map mapC2 = da.c(str, "e", null);
                string2 = mapC2 == null ? a3.f181960a.getString(R.string.b6u) : (String) mapC2.get(".e.Content");
            }
            this.f306164f.a(string2, "", "", "", "", "", 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e(java.lang.String r11, bn4.b r12, java.lang.String r13, mp4.d r14) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mp4.e.<init>(java.lang.String, bn4.b, java.lang.String, mp4.d):void");
    }
}
