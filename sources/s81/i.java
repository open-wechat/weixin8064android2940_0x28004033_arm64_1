package s81;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import q51.h1;
import r51.n1;
import r51.o1;
import r51.q2;
import r51.y2;

/* loaded from: classes11.dex */
public class i implements q2 {

    /* renamed from: b, reason: collision with root package name */
    public float f353760b;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f353763e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f353764f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y2 f353765g;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f353759a = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f353761c = new JSONObject();

    /* renamed from: d, reason: collision with root package name */
    public final h1 f353762d = new h1();

    public i(m mVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar, y2 y2Var) {
        this.f353763e = i16;
        this.f353764f = lVar;
        this.f353765g = y2Var;
    }

    @Override // r51.q2
    public void a(o1 o1Var, boolean z16) throws JSONException {
        JSONObject jSONObject = this.f353761c;
        if (this.f353759a.compareAndSet(false, true)) {
            try {
                jSONObject.remove("mapId");
                jSONObject.put("mapId", this.f353763e);
                jSONObject.remove("type");
                jSONObject.put("type", "begin");
                if (z16) {
                    jSONObject.put("causedBy", "gesture");
                } else {
                    jSONObject.put("causedBy", "update");
                }
                jSONObject.remove(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
                jSONObject.remove("skew");
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
            }
            String string = jSONObject.toString();
            h1 h1Var = this.f353762d;
            h1Var.f76779f = string;
            this.f353764f.j(h1Var, null);
            this.f353760b = o1Var.f342258a;
        }
    }

    @Override // r51.q2
    public void b(o1 o1Var, boolean z16) throws JSONException {
        y2 y2Var = this.f353765g;
        JSONObject jSONObject = this.f353761c;
        if (this.f353759a.compareAndSet(true, false)) {
            try {
                jSONObject.remove("mapId");
                jSONObject.put("mapId", this.f353763e);
                jSONObject.remove("type");
                jSONObject.put("type", "end");
                jSONObject.remove("causedBy");
                boolean z17 = o1Var.f342258a != this.f353760b;
                if (!z16) {
                    jSONObject.put("causedBy", "update");
                } else if (z17) {
                    jSONObject.put("causedBy", "scale");
                } else {
                    jSONObject.put("causedBy", "drag");
                }
                jSONObject.remove(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION);
                jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, o1Var.f342259b);
                jSONObject.remove("skew");
                jSONObject.put("skew", o1Var.f342260c);
                jSONObject.remove("scale");
                jSONObject.put("scale", ((n1) y2Var).f342200e.getMap().getCameraPosition().getZoom());
                q51.a.b(y2Var, jSONObject);
                q51.a.a(y2Var, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiInsertXWebMap", "put JSON data error : %s", e16);
            }
            String string = jSONObject.toString();
            h1 h1Var = this.f353762d;
            h1Var.f76779f = string;
            this.f353764f.j(h1Var, null);
            jSONObject.toString();
        }
    }
}
