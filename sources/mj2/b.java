package mj2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.finder.profile.uic.bf;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import d05.z;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes2.dex */
public final class b {
    public b(i iVar) {
    }

    public final JSONObject a(Context context, FinderJumpInfo jumpInfo) {
        String str;
        String app_id;
        String path;
        String url;
        String necessary_params;
        JSONObject jSONObject;
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        int jumpinfo_type = jumpInfo.getJumpinfo_type();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("iconname", jumpInfo.getWording());
        jSONObject2.put("iconurl", b(context, jumpInfo));
        JSONObject jSONObject3 = new JSONObject();
        boolean z16 = true;
        str = "";
        if (jumpinfo_type == 1) {
            jSONObject2.put("icontype", 1);
            MiniAppInfo mini_app_info = jumpInfo.getMini_app_info();
            if (mini_app_info == null || (app_id = mini_app_info.getApp_id()) == null) {
                app_id = "";
            }
            jSONObject3.put("appid", app_id);
            MiniAppInfo mini_app_info2 = jumpInfo.getMini_app_info();
            if (mini_app_info2 != null && (path = mini_app_info2.getPath()) != null) {
                str = path;
            }
            jSONObject3.put(ConstantsKinda.INTENT_LITEAPP_PATH, str);
        } else if (jumpinfo_type == 2) {
            jSONObject2.put("icontype", 3);
            Html5Info html5_info = jumpInfo.getHtml5_info();
            if (html5_info != null && (url = html5_info.getUrl()) != null) {
                str = url;
            }
            jSONObject3.put("url", str);
        } else if (jumpinfo_type == 3) {
            NativeInfo native_info = jumpInfo.getNative_info();
            String string = null;
            Integer numValueOf = native_info != null ? Integer.valueOf(native_info.getNative_type()) : null;
            NativeInfo native_info2 = jumpInfo.getNative_info();
            if (native_info2 == null || (necessary_params = native_info2.getNecessary_params()) == null) {
                necessary_params = "";
            }
            try {
                jSONObject = new JSONObject(necessary_params);
            } catch (JSONException e16) {
                m2.e("ProfileMenuConvert", e16.getMessage(), null);
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (numValueOf != null && numValueOf.intValue() == 2) {
                jSONObject2.put("icontype", 2);
                try {
                    if (!jSONObject.has("cardId")) {
                        z16 = false;
                    }
                    if (z16) {
                        string = jSONObject.getString("cardId");
                    }
                } catch (Exception e17) {
                    m2.m("safeGetString", "", e17);
                }
                jSONObject3.put("cardId", string != null ? string : "");
            } else if (numValueOf != null && numValueOf.intValue() == 7) {
                jSONObject2.put("icontype", 4);
                try {
                    if (!jSONObject.has("kf_url")) {
                        z16 = false;
                    }
                    if (z16) {
                        string = jSONObject.getString("kf_url");
                    }
                } catch (Exception e18) {
                    m2.m("safeGetString", "", e18);
                }
                jSONObject3.put("kf_url", string != null ? string : "");
            }
        }
        String string2 = jSONObject3.toString();
        o.f(string2, "toString(...)");
        jSONObject2.put("utf_kv", i0.r(string2, ",", ";", false));
        return jSONObject2;
    }

    public final String b(Context context, FinderJumpInfo finderJumpInfo) {
        String icon_url;
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean z16 = ((bf) zVar.a((AppCompatActivity) context).a(bf.class)).f116641p;
        boolean zC = oj.C();
        if (z16) {
            icon_url = finderJumpInfo.getIcon_url_bg();
            if (icon_url == null) {
                return "";
            }
        } else if (zC) {
            icon_url = finderJumpInfo.getIcon_url_dark();
            if (icon_url == null) {
                return "";
            }
        } else {
            icon_url = finderJumpInfo.getIcon_url();
            if (icon_url == null) {
                return "";
            }
        }
        return icon_url;
    }
}
