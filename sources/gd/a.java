package gd;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes.dex */
public class a extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1207;
    public static final String NAME = "getWxCommFont";

    public static boolean C(File file) throws JSONException {
        String absolutePath = file.getAbsolutePath();
        m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isSafePath input: [%s]", absolutePath);
        String strJ = qy1.d.g().j("clicfg_android_wxcommfont_paths", "[\"/system/fonts\", \"/system/etc/fonts\"]", true, true);
        m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isSafePath whiteList: [%s]", strJ);
        JSONArray jSONArray = new JSONArray(strJ);
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            String string = jSONArray.getString(i16);
            if (absolutePath.startsWith(string)) {
                m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isSafePath isWhite?yes[%s]", string);
                return true;
            }
            m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isSafePath isWhite?skip[%s]", string);
        }
        m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isSafePath no white accept", null);
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, final int i16) throws JSONException {
        final t8 t8Var = (t8) lVar;
        final String strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        if (!TextUtils.isEmpty(strOptString)) {
            m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont start [%s] ", strOptString);
            ((t0) t0.f344539d).p(new Runnable() { // from class: gd.a$$a
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String[] strArr;
                    t8 t8Var2 = t8Var;
                    int i17 = i16;
                    a aVar = this.f237469d;
                    aVar.getClass();
                    String str = strOptString;
                    m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont start, in iothread [%s]", str);
                    try {
                        File file = new File(str);
                        if (!a.C(file)) {
                            String str2 = TextUtils.isEmpty(null) ? "fail:Path permission denied" : null;
                            String str3 = str2 == null ? "" : str2;
                            String str4 = z.f182616a;
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("errno", 1300014);
                            } catch (Exception e16) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                            }
                            t8Var2.a(i17, aVar.u(str3, jSONObject2));
                            return;
                        }
                        if (file.isDirectory()) {
                            m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isDirectory [%s]", str);
                            File[] fileArrListFiles = file.listFiles();
                            HashMap map = new HashMap();
                            if (fileArrListFiles == null) {
                                strArr = new String[0];
                            } else {
                                strArr = new String[fileArrListFiles.length];
                                for (int i18 = 0; i18 < fileArrListFiles.length; i18++) {
                                    strArr[i18] = fileArrListFiles[i18].toString();
                                }
                            }
                            map.put("data", strArr);
                            Object[] objArr = new Object[2];
                            objArr[0] = str;
                            objArr[1] = Integer.valueOf(fileArrListFiles == null ? -1 : fileArrListFiles.length);
                            m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isDirectory [%s] [%d]", objArr);
                            String str5 = z.f182616a;
                            map.put("errno", 0);
                            t8Var2.a(i17, aVar.t("ok", map));
                            return;
                        }
                        try {
                            if (!file.isFile()) {
                                String str6 = TextUtils.isEmpty(null) ? "fail:load resource file fail" : null;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                String str7 = z.f182616a;
                                JSONObject jSONObject3 = new JSONObject();
                                try {
                                    jSONObject3.put("errno", 1107012);
                                } catch (Exception e17) {
                                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                                }
                                t8Var2.a(i17, aVar.u(str6, jSONObject3));
                                return;
                            }
                            m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isFile [%s]", str);
                            HashMap map2 = new HashMap();
                            try {
                                byte[] bArrB = zc1.h.b(new FileInputStream(file));
                                ByteBuffer byteBufferWrap = bArrB != null ? ByteBuffer.wrap(bArrB) : null;
                                map2.put("data", byteBufferWrap);
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = str;
                                objArr2[1] = Integer.valueOf(byteBufferWrap == null ? -1 : byteBufferWrap.limit());
                                m2.j("MicroMsg.JsApiGetWxCommFont", "getWxCommFont isFile [%s] length = [%d]", objArr2);
                                t8Var2.a(i17, aVar.w(t8Var2, f51.f.f225946a, map2));
                                return;
                            } catch (FileNotFoundException e18) {
                                m2.n("MicroMsg.JsApiGetWxCommFont", e18, "file not found %s", str);
                                String str8 = TextUtils.isEmpty(null) ? "fail:target file not exists" : null;
                                String str9 = str8 == null ? "" : str8;
                                String str10 = z.f182616a;
                                JSONObject jSONObject4 = new JSONObject();
                                try {
                                    jSONObject4.put("errno", 1103002);
                                } catch (Exception e19) {
                                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                                }
                                t8Var2.a(i17, aVar.u(str9, jSONObject4));
                                return;
                            }
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        str = null;
                    }
                    str = null;
                    String str11 = TextUtils.isEmpty(str) ? "fail:internal error" : str;
                    String str12 = str11 != null ? str11 : "";
                    String str13 = z.f182616a;
                    JSONObject jSONObject5 = new JSONObject();
                    try {
                        jSONObject5.put("errno", 4);
                    } catch (Exception e26) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
                    }
                    t8Var2.a(i17, aVar.u(str12, jSONObject5));
                }
            });
            return;
        }
        String str = TextUtils.isEmpty(null) ? "fail:invalid request parameter" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 1001);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str, jSONObject2));
    }
}
