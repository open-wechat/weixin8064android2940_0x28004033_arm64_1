package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.choosemsgfile.compat.MsgFile;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f77297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z3 f77298e;

    public y3(z3 z3Var, ArrayList arrayList) {
        this.f77298e = z3Var;
        this.f77297d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        JSONObject jSONObject;
        com.tencent.mm.vfs.x1 x1VarM;
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f77297d.iterator();
        while (it.hasNext()) {
            MsgFile msgFile = (MsgFile) it.next();
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMessageFile", e16, "", new Object[0]);
            }
            if (x8.K0(msgFile.f61675e) || !com.tencent.mm.vfs.w6.k(msgFile.f61675e)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMessageFile", "msgFile:%s is not exist", msgFile.f61675e);
            } else {
                if ("image".equals(msgFile.f61678h)) {
                    int iA = com.tencent.mm.sdk.platformtools.l.a(msgFile.f61675e);
                    if (iA != 0) {
                        com.tencent.mm.vfs.r6 r6VarAllocTempFile = this.f77298e.f77318a.getFileSystem().allocTempFile(msgFile.f61676f);
                        if (r6VarAllocTempFile != null) {
                            boolean zU0 = com.tencent.mm.sdk.platformtools.x.u0(msgFile.f61675e, iA, "png".equals(msgFile.f61679i) ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 100, r6VarAllocTempFile.o());
                            if (zU0) {
                                msgFile.f61675e = r6VarAllocTempFile.o();
                                msgFile.f61674d = (int) r6VarAllocTempFile.z();
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMessageFile", "isOk:%b degree:%d msgFile:%s", Boolean.valueOf(zU0), Integer.valueOf(iA), msgFile);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMessageFile", "allocTempFile failed", null);
                        }
                    }
                    l7.a(msgFile.f61675e);
                }
                if (com.tencent.mm.sdk.platformtools.y1.g(msgFile.f61675e)) {
                    String strDa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).da(msgFile.f61675e, 1);
                    msgFile.f61675e = strDa;
                    com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(strDa);
                    String str = z7VarA.f199965f;
                    if (str != null) {
                        String strK = e8.k(str, false, false);
                        if (!z7VarA.f199965f.equals(strK)) {
                            z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                    long j16 = 0;
                    if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                        j16 = x1VarM.f199919c;
                    }
                    msgFile.f61674d = (int) j16;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMessageFile", "convert wxam to jpg, msgFile = " + msgFile, null);
                }
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(msgFile.f61675e);
                zc1.e0 e0Var = new zc1.e0();
                com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarCreateTempFileFrom = this.f77298e.f77318a.getFileSystem().createTempFileFrom(r6Var, msgFile.f61679i, false, e0Var);
                if (i1VarCreateTempFileFrom == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
                    jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, e0Var.f443487a);
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, msgFile.f61676f);
                    jSONObject.put("size", msgFile.f61674d);
                    jSONObject.put("type", msgFile.f61678h);
                    jSONObject.put("time", msgFile.f61677g);
                    jSONArray.put(jSONObject);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMessageFile", "msgFile:%s result:%s", msgFile, i1VarCreateTempFileFrom);
                }
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errMsg", this.f77298e.f77320c.k() + ":ok");
            jSONObject2.put("tempFiles", jSONArray);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiChooseMessageFile", e17, "", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMessageFile", "chooseMessageFile:%s", jSONObject2.toString());
        z3 z3Var = this.f77298e;
        z3Var.f77318a.a(z3Var.f77319b, jSONObject2.toString());
    }
}
