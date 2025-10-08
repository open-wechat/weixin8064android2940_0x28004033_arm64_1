package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a3 {

    /* renamed from: a, reason: collision with root package name */
    public final int f313541a;

    /* renamed from: b, reason: collision with root package name */
    public final List f313542b;

    public a3(int i16, List records, int i17, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        records = (i18 & 2) != 0 ? ph5.p0.f327427d : records;
        kotlin.jvm.internal.o.g(records, "records");
        this.f313541a = i16;
        this.f313542b = records;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("toJSON", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper$AdLocalRecordConfig");
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f313542b.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA = ((c3) it.next()).a();
                if (jSONObjectA != null) {
                    jSONArray.put(jSONObjectA);
                }
            }
            jSONObject = new JSONObject();
            jSONObject.putOpt("records", jSONArray);
            jSONObject.putOpt("timeConfig", String.valueOf(this.f313541a));
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLocalRecordHelper", "there is exception when create json object when generate ad record json array", null);
            jSONObject = null;
        }
        SnsMethodCalculate.markEndTimeMs("toJSON", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper$AdLocalRecordConfig");
        return jSONObject;
    }
}
