package vh4;

import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gj4.y2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

/* loaded from: classes.dex */
public final class h extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h f381844d = new h();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        String string;
        String string2;
        String string3;
        String str;
        int i16;
        int i17;
        int i18;
        String str2;
        int i19;
        int i26;
        String string4;
        String str3;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Map map = msg.f247333a;
        String strE = o1.e(map, "appID");
        kotlin.jvm.internal.o.f(strE, "getSaveString(...)");
        String strE2 = o1.e(map, "schemeUrl");
        kotlin.jvm.internal.o.f(strE2, "getSaveString(...)");
        String strE3 = o1.e(map, "parameter");
        kotlin.jvm.internal.o.f(strE3, "getSaveString(...)");
        String strE4 = o1.e(map, AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        kotlin.jvm.internal.o.f(strE4, "getSaveString(...)");
        String strE5 = o1.e(map, "sourceInfo");
        kotlin.jvm.internal.o.f(strE5, "getSaveString(...)");
        String strE6 = o1.e(map, "bizInfo");
        kotlin.jvm.internal.o.f(strE6, "getSaveString(...)");
        String strE7 = o1.e(map, "signature");
        kotlin.jvm.internal.o.f(strE7, "getSaveString(...)");
        String strE8 = o1.e(map, "extInfo");
        kotlin.jvm.internal.o.f(strE8, "getSaveString(...)");
        int iD = o1.d(map, "showType", 0);
        m2.j("MicroMsg.WebSearch.LocalLaunchApplication", "doLocalLaunchApplication, appid: %s, scheme: %s, extinfo: [%s], parameter: %s, pkg: %s, signature: %s, sourceInfo: %s, bizInfo: %s, showType: %d", strE, strE2, strE8, strE3, strE4, strE7, strE5, strE6, Integer.valueOf(iD));
        Bundle bundleF1 = null;
        if (x8.K0(strE) && x8.K0(strE2) && x8.K0(strE4)) {
            m2.e("MicroMsg.WebSearch.LocalLaunchApplication", "appid, pkg and scheme is null or nil", null);
            env.f247399d.c(msg.f247558c, "localLaunchApplication:fail, appid, pkg and scheme is null or nil", null);
            return true;
        }
        Object obj = msg.f247333a.get("__jsapi_fw_ext_info");
        String string5 = obj instanceof Bundle ? ((Bundle) obj).getString("__jsapi_fw_ext_info_key_current_url") : null;
        Bundle bundle = new Bundle();
        if (!x8.K0(string5)) {
            try {
                bundle.putString("current_page_url", URLEncoder.encode(string5, rv.f32703b));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        bundle.putString("current_page_appid", null);
        bundle.putString("current_page_biz_info", strE6);
        bundle.putString("current_page_source_info", strE5);
        try {
            v0 v0Var = env.f247398c;
            if (v0Var != null && v0Var != null) {
                bundleF1 = v0Var.f1(TXLiveConstants.PUSH_EVT_ROOM_USERLIST, null);
            }
        } catch (RemoteException e16) {
            m2.e("MicroMsg.WebSearch.LocalLaunchApplication", "invokeAsResult error.%s", e16);
        }
        if (bundleF1 != null) {
            int i27 = bundleF1.getInt("key_get_a8key_req_params_req_id");
            string4 = bundleF1.getString("key_get_a8key_req_params_username");
            string = bundleF1.getString("key_get_a8key_req_params_msg_username");
            string2 = bundleF1.getString("key_get_a8key_req_params_msg_id");
            String string6 = bundleF1.getString("key_get_a8key_req_params_biz_info");
            string3 = bundleF1.getString("key_get_a8key_req_params_source_info");
            int i28 = bundleF1.getInt("key_get_a8key_req_params_msg_type");
            int i29 = bundleF1.getInt("key_get_a8key_req_params_app_msg_type");
            int i36 = bundleF1.getInt("key_get_a8key_req_params_ctrl_mode");
            int i37 = bundleF1.getInt("key_get_a8key_req_params_scene");
            i17 = i29;
            i16 = i36;
            i18 = i37;
            i19 = i28;
            str = string6;
            str2 = strE3;
            i26 = i27;
        } else {
            string = "";
            string2 = string;
            string3 = string2;
            str = string3;
            i16 = 0;
            i17 = 0;
            i18 = 0;
            str2 = strE3;
            i19 = 0;
            i26 = 0;
            string4 = str;
        }
        if (x8.K0(str)) {
            str3 = strE;
        } else {
            str3 = strE;
            bundle.putString("current_page_biz_info", str);
        }
        if (!x8.K0(string3)) {
            bundle.putString("current_page_source_info", string3);
        }
        bundle.putInt("current_page_secCtrlMode", i16);
        bundle.putString("current_page_fromUsername", string4);
        bundle.putString("current_page_msgUsername", string);
        bundle.putInt("current_page_requestId", i26);
        bundle.putInt("current_page_msgType", i19);
        bundle.putInt("current_page_appMsgType", i17);
        bundle.putInt("current_page_a8keyScene", i18);
        bundle.putString("current_page_msgId", string2);
        bundle.putBoolean("current_page_ad_onlineReport", true);
        iv4.a.a(new g(strE2, env, iD, bundle, strE4, strE7, str2, msg, strE8, str3));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "localLaunchApplication";
    }
}
