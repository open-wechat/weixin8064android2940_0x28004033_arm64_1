package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class c3 {

    /* renamed from: i, reason: collision with root package name */
    public static final b3 f313568i = new b3(null);

    /* renamed from: a, reason: collision with root package name */
    public final int f313569a;

    /* renamed from: b, reason: collision with root package name */
    public final int f313570b;

    /* renamed from: c, reason: collision with root package name */
    public final String f313571c;

    /* renamed from: d, reason: collision with root package name */
    public final int f313572d;

    /* renamed from: e, reason: collision with root package name */
    public final int f313573e;

    /* renamed from: f, reason: collision with root package name */
    public final String f313574f;

    /* renamed from: g, reason: collision with root package name */
    public final String f313575g;

    /* renamed from: h, reason: collision with root package name */
    public final String f313576h;

    public c3(int i16, int i17, String aId, int i18, int i19, String snsId, String traceId, String tid) {
        kotlin.jvm.internal.o.g(aId, "aId");
        kotlin.jvm.internal.o.g(snsId, "snsId");
        kotlin.jvm.internal.o.g(traceId, "traceId");
        kotlin.jvm.internal.o.g(tid, "tid");
        this.f313569a = i16;
        this.f313570b = i17;
        this.f313571c = aId;
        this.f313572d = i18;
        this.f313573e = i19;
        this.f313574f = snsId;
        this.f313575g = traceId;
        this.f313576h = tid;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("toJSON", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper$AdRecord");
        try {
            jSONObject = new JSONObject();
            jSONObject.putOpt("adPosAbs", Integer.valueOf(this.f313569a));
            jSONObject.putOpt("adPosRelative", Integer.valueOf(this.f313570b));
            jSONObject.putOpt("aid", this.f313571c);
            jSONObject.putOpt("createTime", Integer.valueOf(this.f313572d));
            jSONObject.putOpt("exposeCnt", Integer.valueOf(this.f313573e));
            jSONObject.putOpt("snsId", this.f313574f);
            jSONObject.putOpt("traceId", this.f313575g);
            jSONObject.putOpt("tid", this.f313576h);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsAd.AdLocalRecordHelper", "there is exception when create json object when generate ad record json", null);
            jSONObject = null;
        }
        SnsMethodCalculate.markEndTimeMs("toJSON", "com.tencent.mm.plugin.sns.ad.helper.AdLocalRecordHelper$AdRecord");
        return jSONObject;
    }
}
