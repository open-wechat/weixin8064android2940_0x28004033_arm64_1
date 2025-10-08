package wu4;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f417546a;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.storage.y2 r14, java.util.Queue r15) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wu4.l.a(com.tencent.mm.storage.y2, java.util.Queue):void");
    }

    public static List b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            LinkedList linkedList = new LinkedList();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                linkedList.add(new a(jSONObjectOptJSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME), Long.valueOf(jSONObjectOptJSONObject.optLong("time"))));
            }
            return linkedList;
        } catch (Throwable th6) {
            boolean z16 = x8.f182599a;
            m2.e("RecentForwardStorage", "optListFromJSONStr err! %s", c4.c(th6));
            return null;
        }
    }
}
