package jf4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet.balance.model.lqt.b3;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public String f279724a;

    /* renamed from: b, reason: collision with root package name */
    public String f279725b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f279726c;

    /* renamed from: d, reason: collision with root package name */
    public l0 f279727d;

    /* renamed from: e, reason: collision with root package name */
    public String f279728e;

    public static m0 a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        m0 m0Var = new m0();
        m0Var.f279724a = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        m0Var.f279725b = jSONObject.optString("sub_title");
        m0Var.f279726c = jSONObject.optBoolean("is_lqt_user");
        m0Var.f279728e = jSONObject.optString("lqt_operate_id");
        b3.c(jSONObject.optString("lqt_trace_info"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("open_lqt_info");
        if (jSONObjectOptJSONObject != null) {
            l0 l0Var = new l0();
            m0Var.f279727d = l0Var;
            l0Var.f279716a = jSONObjectOptJSONObject.optString("open_info");
            m0Var.f279727d.f279717b = jSONObjectOptJSONObject.optString("open_url");
            m0Var.f279727d.f279718c = jSONObjectOptJSONObject.optInt("route_type");
            m0Var.f279727d.f279719d = jSONObjectOptJSONObject.optString("appname");
        }
        return m0Var;
    }
}
