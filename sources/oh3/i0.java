package oh3;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;
import wq4.ax;
import wq4.bx;

/* loaded from: classes7.dex */
public class i0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f319707d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f319708e;

    /* renamed from: f */
    public final com.tencent.mm.pluginsdk.model.app.d f319709f;

    /* renamed from: g */
    public final boolean f319710g;

    /* renamed from: h */
    public h0 f319711h;

    public i0(com.tencent.mm.pluginsdk.model.app.d dVar, String str, String str2, String str3, String str4, String str5) {
        this(dVar, str, str2, str3, str4, str5, false, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f319707d = u0Var;
        return dispatch(sVar, this.f319708e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 728;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneCheckBigFileDownload", "summerbig onGYNetEnd [%d, %d, %s]", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
            bx bxVar = (bx) oVar.f66621b.f66604a;
            String str2 = bxVar.f395967d;
            com.tencent.mm.pluginsdk.model.app.d dVar = this.f319709f;
            dVar.field_signature = str2;
            dVar.field_fakeAeskey = bxVar.f395969f;
            dVar.field_fakeSignature = bxVar.f395970g;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneCheckBigFileDownload", "summerbig onGYNetEnd field_signature[%s], field_fakeAeskey[%s], field_fakeSignature[%s], update[%b]", x8.G1(dVar.field_signature), x8.G1(dVar.field_fakeAeskey), x8.G1(dVar.field_fakeSignature), Boolean.valueOf(((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).update(dVar, new String[0])));
            if (this.f319710g) {
                Object[] objArr = new Object[1];
                String str3 = dVar.field_signature;
                objArr[0] = Integer.valueOf(str3 == null ? -1 : str3.length());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneCheckBigFileDownload", "summerapp onSceneEnd CheckBigFileDownload ok signature len[%d] start NetSceneDownloadAppAttach", objArr);
                ((com.tencent.mm.pluginsdk.model.app.a3) ((vr.x1) bv4.n0.c(vr.x1.class))).aa(false);
                dVar.field_status = 101;
                dVar.field_lastModifyTime = kc.e();
                ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).update(dVar, new String[0]);
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new l0(dVar.field_msgInfoId, dVar.field_msgInfoTalker, dVar.field_mediaId, null));
            }
            h0 h0Var = this.f319711h;
            if (h0Var != null) {
                ax axVar = (ax) oVar.f66620a.f66594a;
                ((ww.b) h0Var).a(str, axVar.f395149h, axVar.f395148g, bxVar.f395967d, bxVar.f395969f, bxVar.f395970g, axVar.f395147f);
                this.f319711h = null;
            }
        } else {
            h0 h0Var2 = this.f319711h;
            if (h0Var2 != null) {
                ((ww.b) h0Var2).a(str, "", "", "", "", "", 0L);
                this.f319711h = null;
            }
        }
        this.f319707d.onSceneEnd(i17, i18, str, this);
    }

    public i0(com.tencent.mm.pluginsdk.model.app.d dVar, String str, String str2, String str3, String str4, String str5, boolean z16, h0 h0Var) {
        this.f319710g = false;
        this.f319710g = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ax();
        lVar.f66575b = new bx();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkbigfiledownload";
        lVar.f66577d = 728;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f319708e = oVarA;
        this.f319709f = dVar;
        if (h0Var != null) {
            this.f319711h = h0Var;
        }
        ax axVar = (ax) oVarA.f66620a.f66594a;
        axVar.f395148g = str;
        axVar.f395147f = dVar.field_totalLen;
        axVar.f395149h = str2;
        axVar.f395152n = str3;
        axVar.f395151m = str4;
        axVar.f395145d = str5;
        axVar.f395146e = (String) rg0.j1.u().d().l(2, "");
        axVar.f395150i = 7;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneCheckBigFileDownload", "summerbig AESKey[%s] FileMd5[%s] FileName[%s] FileExt[%s] FileSize[%d] FileType[%d] autoDownload[%s] stack[%s]", x8.G1(axVar.f395148g), axVar.f395149h, axVar.f395152n, axVar.f395151m, Long.valueOf(axVar.f395147f), Integer.valueOf(axVar.f395150i), Boolean.valueOf(z16), new c4());
    }
}
