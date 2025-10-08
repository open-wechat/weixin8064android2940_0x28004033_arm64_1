package i31;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;
import p31.n0;
import p31.q0;
import p31.t0;

/* loaded from: classes6.dex */
public class e implements t0 {

    /* renamed from: a */
    public final /* synthetic */ c0 f266542a;

    /* renamed from: b */
    public final /* synthetic */ int f266543b;

    /* renamed from: c */
    public final /* synthetic */ c f266544c;

    /* renamed from: d */
    public final /* synthetic */ String f266545d;

    /* renamed from: e */
    public final /* synthetic */ JSONArray f266546e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f266547f;

    /* renamed from: g */
    public final /* synthetic */ f f266548g;

    public e(f fVar, c0 c0Var, int i16, c cVar, String str, JSONArray jSONArray, JSONObject jSONObject) {
        this.f266548g = fVar;
        this.f266542a = c0Var;
        this.f266543b = i16;
        this.f266544c = cVar;
        this.f266545d = str;
        this.f266546e = jSONArray;
        this.f266547f = jSONObject;
    }

    @Override // p31.t0
    public void a(int i16, int i17, String str, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            if (i17 != 0 || jSONObject == null) {
                this.f266548g.F(this.f266542a, this.f266543b, i16, i17, str);
                return;
            }
            f fVar = this.f266548g;
            c0 c0Var = this.f266542a;
            fVar.getClass();
            q0 q0VarB = q0.b(c0Var.getAppId(), c0Var);
            Objects.requireNonNull(q0VarB);
            n0 n0Var = new n0(q0VarB);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("audio");
            if (jSONObjectOptJSONObject != null) {
                n0Var.f324029a = jSONObjectOptJSONObject.optInt(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, 0);
                n0Var.f324030b = jSONObjectOptJSONObject.optInt("samplerate", 0);
                n0Var.f324031c = jSONObjectOptJSONObject.optInt("channel", 0);
            }
            this.f266548g.G(this.f266542a, this.f266543b, this.f266544c, this.f266545d, this.f266546e, n0Var, this.f266547f);
        } catch (Exception e16) {
            this.f266548g.F(this.f266542a, this.f266543b, 1, -1, e16.getMessage());
        }
    }
}
