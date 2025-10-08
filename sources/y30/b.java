package y30;

import bv4.n0;
import com.tencent.mm.modelbase.b3;
import com.tencent.mm.modelbase.u2;
import com.tencent.mm.network.s;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import d30.o0;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.o;
import oh5.f0;
import r53.i3;
import r53.q3;
import rg0.j1;
import un4.v;
import wq4.cq;
import wq4.dq;
import wq4.gp3;
import wq4.hp3;
import wq4.lh6;

/* loaded from: classes7.dex */
public final class b implements dm.j {

    /* renamed from: d */
    public final l30.g f428848d;

    /* renamed from: e */
    public final on4.d f428849e;

    /* renamed from: f */
    public String f428850f;

    public b(l30.g params, on4.d imgMsg) {
        o.g(params, "params");
        o.g(imgMsg, "imgMsg");
        this.f428848d = params;
        this.f428849e = imgMsg;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        StringBuilder sb6 = new StringBuilder("getCdnAuthInfo[");
        l30.g gVar = this.f428848d;
        sb6.append(gVar.f295486a);
        sb6.append("] mediaId:");
        sb6.append(str);
        f0 f0Var = null;
        m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", sb6.toString(), null);
        cq cqVar = new cq();
        cqVar.f396642d = gVar.f295490e;
        cqVar.f396643e = gVar.f295488c;
        cqVar.f396644f = gVar.f295489d;
        on4.d dVar = this.f428849e;
        cqVar.f396645g = dVar.o().r();
        cqVar.f396646h = dVar.o().u();
        o0 o0Var = gVar.f295492g;
        cqVar.f396649n = o0Var.f207682d;
        cqVar.f396650o = o0Var.f207680b;
        cqVar.f396651p = o0Var.f207681c;
        cqVar.f396652q = o0Var.f207683e;
        cqVar.f396647i = o0Var.f207684f;
        cqVar.f396657v = dVar.o().k();
        on4.b bVarK = dVar.k();
        cqVar.A = bVarK != null ? bVarK.getAppId() : null;
        on4.b bVarK2 = dVar.k();
        cqVar.D = bVarK2 != null ? bVarK2.k() : null;
        on4.b bVarK3 = dVar.k();
        cqVar.B = bVarK3 != null ? bVarK3.m() : null;
        on4.b bVarK4 = dVar.k();
        cqVar.C = bVarK4 != null ? bVarK4.o() : null;
        if (((PluginMessengerFoundation) ((q3) n0.c(q3.class))).fa(gVar.f295489d)) {
            cqVar.E = ((u1) ((i3) j1.s(i3.class))).fa().X(gVar.f295489d);
        }
        cqVar.F = dVar.t();
        cqVar.G = dVar.p();
        cqVar.I = 1;
        cqVar.H = dVar.o().z();
        cqVar.K = dVar.o().A();
        v vVarU = dVar.u();
        if (vVarU != null) {
            hp3 hp3Var = new hp3();
            hp3Var.f400946d = vVarU.getAppId();
            hp3Var.f400949g = vVarU.k();
            hp3Var.f400948f = vVarU.getIconUrl();
            hp3Var.f400947e = vVarU.getNickname();
            hp3Var.f400951i = String.valueOf(vVarU.o());
            hp3Var.f400950h = vVarU.m();
            hp3Var.f400952m = vVarU.p();
            cqVar.M = hp3Var;
        }
        un4.j jVarR = dVar.r();
        if (jVarR != null) {
            gp3 gp3Var = new gp3();
            gp3Var.f400134d = jVarR.m();
            gp3Var.f400135e = jVarR.k();
            cqVar.L = gp3Var;
        }
        cqVar.f396659x = 0;
        o0 o0Var2 = gVar.f295492g;
        cqVar.f396660y = o0Var2.f207692n;
        cqVar.f396661z = o0Var2.f207679a;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = cqVar;
        lVar.f66575b = new lh6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/uploadmsgimg";
        lVar.f66577d = 625;
        lVar.f66578e = 9;
        lVar.f66579f = 1000000009;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.network.o oVarB = j1.d().f66669d.B();
        String str2 = "getCdnAuthInfo[" + gVar.f295486a + "] login:%s";
        Object[] objArr = new Object[1];
        objArr[0] = oVarB != null ? Boolean.valueOf(oVarB.isLogin()) : "acc == null";
        m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", str2, objArr);
        if (oVarB != null) {
            if (!oVarB.isLogin()) {
                oVarB = null;
            }
            if (oVarB != null) {
                if (u2.c(oVarB.p(1), 0, oVarB.n(), oVarB.q(), oVarA.getReqObj(), byteArrayOutputStream, oVarB.isForeground())) {
                    String str3 = gVar.f295486a;
                } else {
                    m2.e("MicroMsg.ImgUpload.MsgImgUploadFSC", "getCdnAuthInfo[" + gVar.f295486a + "] failed. clientimgid:%s", cqVar.f396642d);
                    gVar.f295493h.put("up_req_auth_err", 1);
                }
                f0Var = f0.f319900a;
            }
        }
        if (f0Var == null) {
            gVar.f295493h.put("up_req_auth_err", 2);
            m2.e("MicroMsg.ImgUpload.MsgImgUploadFSC", "getCdnAuthInfo[" + gVar.f295486a + "] accinfo return null. clientimgid:%s", cqVar.f396642d);
        }
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        com.tencent.mm.network.o oVarB;
        StringBuilder sb6 = new StringBuilder("decodePrepareResponse[");
        l30.g gVar = this.f428848d;
        sb6.append(gVar.f295486a);
        sb6.append("] mediaId:");
        sb6.append(str);
        byte[] bArr2 = null;
        m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", sb6.toString(), null);
        PInt pInt = new PInt();
        dq dqVar = new dq();
        try {
            s sVar = j1.d().f66669d;
            byte[] bArrC = b3.c(110, bArr, (sVar == null || (oVarB = sVar.B()) == null) ? null : oVarB.p(1), pInt, dqVar);
            m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", "decodePrepareResponse[" + gVar.f295486a + "] aeskey[%s], fileid[%s], clientimgid[%s]", dqVar.f397495i, dqVar.f397496m, dqVar.f397490d);
            this.f428850f = dqVar.f397495i;
            ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).ga(dqVar.f397498o);
            m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", "decodePrepareResponse[" + gVar.f295486a + "].ActionFlag:%s", Integer.valueOf(dqVar.f397498o));
            bArr2 = bArrC;
        } catch (Exception e16) {
            m2.e("MicroMsg.ImgUpload.MsgImgUploadFSC", "decodePrepareResponse[" + gVar.f295486a + "] Exception:%s", e16);
            gVar.f295493h.put("up_resp_decode_err", 1);
            this.f428850f = null;
        }
        String str2 = "decodePrepareResponse[" + gVar.f295486a + "] clientmediaid:%s, ret:%d result:%b aesKey:%s";
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(pInt.value);
        objArr[2] = Boolean.valueOf(bArr2 == null);
        objArr[3] = this.f428850f;
        m2.j("MicroMsg.ImgUpload.MsgImgUploadFSC", str2, objArr);
        return bArr2;
    }
}
