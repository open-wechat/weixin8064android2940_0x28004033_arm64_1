package b54;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import j11.p0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes9.dex */
public final class d0 implements p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y44.e f12690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f12691f;

    public d0(String str, y44.e eVar, String str2) {
        this.f12689d = str;
        this.f12690e = eVar;
        this.f12691f = str2;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f12689d;
        if (str == null) {
            str = "";
        }
        jSONObject.put("enc_username", str);
        y44.e eVar = this.f12690e;
        if (eVar != null) {
            jSONObject.put("session_id", eVar.field_session_id);
            jSONObject.put("hash_username", eVar.field_hash_username);
            jSONObject.put("tag", eVar.field_tag);
            jSONObject.put("source_id", eVar.field_source_id);
            jSONObject.put("plain", eVar.field_plain);
            jSONObject.put("status_id", eVar.field_status_id);
            jSONObject.put("modify_count", eVar.field_modify_count);
            jSONObject.put("card_key", eVar.field_card_key);
        }
        String str2 = this.f12691f;
        if (!(str2 == null || n0.K(str2))) {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str2);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
