package vh4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.drama.timeline.FinderNativeDramaTimelineUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import gj4.y2;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes.dex */
public final class l extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f381857d = new l();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("OpenFinderNativeDramaFeedJSApi", "openFinderNativeDramaFeed", null);
        String str = (String) msg.f247333a.get("dramaInfo");
        String str2 = (String) msg.f247333a.get("episodeID");
        if (str2 == null) {
            str2 = "";
        }
        Object obj = msg.f247333a.get("popDetail");
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 == null) {
            str3 = "false";
        }
        boolean z16 = Boolean.parseBoolean(str3);
        String str4 = (String) msg.f247333a.get("reportExtraInfo");
        Object obj2 = msg.f247333a.get("isInsideFinder");
        String str5 = obj2 instanceof String ? (String) obj2 : null;
        boolean z17 = Boolean.parseBoolean(str5 != null ? str5 : "false");
        if (str == null) {
            str = "";
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString(d4.COL_ID);
        String strOptString2 = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        Object obj3 = msg.f247333a.get("entryCardType");
        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Object obj4 = msg.f247333a.get("commentScene");
        Integer num2 = obj4 instanceof Integer ? (Integer) obj4 : null;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Intent intent = new Intent();
        intent.putExtra("key_extra_info", str4);
        String strEd = z17 ? ((w6) ((f5) n0.c(f5.class))).Ed() : null;
        if (strEd == null || strEd.length() == 0) {
            ((w6) ((f5) n0.c(f5.class))).Zb(strEd, intent);
        } else {
            f5 f5Var = (f5) n0.c(f5.class);
            if (iIntValue2 == 0) {
                iIntValue2 = 6;
            }
            if (iIntValue == 0) {
                iIntValue = 2;
            }
            ((w6) f5Var).Rb(iIntValue2, iIntValue, 356, intent);
        }
        intent.putExtra("KEY_JSAPI_SOURCE_TYPE", 2);
        ((f5) n0.c(f5.class)).getClass();
        Context contextB = a3.f181960a;
        kotlin.jvm.internal.o.f(contextB, "getContext(...)");
        kotlin.jvm.internal.o.d(strOptString);
        if (!(contextB instanceof Activity)) {
            contextB = w1.f97146a.b();
        }
        intent.setClass(contextB, FinderNativeDramaTimelineUI.class);
        intent.putExtra("native_drama_export_id", strOptString);
        intent.putExtra("native_drama_export_object_id", str2);
        intent.putExtra("native_drama_title", strOptString2);
        intent.putExtra("native_drama_open_drawer", z16);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        Context context = contextB;
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderNativeDramaTimelineUIFromJsApi", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextB.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/api/FinderRouterApi", "enterFinderNativeDramaTimelineUIFromJsApi", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "openFinderNativeDramaFeed";
    }
}
