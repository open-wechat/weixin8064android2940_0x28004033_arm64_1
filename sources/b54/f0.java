package b54;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import j11.p0;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes.dex */
public final class f0 implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f12693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12694e;

    public f0(List list, String str) {
        this.f12693d = list;
        this.f12694e = str;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        boolean z16 = true;
        List list = this.f12693d;
        if (list != null && (!list.isEmpty())) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put("enc_usernames", jSONArray);
        }
        jSONObject.put("isprerender", true);
        String str = this.f12694e;
        if (str != null && !n0.K(str)) {
            z16 = false;
        }
        if (!z16) {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
