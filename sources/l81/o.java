package l81;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o {

    /* renamed from: c */
    public static final n f296588c = new n(null);

    /* renamed from: a */
    public final String f296589a;

    /* renamed from: b */
    public final long f296590b;

    public o(String name, long j16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f296589a = name;
        this.f296590b = j16;
    }

    public JSONObject a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f296589a);
            jSONObject.put("lastModified", this.f296590b);
            return jSONObject;
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.AppBrandResCacheChecker", "FileMetaData#toJson, fail since " + e16, null);
            return null;
        }
    }
}
