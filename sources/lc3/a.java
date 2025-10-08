package lc3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import iw1.c0;
import iw1.e0;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import oy1.e;

/* loaded from: classes9.dex */
public final class a {
    public a(i iVar) {
    }

    public final String a() throws JSONException {
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        if (b(context)) {
            return "";
        }
        String strFa = ((e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_voice_input_wetype_guide_config, "{}", true);
        if (x8.K0(strFa) || x8.D0("{}", strFa)) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(strFa).getJSONObject(MimeTypes.BASE_TYPE_TEXT);
            o.f(jSONObject, "getJSONObject(...)");
            String str = "simplified_chinese";
            if (!k2.l()) {
                if (k2.m()) {
                    str = "traditional_chinese";
                } else if (!k2.j()) {
                    str = "english";
                }
            }
            String string = jSONObject.getString(str);
            o.f(string, "getString(...)");
            return !x8.K0(string) ? string : "";
        } catch (Exception unused) {
            m2.e("MicroMsg.NewTips.NewTipsIdVoiceInputWetypeFilter", "getVoiceToTextAfterSendText, fail, reason:${e.message}", null);
            return "";
        }
    }

    public final boolean b(Context context) {
        o.g(context, "context");
        PackageManager packageManager = context.getPackageManager();
        o.f(packageManager, "getPackageManager(...)");
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage("com.tencent.wetype");
        return packageManager.resolveActivity(intent, 0) != null;
    }

    public final boolean c() {
        List<InputMethodInfo> enabledInputMethodList;
        Object systemService = a3.f181960a.getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null || (enabledInputMethodList = inputMethodManager.getEnabledInputMethodList()) == null) {
            return false;
        }
        for (InputMethodInfo inputMethodInfo : enabledInputMethodList) {
            if (o.b(inputMethodInfo.getId(), "com.tencent.wetype/.plugin.hld.WxHldService") || o.b(inputMethodInfo.getId(), "com.tencent.wetype/com.tencent.wetype.plugin.hld.WxHldService")) {
                return true;
            }
        }
        return false;
    }
}
