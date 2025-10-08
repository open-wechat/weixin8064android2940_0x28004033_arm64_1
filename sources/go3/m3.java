package go3;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qbar.WxQBarPoint;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class m3 {

    /* renamed from: a */
    public static Boolean f254950a;

    public static boolean a(int i16) {
        return i16 == 1 || i16 == 8 || i16 == 4;
    }

    public static boolean b() {
        String[] strArrSplit;
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableNewOCRTranslation", 0);
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("PicTranslationSupportUserLanguage");
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(iB == 1);
        objArr[1] = strD;
        objArr[2] = com.tencent.mm.sdk.platformtools.k2.d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerUtil", "enable %s, support lang %s, current lang %s", objArr);
        return iB == 1 && !x8.K0(strD) && (strArrSplit = strD.split(";")) != null && Arrays.asList(strArrSplit).contains(com.tencent.mm.sdk.platformtools.k2.d());
    }

    public static boolean c(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScannerUtil", "list == null || list.size() == 0", null);
            return false;
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            l3 l3Var = (l3) arrayList.get(i16);
            if (l3Var != null) {
                if (((mm1.l) bv4.n0.c(mm1.l.class)) != null ? um1.a0.B(l3Var.f254942b) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void d(Bundle bundle, WxQBarPoint wxQBarPoint, float[] fArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerUtil", "normalizeRect", null);
        if (wxQBarPoint == null || fArr == null || fArr.length != 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerUtil", "normalizeRect fail", null);
            bundle.putFloatArray("result_normalize_rect", new float[]{0.0f, 0.0f, 1.0f, 1.0f});
            return;
        }
        float f16 = fArr[0];
        float f17 = fArr[2];
        float f18 = fArr[1];
        int i16 = (int) (f17 - f16);
        int i17 = (int) (fArr[3] - f18);
        if (i16 <= 0 || i17 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerUtil", "normalizeRect fail with args error", null);
            bundle.putFloatArray("result_normalize_rect", new float[]{0.0f, 0.0f, 1.0f, 1.0f});
            return;
        }
        float fMin = Math.min(wxQBarPoint.f201849x2, wxQBarPoint.f201850x3);
        float fMin2 = Math.min(wxQBarPoint.f201851y0, wxQBarPoint.f201854y3);
        float fMax = Math.max(wxQBarPoint.f201847x0, wxQBarPoint.f201848x1);
        float fMax2 = Math.max(wxQBarPoint.f201852y1, wxQBarPoint.f201853y2);
        float f19 = i16;
        float f26 = i17;
        bundle.putInt("result_image_width", i16);
        bundle.putInt("result_image_height", i17);
        bundle.putFloatArray("result_normalize_rect", new float[]{(fMin - f16) / f19, (fMin2 - f18) / f26, (fMax - f16) / f19, (fMax2 - f18) / f26});
    }

    public static l3 e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            l3 l3Var = new l3();
            l3Var.f254941a = jSONObject.optString("card_tp_id");
            l3Var.f254942b = jSONObject.optInt("card_type");
            l3Var.f254943c = jSONObject.optString("card_ext");
            return l3Var;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScannerUtil", e16, "", new Object[0]);
            return null;
        }
    }

    public static ArrayList f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("card_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                ArrayList arrayList = new ArrayList();
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    l3 l3Var = new l3();
                    l3Var.f254941a = jSONObjectOptJSONObject.optString("card_tp_id");
                    l3Var.f254942b = jSONObjectOptJSONObject.optInt("card_type");
                    l3Var.f254943c = jSONObjectOptJSONObject.optString("card_ext");
                    arrayList.add(l3Var);
                }
                return arrayList;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScannerUtil", "parseCardListItemArray cardItemListJson is null", null);
            return null;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScannerUtil", e16, "", new Object[0]);
            return null;
        }
    }

    public static void g() {
        boolean z16 = false;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_scan_code_multi_code_enable, 0);
        if (iSa == 0) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        } else {
            z16 = true;
        }
        f254950a = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerUtil", "updateEnableMultiCode clicfg_scan_code_multi_code_enable config: %d, enable: %b", Integer.valueOf(iSa), f254950a);
    }
}
