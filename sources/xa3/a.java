package xa3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String folder) {
        kotlin.jvm.internal.o.g(folder, "folder");
        try {
            JSONArray jSONArray = new JSONArray(w6.N(new r6(new r6(z7.a(folder)), "config.conf").o()));
            int length = jSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(d4.COL_ID);
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    String str = folder + '/' + strOptString + ".pag";
                    if (!w6.k(str)) {
                        str = null;
                    }
                    String str2 = "";
                    String str3 = str == null ? "" : str;
                    String str4 = folder + '/' + strOptString + ".wxam";
                    String str5 = w6.k(str4) ? str4 : null;
                    if (str5 != null) {
                        str2 = str5;
                    }
                    boolean z16 = jSONObjectOptJSONObject.optInt("is_show_in_panel", 0) == 1;
                    if (strOptString != null && jSONObjectOptJSONObject2 != null) {
                        b.f421869e.getClass();
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Mv.DefaultPagInfo", e16, "fillPagInfoList", new Object[0]);
        }
    }
}
