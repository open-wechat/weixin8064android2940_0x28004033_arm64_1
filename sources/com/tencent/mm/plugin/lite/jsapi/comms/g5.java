package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/g5;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class g5 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: h, reason: collision with root package name */
    public JSONObject f135054h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f135055i;

    /* renamed from: g, reason: collision with root package name */
    public boolean f135053g = true;

    /* renamed from: m, reason: collision with root package name */
    public String f135056m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f135057n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f135058o = "";

    /* JADX WARN: Can't wrap try/catch for region: R(11:10|67|11|12|68|13|(1:15)(2:16|(1:18)(4:19|61|20|(2:32|33)))|63|29|30|(0)) */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(java.lang.String r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.jsapi.comms.g5.A(java.lang.String, java.lang.String):void");
    }

    public final void B(String str) {
        this.f135058o = str;
        boolean z16 = true;
        String strY = y(this.f135057n, true);
        if (strY != null && strY.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            A(str, strY);
        } else if (this.f135055i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiShareMediaToTimeline", "wait thumb cdn download ...", null);
        } else {
            this.f134947f.a("load thumb media fail");
        }
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("params is null");
            return;
        }
        String strE = com.tencent.mm.plugin.lite.logic.p2.e(str, "bundle", null);
        kotlin.jvm.internal.o.f(strE, "getLiteAppTempPath(...)");
        this.f135056m = strE;
        String strOptString = jSONObject.optString("type", "");
        if (!strOptString.equals("image") && !strOptString.equals("video")) {
            this.f134947f.a("only support image | video");
        }
        this.f135053g = strOptString.equals("image");
        String strOptString2 = jSONObject.optString("thumbUri", "");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f135057n = strOptString2;
        this.f135054h = jSONObject.optJSONObject("tailInfo");
        String strY = y(jSONObject.optString("uri"), this.f135053g);
        if (strY == null || strY.length() == 0) {
            if (this.f135055i) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiShareMediaToTimeline", "wait cdn download ...", null);
                return;
            } else {
                this.f134947f.a("load media fail");
                return;
            }
        }
        if (!this.f135053g) {
            if (!(this.f135057n.length() == 0)) {
                B(strY);
                return;
            }
        }
        A(strY, "");
    }

    public final String y(String str, boolean z16) {
        String strSubstring = str;
        this.f135055i = false;
        if (strSubstring == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsApiShareMediaToTimeline", "uri is empty", null);
            return null;
        }
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(strSubstring)) {
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            qc.c cVar = this.f134946e;
            String strQb = ((com.tencent.mm.feature.lite.i) g0Var).Qb(cVar.f335424b, cVar.f335423a, strSubstring);
            kotlin.jvm.internal.o.d(strQb);
            if (!(strQb.length() == 0)) {
                return strQb;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsApiShareMediaToTimeline", "getFilePathByBothLocalId return empty result", null);
            return null;
        }
        if (wk5.i0.w(strSubstring, "http", false)) {
            this.f135055i = true;
            if (z16) {
                ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(strSubstring, new d5(strSubstring, this));
            } else {
                d.a(this.f134946e.f335424b, strSubstring, new e5(this));
            }
            return null;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsApiShareMediaToTimeline", "unsupported uri: ".concat(strSubstring), null);
            return null;
        }
        int I = wk5.n0.I(str, ";base64,", 0, false, 6, null);
        if (I != -1) {
            strSubstring = strSubstring.substring(I + 8);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        }
        try {
            byte[] bArrDecode = Base64.decode(strSubstring, 2);
            kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
            int length = bArrDecode.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(bArrDecode);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiShareMediaToTimeline", "loadBase64Image", "(Ljava/lang/String;)Ljava/lang/String;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiShareMediaToTimeline", "loadBase64Image", "(Ljava/lang/String;)Ljava/lang/String;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            if (bitmapDecodeByteArray == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiShareMediaToTimeline", "bitmap decode error", null);
                return null;
            }
            String str2 = "MMImage_" + com.tencent.mm.sdk.platformtools.z2.a(strSubstring) + ResourcesUtils.JPG;
            z(bitmapDecodeByteArray, this.f135056m, str2);
            String str3 = this.f135056m + str2;
            if (w6.k(str3)) {
                return str3;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiShareMediaToTimeline", "saveBitmapToFile fail, filePath: " + str3, null);
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiShareMediaToTimeline", "error base64, decode failed %s", e16.getMessage());
            return null;
        }
    }

    public final void z(Bitmap bitmap, String str, String str2) {
        if (bitmap == null) {
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str + str2, true);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LiteAppJsApiShareMediaToTimeline", "save temp file failed", null);
        }
    }
}
