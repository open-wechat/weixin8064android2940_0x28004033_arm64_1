package d32;

import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.m2;

/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f207764a = new h();

    public final String a(g gVar) throws JSONException {
        String string;
        long longExtra = gVar.f101159d.getIntent().getLongExtra("finder_from_feed_id", 0L);
        Long lValueOf = Long.valueOf(longExtra);
        if (!(lValueOf.longValue() != 0)) {
            lValueOf = null;
        }
        string = "";
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            string = "".length() > 0 ? "" : null;
            JSONObject jSONObject = string != null ? new JSONObject(string) : new JSONObject("{}");
            jSONObject.put("from_feed_id", ah0.v.t(jLongValue));
            string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        MMActivity mMActivity = gVar.f101159d;
        Integer numValueOf = Integer.valueOf(mMActivity.getIntent().getIntExtra("finder_from_feed_type", 0));
        if (!(numValueOf.intValue() != 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (!(string.length() > 0)) {
                string = null;
            }
            JSONObject jSONObject2 = string != null ? new JSONObject(string) : new JSONObject("{}");
            jSONObject2.put("head_enter_type", String.valueOf(iIntValue));
            string = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        Integer numValueOf2 = Integer.valueOf(mMActivity.getIntent().getIntExtra("key_from_comment_scene", 0));
        if (!(numValueOf2.intValue() != 0)) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            int iIntValue2 = numValueOf2.intValue();
            if (!(string.length() > 0)) {
                string = null;
            }
            JSONObject jSONObject3 = string != null ? new JSONObject(string) : new JSONObject("{}");
            jSONObject3.put("from_comment_scene", String.valueOf(iIntValue2));
            jSONObject3.put("ref_commentscene", String.valueOf(iIntValue2));
            string = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        }
        String strA = m2.f355463f.a().a(longExtra);
        if (!(strA.length() > 0)) {
            strA = null;
        }
        if (strA == null) {
            return string;
        }
        String str = string.length() > 0 ? string : null;
        JSONObject jSONObject4 = str != null ? new JSONObject(str) : new JSONObject("{}");
        jSONObject4.put("feed_ad_report_info", strA);
        String string2 = jSONObject4.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }
}
