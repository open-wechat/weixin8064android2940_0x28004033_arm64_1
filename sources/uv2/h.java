package uv2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.feature.sight.api.o;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import dm.j;
import java.io.ByteArrayOutputStream;
import vt2.k1;
import wk5.i0;

/* loaded from: classes9.dex */
public final class h implements j {

    /* renamed from: d */
    public final /* synthetic */ i f376259d;

    /* renamed from: e */
    public final /* synthetic */ Context f376260e;

    public h(i iVar, Context context) {
        this.f376259d = iVar;
        this.f376260e = context;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        x1 x1VarM;
        i iVar = this.f376259d;
        iVar.getClass();
        if (fVar != null) {
            fVar.toString();
        }
        if (gVar != null) {
            gVar.toString();
        }
        if (i16 == -21005) {
            m2.j("MiniGameVideoShareProcessor", "duplicate request, ignore this request, media id is %s", str);
        } else if (i16 != 0) {
            m2.e("MiniGameVideoShareProcessor", "gamelog.share , share video , upload, upload failed start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            a aVar = iVar.f376263c;
            if (aVar != null) {
                aVar.a("upload start failed");
            }
        } else if (fVar == null && gVar != null) {
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                m2.e("MiniGameVideoShareProcessor", "gamelog.share , share video , upload, upload failed cdntra clientid:%s sceneResult.retCode:%d sceneResult[%s]", str, Integer.valueOf(i17), gVar);
                a aVar2 = iVar.f376263c;
                if (aVar2 != null) {
                    aVar2.a("upload failed");
                }
            } else {
                m2.j("MiniGameVideoShareProcessor", "gamelog.share , share video ,sceneResult.videoUrl =  " + gVar.field_fileUrl + " sceneResult.thumbUrl =  " + gVar.field_thumbUrl, null);
                String str2 = gVar.field_fileUrl;
                String str3 = gVar.field_thumbUrl;
                if (!iVar.f376265e) {
                    if (str2 == null || str2.length() == 0) {
                        m2.e("MiniGameVideoShareProcessor", "gamelog.share , share video , upload, upload failed videoUrl is null", null);
                        a aVar3 = iVar.f376263c;
                        if (aVar3 != null) {
                            aVar3.a("videoUrl is null upload failed");
                        }
                    } else {
                        if (str3 == null || str3.length() == 0) {
                            m2.e("MiniGameVideoShareProcessor", "gamelog.share , share video , upload, upload failed thumbUrl is null", null);
                            a aVar4 = iVar.f376263c;
                            if (aVar4 != null) {
                                aVar4.a("thumbUrl is null upload failed");
                            }
                        } else {
                            String strR = (!i0.w(str3, "https", false) && i0.w(str3, "http", false)) ? i0.r(str3, "http", "https", false) : str3;
                            o oVar = (o) n0.c(o.class);
                            k1 k1Var = iVar.f376261a;
                            String str4 = k1Var.f386086c;
                            ((n90.e) oVar).getClass();
                            com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str4, true);
                            z7 z7VarA = z7.a(k1Var.f386086c);
                            String str5 = z7VarA.f199965f;
                            if (str5 != null) {
                                String strK = e8.k(str5, false, false);
                                if (!str5.equals(strK)) {
                                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                                }
                            }
                            z2 z2VarO = a3.f199467a.o(z7VarA, null);
                            int i18 = (int) ((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L);
                            m2.j("MiniGameVideoShareProcessor", "gamelog.share , share video , upload, doShareCgi appid = " + k1Var.f386084a + " videoUrl = " + str2 + " thumbUrl = " + str3 + "  duration = " + bVarC.f152630a + "width = " + bVarC.f152632c + "   height = " + bVarC.f152633d + "  size= " + i18, null);
                            zt2.a aVar5 = new zt2.a();
                            zt2.f fVar2 = new zt2.f();
                            fVar2.f447393d = k1Var.f386084a;
                            fVar2.f447395f = str2;
                            fVar2.f447396g = strR;
                            fVar2.f447397h = (int) ((float) Math.ceil((double) (((float) bVarC.f152630a) / ((float) 1000))));
                            fVar2.f447398i = bVarC.f152632c;
                            fVar2.f447399m = bVarC.f152633d;
                            fVar2.f447400n = i18;
                            String str6 = k1Var.f386088e;
                            if (str6 == null) {
                                str6 = "";
                            }
                            fVar2.f447401o = str6;
                            String str7 = k1Var.f386089f;
                            fVar2.f447402p = str7 != null ? str7 : "";
                            fVar2.f447403q = k1Var.f386087d;
                            aVar5.f447379d = fVar2;
                            aVar5.f447380e = com.tencent.mm.sdk.platformtools.z2.a(k1Var.f386086c + System.currentTimeMillis());
                            l lVar = new l();
                            lVar.f66574a = aVar5;
                            lVar.f66575b = new zt2.b();
                            lVar.f66576c = "/cgi-bin/mmgame-bin/addwxagvideo";
                            lVar.f66577d = 20452;
                            ((z30.i) ((x) n0.c(x.class))).aa(lVar.a(), new d(iVar, strR, this.f376260e));
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
