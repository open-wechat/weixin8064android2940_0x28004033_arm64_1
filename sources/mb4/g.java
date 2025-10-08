package mb4;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class g extends f {

    /* renamed from: g, reason: collision with root package name */
    public int f303776g;

    /* renamed from: h, reason: collision with root package name */
    public int f303777h;

    /* renamed from: q, reason: collision with root package name */
    public long f303786q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f303787r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f303789t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f303790u;

    /* renamed from: d, reason: collision with root package name */
    public float f303773d = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    public int f303774e = 1;

    /* renamed from: f, reason: collision with root package name */
    public float f303775f = 1.0f;

    /* renamed from: i, reason: collision with root package name */
    public String f303778i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f303779j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f303780k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f303781l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f303782m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f303783n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f303784o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f303785p = "";

    /* renamed from: s, reason: collision with root package name */
    public String f303788s = "";

    @Override // mb4.f, ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        float f16 = this.f303775f;
        if (!(f16 == 1.0f)) {
            jSONObjectB.put("playRate", Float.valueOf(f16));
        }
        jSONObjectB.put("duration", this.f303786q);
        jSONObjectB.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, Float.valueOf(this.f303773d));
        jSONObjectB.put(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, this.f303774e);
        jSONObjectB.put("audioSampleRate", this.f303776g);
        jSONObjectB.put("audioBitrate", this.f303777h);
        jSONObjectB.put("videoMime", this.f303778i);
        jSONObjectB.put("audioMime", this.f303779j);
        jSONObjectB.put("useHdrTransfer", this.f303787r);
        jSONObjectB.put("audioType", this.f303780k);
        jSONObjectB.put("videoType", this.f303781l);
        jSONObjectB.put("videoCodeCTAG", this.f303782m);
        jSONObjectB.put("audioCodeCTAG", this.f303783n);
        jSONObjectB.put("hasAudioTrack", this.f303789t);
        jSONObjectB.put("hasVideoTrack", this.f303790u);
        jSONObjectB.put("videoCodeCName", this.f303784o);
        jSONObjectB.put("audioCodeCName", this.f303785p);
        if (!o.b(this.f303788s, "")) {
            jSONObjectB.put("maxAlignment", this.f303788s);
        }
        return jSONObjectB;
    }
}
