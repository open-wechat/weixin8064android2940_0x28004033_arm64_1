package mq2;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import v55.c1;
import v55.y;

/* loaded from: classes13.dex */
public abstract class a {
    public static Bundle a(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String string = itKeys.next().toString();
            Object objOpt = jSONObject.opt(string);
            if (objOpt instanceof Integer) {
                bundle.putInt(string, ((Integer) objOpt).intValue());
            } else if (objOpt instanceof String) {
                bundle.putString(string, (String) objOpt);
            } else if (objOpt instanceof Long) {
                bundle.putLong(string, ((Long) objOpt).longValue());
            }
        }
        return bundle;
    }

    public static String b(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString("err_tip", jSONObject.optString(StateEvent.Name.MESSAGE, jSONObject.optString("errormsg", jSONObject.optString("err_msg", str))));
        if (TextUtils.isEmpty(strOptString)) {
            lq2.c.k("msgVerify", str);
            return str;
        }
        lq2.c.k("msgVerify", strOptString);
        return strOptString;
    }

    public static String c(Context context, String str) {
        return context.getResources().getString(context.getResources().getIdentifier(str, "string", a3.f181961b));
    }

    public static boolean d(JSONObject jSONObject) {
        return jSONObject.optInt(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 0) == 271449101;
    }

    public static boolean e() {
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_face_restore_switch, false);
        m2.j("MicroMsg.FaceFlashUtils", "[isOpenFaceRestoreSwitch] %s", Boolean.valueOf(zNa));
        return zNa;
    }

    public static boolean f() {
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_face_check_cross_switch, false);
        boolean z16 = c1.f378898a.i(y.RepairerConfig_Pay_FaceCheckCross_Int, 0) == 1;
        m2.j("MicroMsg.FaceFlashUtils", "isOpenCrossSwitch: %s, %s", Boolean.valueOf(zNa), Boolean.valueOf(z16));
        if (z16) {
            return true;
        }
        return zNa;
    }

    public static boolean g(HashMap map, String str, int i16) {
        return map.containsKey(str) && ((Integer) map.get(str)).intValue() == i16;
    }

    public static void h(Context context, HashMap map) throws JSONException {
        try {
            if (map.containsKey(StateEvent.Name.MESSAGE)) {
                JSONObject jSONObject = new JSONObject(String.valueOf(map.get(StateEvent.Name.MESSAGE)));
                String string = jSONObject.getString("errormsg");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                jSONObject.put("errormsg", c(context, string));
                map.put(StateEvent.Name.MESSAGE, jSONObject.toString());
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceFlashUtils", e16, "replaceErrorMsg", new Object[0]);
        }
    }

    public static void i(HashMap map, String str) throws JSONException {
        try {
            if (map.containsKey(StateEvent.Name.MESSAGE)) {
                JSONObject jSONObject = new JSONObject(String.valueOf(map.get(StateEvent.Name.MESSAGE)));
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                jSONObject.put("err_msg", str);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceFlashUtils", e16, "setErrorMsg", new Object[0]);
        }
    }

    public static void j(TextView textView, String str) {
        textView.setText("");
        textView.setTextSize(0, is4.a.h(textView.getContext(), R.dimen.h3));
        textView.setText(str);
    }
}
