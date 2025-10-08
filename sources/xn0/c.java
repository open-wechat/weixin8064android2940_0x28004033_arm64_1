package xn0;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.webkit.ValueCallback;
import com.tencent.mm.R;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.uf;
import com.tencent.mm.xwebutil.i;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gl.d4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class c extends b {
    public static String a(Activity activity, String str, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, String str2, boolean z27) throws JSONException {
        Context context = a3.f181960a;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pkgName", context.getPackageName());
            if (z26) {
                jSONObject.put("className", "com.tencent.mm.ui.tools.MiniQbCallBackMMUI");
            } else {
                jSONObject.put("className", "com.tencent.mm.ui.tools.MiniQbCallBackUI");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "miniqb");
            jSONObject2.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str);
            jSONObject2.put("processName", z.f51272c);
            jSONObject2.put("appid", str2);
            jSONObject.put("thirdCtx", jSONObject2);
            jSONObject.put("darkMode", oj.C() ? 1 : 0);
            ArrayList arrayList = new ArrayList();
            String str3 = "1";
            if (z19) {
                JSONObject jSONObjectC = c(8, R.drawable.c5y, context.getString(R.string.cfd), true, 1);
                if (z17) {
                    jSONObjectC.put("from", "multitask");
                } else {
                    jSONObjectC.put("from", "");
                }
                if (!z16) {
                    str3 = "0";
                }
                jSONObjectC.put("hasCurrentMultiTask", str3);
                jSONObjectC.put("multiTaskId", z2.a(String.format("%s", str)));
                JSONObject jSONObjectC2 = c(4, R.drawable.c1q, context.getString(R.string.c60), true, 2);
                JSONObject jSONObjectC3 = c(5, R.drawable.icon_file_handoff, context.getString(R.string.cff), z18, 3);
                arrayList.add(jSONObjectC2);
                arrayList.add(jSONObjectC3);
                if (z27) {
                    arrayList.add(c(7, R.drawable.bvj, context.getString(R.string.o1), true, 4));
                }
                if (oj.y() || uf.d(activity.getTaskId())) {
                    arrayList.add(c(11, R.drawable.c74, context.getString(R.string.jjg), !oj.z(activity.getTaskId()), 5));
                    arrayList.add(c(12, R.drawable.c73, context.getString(R.string.b9c), oj.z(activity.getTaskId()), 5));
                }
            } else {
                JSONObject jSONObjectB = b(8, R.drawable.c5y, context.getString(R.string.cfd));
                if (z17) {
                    jSONObjectB.put("from", "multitask");
                } else {
                    jSONObjectB.put("from", "");
                }
                if (!z16) {
                    str3 = "0";
                }
                jSONObjectB.put("hasCurrentMultiTask", str3);
                jSONObjectB.put("multiTaskId", z2.a(String.format("%s", str)));
                arrayList.add(b(4, R.drawable.c1q, context.getString(R.string.c60)));
                if (z27) {
                    arrayList.add(b(7, R.drawable.bvj, context.getString(R.string.o1)));
                }
                if (oj.y() || uf.d(activity.getTaskId())) {
                    if (oj.z(activity.getTaskId())) {
                        arrayList.add(b(12, R.drawable.c73, context.getString(R.string.b9c)));
                    } else {
                        arrayList.add(b(11, R.drawable.c74, context.getString(R.string.jjg)));
                    }
                }
            }
            jSONObject.put("menuItems", new JSONArray((Collection) arrayList));
            return jSONObject.toString();
        } catch (Exception e16) {
            m2.e("MicroMsg.FilesFloatBall.MiniReaderLogic", "getMenuInfo() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            return "";
        }
    }

    public static JSONObject b(int i16, int i17, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(d4.COL_ID, i16);
            jSONObject.put("iconResId", i17);
            jSONObject.put(MimeTypes.BASE_TYPE_TEXT, str);
        } catch (Exception e16) {
            m2.e("MicroMsg.FilesFloatBall.MiniReaderLogic", "getMenuInfo() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        return jSONObject;
    }

    public static JSONObject c(int i16, int i17, String str, boolean z16, int i18) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(d4.COL_ID, i16);
            jSONObject.put("iconResId", i17);
            jSONObject.put(MimeTypes.BASE_TYPE_TEXT, str);
            jSONObject.put("isShow", z16);
            jSONObject.put("idx", i18);
        } catch (Exception e16) {
            m2.e("MicroMsg.FilesFloatBall.MiniReaderLogic", "getMenuInfo() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        return jSONObject;
    }

    public static void d(boolean z16, boolean z17, boolean z18, boolean z19, Activity activity, String str, String str2, String str3, String str4, int i16, ValueCallback valueCallback, ValueCallback valueCallback2, int i17, boolean z26) throws Resources.NotFoundException {
        e(z16, z17, z18, z19, activity, str, str2, str3, str4, i16, valueCallback, valueCallback2, false, "", i17, true, z26);
    }

    public static void e(boolean z16, boolean z17, boolean z18, boolean z19, Activity activity, String str, String str2, String str3, String str4, int i16, ValueCallback valueCallback, ValueCallback valueCallback2, boolean z26, String str5, int i17, boolean z27, boolean z28) throws Resources.NotFoundException {
        HashMap map = new HashMap();
        map.put("menuData", a(activity, str, z16, z17, z19, z18, z26, str5, z28));
        if (z19) {
            byte b16 = (byte) 1;
            boolean z29 = x8.f182599a;
            if (i17 == 9) {
                b16 = (byte) (b16 | 2);
            }
            map.put("param_flag", ((int) b16) + "");
        }
        map.put("extra_param_open_file_scene", String.valueOf(i16));
        i.d(activity, str, str2, str3, str4, true, map, valueCallback, valueCallback2, z27);
    }

    public static void f(boolean z16, boolean z17, boolean z18, Activity activity, String str, String str2, String str3, String str4, int i16, ValueCallback valueCallback, ValueCallback valueCallback2, boolean z19, String str5, boolean z26, boolean z27) {
        HashMap map = new HashMap();
        map.put("menuData", a(activity, str, z16, z17, z18, false, z19, str5, z27));
        map.put("query_param", "feature_wx_float_window");
        map.put("extra_param_open_file_scene", String.valueOf(i16));
        i.d(activity, str, str2, str3, str4, false, map, valueCallback, valueCallback2, z26);
    }

    public static void g(boolean z16, boolean z17, boolean z18, Activity activity, String str, String str2, String str3, String str4, int i16, ValueCallback valueCallback, ValueCallback valueCallback2, boolean z19, String str5, boolean z26) {
        HashMap map = new HashMap();
        map.put("menuData", a(activity, str, z16, z17, z18, true, z19, str5, z26));
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            boolean z27 = true;
            jSONObject.put(d4.COL_ID, 1);
            if (z16) {
                z27 = false;
            }
            jSONObject.put("isShow", z27);
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(d4.COL_ID, 2);
            jSONObject2.put("isShow", z16);
            jSONArray.put(jSONObject2);
            map.put("update_menu_param", jSONArray.toString());
        } catch (Exception e16) {
            m2.e("MicroMsg.FilesFloatBall.MiniReaderLogic", "updateMenu() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        map.put("extra_param_open_file_scene", String.valueOf(i16));
        i.d(activity, str, str2, str3, str4, true, map, valueCallback, valueCallback2, true);
    }
}
