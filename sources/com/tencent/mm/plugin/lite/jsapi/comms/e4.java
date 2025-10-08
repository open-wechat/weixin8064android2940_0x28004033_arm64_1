package com.tencent.mm.plugin.lite.jsapi.comms;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.as5;
import wq4.de6;
import wq4.e05;
import wq4.ee6;
import wq4.f05;
import wq4.k05;
import wq4.l05;
import wq4.m05;
import wq4.n76;
import wq4.nw3;
import wq4.p86;
import wq4.zf5;

/* loaded from: classes12.dex */
public class e4 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public String f135030g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f135031h = false;

    /* renamed from: i, reason: collision with root package name */
    public m05 f135032i = m05.DOCUMENT;

    /* renamed from: m, reason: collision with root package name */
    public final hu0.m0 f135033m = new hu0.m0() { // from class: com.tencent.mm.plugin.lite.jsapi.comms.e4$$a
        @Override // hu0.m0
        public final void a(hu0.j1 j1Var) throws JSONException {
            e4 e4Var = this.f135034a;
            e4Var.getClass();
            int iOrdinal = j1Var.f264993a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    dm.g gVar = j1Var.f264998f;
                    try {
                        byte[] bArr = gVar.f214938p.bizRspPayLoad;
                        m05 m05Var = m05.IMAGE;
                        if ((bArr == null || bArr.length == 0) && e4Var.f135032i != m05Var) {
                            com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "response empty", null);
                            e4Var.f134946e.b("response empty");
                            return;
                        }
                        m05 m05Var2 = e4Var.f135032i;
                        if (m05Var2 == m05.DOCUMENT) {
                            f05 f05Var = new f05();
                            f05Var.fromProtobuf(gVar.f214938p.bizRspPayLoad);
                            e4Var.A(f05Var);
                            return;
                        } else if (m05Var2 == m05.ARCHIVE) {
                            e05 e05Var = new e05();
                            e05Var.fromProtobuf(gVar.f214938p.bizRspPayLoad);
                            e4Var.z(e05Var);
                            return;
                        } else {
                            if (m05Var2 == m05Var) {
                                e4Var.B();
                                return;
                            }
                            return;
                        }
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "response io exception. %s", e16.toString());
                        e4Var.f134946e.b(String.format("response io exception. %s", e16.toString()));
                        return;
                    }
                }
                if (iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 10) {
                    return;
                }
            }
            Integer numValueOf = Integer.valueOf(j1Var.f264995c);
            hu0.i1 i1Var = j1Var.f264993a;
            com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "cnd listener action: %s, code: %s", i1Var, numValueOf);
            e4Var.f134946e.b(String.format("download error. %s code: %d", i1Var, Integer.valueOf(j1Var.f264995c)));
        }
    };

    public static JSONArray y(f05 f05Var) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = f05Var.getList(8).iterator();
        while (it.hasNext()) {
            as5 as5Var = (as5) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(oa.b.INDEX, as5Var.getInteger(0));
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, as5Var.getString(1));
            JSONArray jSONArray2 = new JSONArray();
            Iterator it5 = as5Var.getList(2).iterator();
            while (it5.hasNext()) {
                p86 p86Var = (p86) it5.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("subType", p86Var.getString(2));
                jSONObject2.put("xIndex", p86Var.getInteger(0));
                jSONObject2.put("yIndex", p86Var.getInteger(1));
                jSONArray2.put(jSONObject2);
            }
            jSONObject.put("tiles", jSONArray2);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public final void A(f05 f05Var) throws JSONException {
        if (n76.a(f05Var.getInteger(1)) == n76.ERROR) {
            this.f134946e.b("download error");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f135031h) {
                i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                qc.c cVar = this.f134946e;
                String str = cVar.f335424b;
                long j16 = cVar.f335423a;
                String str2 = this.f135030g;
                ((com.tencent.mm.feature.lite.i) g0Var).getClass();
                jSONObject.put(gl.d4.COL_LOCALID, LiteAppCenter.generateLiteAppLocalId(j16, str, str2));
                jSONObject.put("cache", false);
                this.f134946e.f(jSONObject, false);
                return;
            }
            jSONObject.put("imgWidth", f05Var.getInteger(5));
            jSONObject.put("imgHeight", f05Var.getInteger(6));
            int integer = f05Var.getInteger(4);
            zf5 zf5Var = null;
            zf5 zf5Var2 = zf5.PAGES;
            zf5 zf5Var3 = zf5.SHEETS;
            jSONObject.put("type", (integer != 0 ? integer != 1 ? null : zf5Var3 : zf5Var2).f415994d);
            jSONObject.put("status", n76.a(f05Var.getInteger(1)).f405469d);
            jSONObject.put("limitReason", nw3.a(f05Var.getInteger(3)).f406098d);
            jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, f05Var.getString(11));
            int integer2 = f05Var.getInteger(4);
            if ((integer2 != 0 ? integer2 != 1 ? null : zf5Var3 : zf5Var2) == zf5Var2) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = f05Var.getList(7).iterator();
                while (it.hasNext()) {
                    k05 k05Var = (k05) it.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("subType", k05Var.getString(1));
                    jSONObject2.put(oa.b.INDEX, k05Var.getInteger(0));
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("pages", jSONArray);
            } else {
                int integer3 = f05Var.getInteger(4);
                if (integer3 == 0) {
                    zf5Var = zf5Var2;
                } else if (integer3 == 1) {
                    zf5Var = zf5Var3;
                }
                if (zf5Var != zf5Var3) {
                    return;
                } else {
                    jSONObject.put("sheets", y(f05Var));
                }
            }
            this.f134946e.f(jSONObject, false);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "preview response json exception: %s", e16.toString());
            this.f134946e.b("preview response json exception");
        }
    }

    public final void B() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f135031h) {
                i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                qc.c cVar = this.f134946e;
                String str = cVar.f335424b;
                long j16 = cVar.f335423a;
                String str2 = this.f135030g;
                ((com.tencent.mm.feature.lite.i) g0Var).getClass();
                jSONObject.put(gl.d4.COL_LOCALID, LiteAppCenter.generateLiteAppLocalId(j16, str, str2));
                jSONObject.put("cache", false);
                this.f134946e.f(jSONObject, false);
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "preview image response json exception: %s", e16.toString());
            this.f134946e.b("preview image response json exception");
        }
    }

    public JSONObject C(de6 de6Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, de6Var.getString(0));
        int integer = de6Var.getInteger(1);
        jSONObject.put("type", (integer != 0 ? integer != 1 ? null : ee6.DIRECTORY : ee6.FILE).f398146d);
        jSONObject.put("size", de6Var.getLong(2));
        jSONObject.put("mtime", de6Var.getLong(3));
        jSONObject.put("limitReason", nw3.a(de6Var.getInteger(4)).f406098d);
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < de6Var.getList(5).size(); i16++) {
            jSONArray.put(C((de6) de6Var.getList(5).get(i16)));
        }
        if (jSONArray.length() > 0) {
            jSONObject.put("files", jSONArray);
        }
        return jSONObject;
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("RequestPreviewFileInfo", "invoke requestPreviewFileInfo.", null);
        String strOptString = jSONObject.optString("fileId");
        String strOptString2 = jSONObject.optString("aesKey");
        String strOptString3 = jSONObject.optString("fileExt");
        long jOptLong = jSONObject.optLong("fileSize", 0L);
        String strOptString4 = jSONObject.optString("subType");
        String strOptString5 = jSONObject.optString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
        String strOptString6 = jSONObject.optString("password");
        int iOptInt = jSONObject.optInt("previewType", 0);
        this.f135032i = iOptInt != 0 ? iOptInt != 1 ? iOptInt != 2 ? iOptInt != 3 ? null : m05.ARCHIVE : m05.VIDEO : m05.IMAGE : m05.DOCUMENT;
        if (strOptString.isEmpty() || strOptString2.isEmpty() || strOptString3.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "requestPreviewFileInfo failed. invalid params. %s", jSONObject.toString());
            this.f134946e.b("invalid params");
            return;
        }
        this.f135030g = com.tencent.mm.plugin.lite.logic.p2.f() + yj.k.d(String.format("%s_%s_%s", strOptString, strOptString4, strOptString5).getBytes());
        if (!strOptString4.isEmpty()) {
            this.f135031h = true;
            z7 z7VarA = z7.a(this.f135030g);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                    qc.c cVar = this.f134946e;
                    String str3 = cVar.f335424b;
                    long j16 = cVar.f335423a;
                    String str4 = this.f135030g;
                    ((com.tencent.mm.feature.lite.i) g0Var).getClass();
                    jSONObject2.put(gl.d4.COL_LOCALID, LiteAppCenter.generateLiteAppLocalId(j16, str3, str4));
                    jSONObject2.put("cache", true);
                    this.f134946e.f(jSONObject2, false);
                    return;
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "preview response json exception: %s", e16.toString());
                    this.f134946e.b("preview response json exception");
                    return;
                }
            }
        }
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_DownloadPreviewImage";
        lVar.field_appType = 8;
        lVar.field_fileType = ((jOptLong / 1048576) > 25L ? 1 : ((jOptLong / 1048576) == 25L ? 0 : -1)) > 0 ? 7 : 5;
        lVar.f214951h = 8;
        lVar.field_fileId = strOptString;
        lVar.field_mediaId = String.format("preview_%d_%d", Long.valueOf(this.f134946e.f335427e), Long.valueOf(System.currentTimeMillis()));
        lVar.field_aesKey = strOptString2;
        lVar.field_fullpath = this.f135030g;
        lVar.Z = 20;
        l05 l05Var = new l05();
        l05Var.set(0, strOptString3);
        l05Var.set(1, strOptString4);
        l05Var.set(2, strOptString5);
        l05Var.set(3, strOptString6);
        l05Var.set(4, Integer.valueOf(this.f135032i.f404575d));
        try {
            lVar.P = l05Var.toByteArray();
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "buildRequestTask failed. %s", e17.getMessage());
        }
        ((wv.f) ((xv.x) bv4.n0.c(xv.x.class))).ma(lVar, new WeakReference(this.f135033m));
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }

    public final void z(e05 e05Var) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", e05Var.getInteger(4));
            jSONObject.put("status", n76.a(e05Var.getInteger(1)).f405469d);
            jSONObject.put("limitReason", nw3.a(e05Var.getInteger(3)).f406098d);
            jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, e05Var.getString(8));
            JSONArray jSONArray = new JSONArray();
            for (int i16 = 0; i16 < e05Var.getList(5).size(); i16++) {
                jSONArray.put(C((de6) e05Var.getList(5).get(i16)));
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("files", jSONArray);
            }
            this.f134946e.f(jSONObject, false);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("RequestPreviewFileInfo", "preview archive response json exception: %s", e16.toString());
            this.f134946e.b("preview archive response json exception");
        }
    }
}
