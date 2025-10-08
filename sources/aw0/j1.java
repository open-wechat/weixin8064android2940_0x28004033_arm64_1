package aw0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Map;

/* loaded from: classes7.dex */
public class j1 implements ap4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f9798a;

    public j1(u0 u0Var) {
        this.f9798a = u0Var;
    }

    @Override // ap4.f
    public void a(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideo", "onUploadFailure, errCode:%s, uploadID:%s", Integer.valueOf(i16), str);
        u0 u0Var = this.f9798a;
        b3.H(u0Var.f9992f);
        u0Var.f9990d.onSceneEnd(3, i16, "", u0Var);
    }

    @Override // ap4.f
    public void b(float f16, long j16) {
        u0 u0Var = this.f9798a;
        t2 t2VarG = b3.g(u0Var.f9992f);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideo", "%s info is null", u0Var.Q());
            return;
        }
        if (t2VarG.f9967d > j16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra cdnEndProc error oldpos:%d newpos:%d", u0Var.Q(), Integer.valueOf(t2VarG.f9967d), Long.valueOf(j16));
            return;
        }
        t2VarG.f9974k = x8.i1();
        t2VarG.f9967d = (int) j16;
        t2VarG.U = 1032;
        b3.R(t2VarG);
    }

    @Override // ap4.f
    public void c(ap4.k kVar) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "upload success, field_aesKey:%s, fileId:%s, fileLen:%s", kVar.f8669b, kVar.f8668a, Long.valueOf(kVar.f8671d));
        boolean z16 = x8.f182599a;
        System.currentTimeMillis();
        long j16 = this.f9798a.f10002s;
        dm.g gVar = new dm.g();
        gVar.field_aesKey = kVar.f8669b;
        gVar.field_fileId = kVar.f8668a;
        gVar.field_filemd5 = kVar.f8670c;
        gVar.field_fileLength = kVar.f8671d;
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        v55.w wVar = v55.w.f378991s;
        String strCb = ((y40.b) t0Var).cb(null, wVar, this.f9798a.f9992f, false);
        String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, this.f9798a.f9992f, false);
        gVar.field_thumbimgLength = (int) w6.l(this.f9798a.N(strLb));
        ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).getClass();
        hu0.c3.Ka().getClass();
        gVar.field_filecrc = CdnLogic.calcFileCrc32(w6.i(strCb, false));
        gVar.field_toUser = this.f9798a.f9997n.h();
        ((rd5.t0) rd5.t0.f344539d).g(new g1(this, strLb));
        t2 t2VarG = b3.g(this.f9798a.f9992f);
        if (x8.K0(t2VarG.g())) {
            String str = ((("<msg><videomsg aeskey=\"" + gVar.field_aesKey + "\" cdnthumbaeskey=\"" + gVar.field_aesKey + "\" cdnvideourl=\"" + gVar.field_fileId + "\" ") + "cdnthumburl=\"" + gVar.field_fileId + "\" ") + "length=\"" + gVar.field_fileLength + "\" ") + "cdnthumblength=\"" + gVar.field_thumbimgLength + "\"/>";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            String str2 = t2VarG.N;
            if (str2 == null) {
                str2 = "";
            }
            sb6.append(str2);
            String str3 = sb6.toString() + "</msg>";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s cdn callback new build cdnInfo:%s", this.f9798a.Q(), str3);
            t2VarG.f9986w = str3;
            b3.R(t2VarG);
        }
        Map mapC = da.c(t2VarG.g(), "msg", null);
        if (mapC != null) {
            m2.ya().z(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, wVar, this.f9798a.f9992f, false), (String) mapC.get(".msg.videomsg.$cdnvideourl"), (String) mapC.get(".msg.videomsg.$aeskey"));
        }
        if (t2VarG.f9987x == 4) {
            u0.K(this.f9798a, gVar);
            u0 u0Var = this.f9798a;
            u0Var.f9990d.onSceneEnd(0, 0, "", u0Var);
            this.f9798a.P(gVar);
            return;
        }
        fs4.d0.f233201a.g(this.f9798a.f9992f, gVar.field_UploadHitCacheType);
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        u0 u0Var2 = this.f9798a;
        s1VarD.g(new o1(u0Var2.f9992f, u0Var2.L(), gVar, new i1(this, t2VarG)));
    }
}
