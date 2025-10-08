package j42;

import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.model.internal.FinderEmptyLoader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class z {
    public static void a(Intent intent, int i16, String enterExtraInfo, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            enterExtraInfo = "";
        }
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(enterExtraInfo, "enterExtraInfo");
        if (i16 <= 0) {
            i16 = intent.getIntExtra("report_scene", 0);
        }
        if (x8.K0(enterExtraInfo) && (enterExtraInfo = intent.getStringExtra("key_extra_info")) == null) {
            enterExtraInfo = "";
        }
        String stringExtra = intent.getStringExtra("CLIENT_KV_REPORTINFO");
        String str = stringExtra != null ? stringExtra : "";
        String stringExtra2 = intent.getStringExtra("KEY_SEARCH_WRORD");
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = str.length() > 0 ? new JSONObject(str) : new JSONObject();
            if (stringExtra2 != null) {
                jSONObject2.put("search_word", stringExtra2);
            }
            if (i16 > 0) {
                if (i16 == 1) {
                    jSONObject2.put("from_user", intent.getStringExtra("from_user"));
                    jSONObject2.put("wx_chat_id", intent.getStringExtra("key_from_user_name"));
                } else if (i16 == 2) {
                    jSONObject2.put("from_user", intent.getStringExtra("from_user"));
                    jSONObject2.put("roomid", intent.getStringExtra("key_to_user_name"));
                    jSONObject2.put("wx_chat_id", intent.getStringExtra("key_from_user_name"));
                } else if (i16 == 3) {
                    jSONObject2.put("from_user", intent.getStringExtra("from_user"));
                } else if (i16 == 11) {
                    JSONObject jSONObject3 = new JSONObject(enterExtraInfo);
                    jSONObject2.put("bizuin", jSONObject3.optString("bizuin"));
                    jSONObject2.put("url", jSONObject3.optString("url"));
                } else if (i16 == 2000) {
                    jSONObject2.put("export_url", intent.getStringExtra("KEY_SCAN_EXPORT_URL"));
                    jSONObject2.put("scan_type", String.valueOf(intent.getIntExtra("KEY_SCAN_TYPE", 0)));
                }
            }
            try {
                jSONObject2.put("mini_prog_id", new JSONObject(enterExtraInfo).optJSONObject("weapp_info").optString("appid"));
            } catch (Exception unused) {
                m2.j("FinderExt", "[addClientReportBuffInfo], mini_prog_id null", null);
            }
            jSONObject.put("clientReportInfo", jSONObject2);
            intent.putExtra("key_common_extra_info", jSONObject.toString());
        } catch (Exception e16) {
            m2.n("FinderExt", e16, "addClientReportBuffInfo", new Object[0]);
        }
    }

    public static final void b(Intent intent, int i16, List feedList, com.tencent.mm.protobuf.g gVar, com.tencent.mm.plugin.finder.feed.model.d dVar) {
        kotlin.jvm.internal.o.g(intent, "<this>");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        FinderEmptyLoader finderEmptyLoader = new FinderEmptyLoader();
        finderEmptyLoader.getDataList().addAll(feedList);
        finderEmptyLoader.setLastBuffer(gVar);
        finderEmptyLoader.saveCache(intent, i16, dVar);
    }
}
