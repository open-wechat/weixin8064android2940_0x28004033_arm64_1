package aw0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.util.Map;

/* loaded from: classes7.dex */
public class m1 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ u0 f9813d;

    public m1(u0 u0Var) {
        this.f9813d = u0Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [com.tencent.mm.storage.i8, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) throws Throwable {
        ?? r86;
        u0 u0Var = this.f9813d;
        u0Var.Q();
        String str2 = u0Var.f10001r;
        if (i16 == -21005) {
            String str3 = u0Var.f10001r;
            return 0;
        }
        if (i16 != 0) {
            b3.H(u0Var.f9992f);
            u0Var.f9990d.onSceneEnd(3, i16, "", u0Var);
            return 0;
        }
        u0Var.f9997n = b3.g(u0Var.f9992f);
        t2 t2Var = u0Var.f9997n;
        if (t2Var == null || t2Var.f9972i == 105) {
            int i17 = t2Var == null ? -1 : t2Var.f9972i;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s info is null or has paused, status:%d", u0Var.Q(), Integer.valueOf(i17));
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ma(u0Var.f10001r);
            u0Var.f9990d.onSceneEnd(3, i16, "info is null or has paused, status" + i17, u0Var);
            return 0;
        }
        if (fVar != null) {
            if (t2Var.f9967d > fVar.field_finishedLength) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneUploadVideo", "%s cdntra cdnEndProc error oldpos:%d newpos:%d", u0Var.Q(), Integer.valueOf(u0Var.f9997n.f9967d), Long.valueOf(fVar.field_finishedLength));
                return 0;
            }
            t2Var.f9974k = x8.i1();
            t2 t2Var2 = u0Var.f9997n;
            t2Var2.f9967d = (int) fVar.field_finishedLength;
            t2Var2.U = 1032;
            b3.R(t2Var2);
            return 0;
        }
        if (gVar != null) {
            if (gVar.field_retCode != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneUploadVideo", "%s cdntra sceneResult.retCode :%d arg[%s] info[%s]", u0Var.Q(), Integer.valueOf(gVar.field_retCode), gVar.field_arg, gVar.field_transInfo);
                b3.H(u0Var.f9992f);
                u0Var.f9990d.onSceneEnd(3, gVar.field_retCode, "", u0Var);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s summersafecdn uploadvideo by cdn, videohash isHitCacheUpload: %d, enableHitcheck:%b", u0Var.Q(), Integer.valueOf(gVar.field_UploadHitCacheType), Boolean.valueOf(u0Var.f10000q));
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf((u0Var.f10005v ? 810 : u0Var.f10004u ? com.tencent.mm.plugin.appbrand.jsapi.pay.d1.CTRL_INDEX : 830) + gVar.field_UploadHitCacheType);
                objArr[1] = Integer.valueOf(u0Var.f9997n.f9969f);
                g0Var.c(12696, objArr);
                boolean z17 = gVar.field_isVideoReduced;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s it video was reduced by cdn %b %s", u0Var.Q(), Boolean.valueOf(z17), u0Var.f9992f);
                if (z17) {
                    r86 = 0;
                    g0Var.idkeyStat(106L, 200L, 1L, false);
                } else {
                    Object obj = null;
                    g0Var.idkeyStat(106L, 205L, 1L, false);
                    if (u0Var.f10006w > 0 && gVar.field_thumbimgLength > 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s send video thumb too big thumb length [%d, %d] ", u0Var.Q(), Integer.valueOf(u0Var.f10006w), Integer.valueOf(gVar.field_thumbimgLength));
                        if (u0Var.f10006w * 2 > gVar.field_thumbimgLength) {
                            g0Var.idkeyStat(106L, 206L, 1L, false);
                        } else {
                            g0Var.idkeyStat(106L, 207L, 1L, false);
                        }
                    }
                    int iL = (int) w6.l(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, u0Var.f9992f, false));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s send video too big thumb length [%d, %d] ", u0Var.Q(), Integer.valueOf(u0Var.f9997n.f9969f), Integer.valueOf(iL));
                    if (u0Var.f9997n.f9969f != iL) {
                        g0Var.idkeyStat(106L, 208L, 1L, false);
                        r86 = obj;
                    } else {
                        g0Var.idkeyStat(106L, 209L, 1L, false);
                        r86 = obj;
                    }
                }
                u0Var.f9997n = b3.g(u0Var.f9992f);
                if (x8.K0(u0Var.f9997n.g())) {
                    String str4 = (((("<msg><videomsg aeskey=\"" + gVar.field_aesKey + "\" cdnthumbaeskey=\"" + gVar.field_aesKey + "\" cdnvideourl=\"" + gVar.field_fileId + "\" ") + "cdnthumburl=\"" + gVar.field_fileId + "\" ") + "length=\"" + gVar.field_fileLength + "\" ") + "thumbfullmd5=\"" + gVar.field_thumbfilemd5 + "\" ") + "cdnthumblength=\"" + gVar.field_thumbimgLength + "\"/>";
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(str4);
                    String str5 = u0Var.f9997n.N;
                    sb6.append(str5 != null ? str5 : "");
                    String str6 = sb6.toString() + "</msg>";
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadVideo", "%s cdn callback new build cdnInfo:%s", u0Var.Q(), str6);
                    t2 t2Var3 = u0Var.f9997n;
                    t2Var3.f9986w = str6;
                    b3.R(t2Var3);
                }
                Map mapC = da.c(u0Var.f9997n.g(), "msg", r86);
                if (mapC != null) {
                    boolean z18 = m2.ya().z(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(r86, v55.w.f378991s, u0Var.f9992f, false), (String) mapC.get(".msg.videomsg.$cdnvideourl"), (String) mapC.get(".msg.videomsg.$aeskey"));
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = Integer.valueOf((z18 ? 1 : 2) + 900);
                    objArr2[1] = Integer.valueOf(u0Var.f9997n.f9969f);
                    g0Var.c(12696, objArr2);
                }
                if (u0Var.f9997n.f9987x == 4) {
                    u0.K(u0Var, gVar);
                    return 0;
                }
                fs4.d0.f233201a.g(u0Var.f9992f, gVar.field_UploadHitCacheType);
                com.tencent.mm.modelimage.n2 n2VarJ = com.tencent.mm.modelimage.n2.j();
                n2VarJ.f66998o = u0Var.f9992f;
                n2VarJ.f66999p = z17 ? 0 : u0Var.L();
                n2VarJ.f67000q = gVar;
                n2VarJ.f67001r = new l1(this, gVar);
                n2VarJ.f216438i = 4;
                n2VarJ.a().a();
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
