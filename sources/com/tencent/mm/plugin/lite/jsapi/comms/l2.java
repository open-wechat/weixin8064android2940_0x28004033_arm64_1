package com.tencent.mm.plugin.lite.jsapi.comms;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gf5.mc0;
import gf5.oc0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import urgen.ur_0025.UR_87ED;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/l2;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class l2 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public static String f135104g = "";

    /* renamed from: h, reason: collision with root package name */
    public static final b94.d5 f135105h;

    static {
        int i16 = b94.f5.f13461d;
        b94.d5 d5Var = (b94.d5) UR_87ED.UR_1332();
        kotlin.jvm.internal.o.d(d5Var);
        f135105h = d5Var;
    }

    public static final String y(l2 l2Var, mc0 mc0Var) {
        l2Var.getClass();
        int i16 = (int) ((mc0Var.f242303g * 255.0f) + 0.5f);
        String str = String.format("#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf((int) ((mc0Var.f242300d * 255.0f) + 0.5f)), Integer.valueOf((int) ((mc0Var.f242301e * 255.0f) + 0.5f)), Integer.valueOf((int) ((mc0Var.f242302f * 255.0f) + 0.5f)), Integer.valueOf(i16)}, 4));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    public final void A(Bitmap bitmap, String str) {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "#00000000";
        if (bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            this.f134947f.c(ph5.b1.d(new oh5.l("color", h0Var.f292782d)));
            return;
        }
        oh5.l lVar = null;
        if (bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetThemeColorForImage", "bitmap2ByteArray in bitmap is null", null);
        } else {
            Bitmap.Config config = bitmap.getConfig();
            if (config != Bitmap.Config.ARGB_8888) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetThemeColorForImage", "bitmap2ByteArray bitmap config invalid: %s", config);
            } else {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getByteCount());
                bitmap.copyPixelsToBuffer(byteBufferAllocateDirect);
                byte[] bArrArray = byteBufferAllocateDirect.array();
                int iArrayOffset = byteBufferAllocateDirect.arrayOffset();
                if (iArrayOffset > 0) {
                    kotlin.jvm.internal.o.d(bArrArray);
                    bArrArray = ph5.z.j0(bArrArray, ji5.p.l(iArrayOffset, bArrArray.length));
                }
                oc0 oc0Var = new oc0();
                oc0Var.f243008d = bitmap.getWidth();
                boolean[] zArr = oc0Var.f243011g;
                zArr[1] = true;
                oc0Var.f243009e = bitmap.getHeight();
                zArr[2] = true;
                oc0Var.f243010f = 4;
                zArr[3] = true;
                lVar = new oh5.l(bArrArray, oc0Var);
            }
        }
        if (lVar == null) {
            this.f134947f.c(ph5.b1.d(new oh5.l("color", h0Var.f292782d)));
            return;
        }
        ((b94.f5) f135105h).g0((byte[]) lVar.f319907d, (oc0) lVar.f319908e, new j2(this, h0Var, str));
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("fail_no param");
            return;
        }
        f135104g = "";
        String strOptString = jSONObject.optString("type");
        boolean z17 = true;
        if (!(strOptString == null || strOptString.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetThemeColorForImage", "Invoke type:%s", strOptString);
            if (kotlin.jvm.internal.o.b(strOptString, "ting")) {
                String strOptString2 = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                f135104g = strOptString2;
            }
        }
        String strOptString3 = jSONObject.optString(gl.d4.COL_LOCALID);
        if (!(strOptString3 == null || strOptString3.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetThemeColorForImage", "Invoke localId:%s", strOptString3);
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            qc.c cVar = this.f134946e;
            String strQb = ((com.tencent.mm.feature.lite.i) g0Var).Qb(cVar.f335424b, cVar.f335423a, strOptString3);
            if (x8.K0(strQb)) {
                this.f134947f.a("path or localID not exist");
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiGetThemeColorForImage", "cannot find localPath", null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(strQb);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiGetThemeColorForImage", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0));
            ie0.a.e(obj, bitmapDecodeFile, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiGetThemeColorForImage", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
            if (!(f135104g.length() > 0)) {
                String strZ = z(bitmapDecodeFile);
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetThemeColorForImage", "color:%s", strZ);
                this.f134947f.c(ph5.b1.d(new oh5.l("color", strZ)));
                return;
            }
            A(bitmapDecodeFile, f135104g);
        }
        String strOptString4 = jSONObject.optString("url");
        if (strOptString4 != null && strOptString4.length() != 0) {
            z17 = false;
        }
        if (z17) {
            this.f134947f.a("fail_no url");
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetThemeColorForImage", "Invoke url:%s", strOptString4);
            ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(strOptString4, new k2(this));
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }

    public final String z(Bitmap bitmap) {
        if (bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return "#00000000";
        }
        if (bitmap.getWidth() * bitmap.getHeight() > 500000) {
            double width = 500000.0d / (bitmap.getWidth() * bitmap.getHeight());
            bitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * width), (int) (bitmap.getHeight() * width), true);
        }
        int width2 = bitmap.getWidth() * bitmap.getHeight();
        int width3 = bitmap.getWidth();
        int iRed = 0;
        int iGreen = 0;
        int iBlue = 0;
        for (int i16 = 0; i16 < width3; i16++) {
            int height = bitmap.getHeight();
            for (int i17 = 0; i17 < height; i17++) {
                int pixel = bitmap.getPixel(i16, i17);
                iRed += Color.red(pixel);
                iGreen += Color.green(pixel);
                iBlue += Color.blue(pixel);
            }
        }
        String str = String.format("#%02X%02X%02XFF", Arrays.copyOf(new Object[]{Integer.valueOf(iRed / width2), Integer.valueOf(iGreen / width2), Integer.valueOf(iBlue / width2)}, 3));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
