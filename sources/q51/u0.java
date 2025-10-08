package q51;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import r51.q2;
import r51.y2;

/* loaded from: classes11.dex */
public class u0 implements q2 {

    /* renamed from: b */
    public float f333181b;

    /* renamed from: e */
    public final /* synthetic */ int f333184e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.t f333185f;

    /* renamed from: g */
    public final /* synthetic */ y2 f333186g;

    /* renamed from: a */
    public final AtomicBoolean f333180a = new AtomicBoolean(false);

    /* renamed from: c */
    public final JSONObject f333182c = new JSONObject();

    /* renamed from: d */
    public final h1 f333183d = new h1();

    public u0(i1 i1Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.t tVar, y2 y2Var) {
        this.f333184e = i16;
        this.f333185f = tVar;
        this.f333186g = y2Var;
    }

    @Override // r51.q2
    public void a(r51.o1 o1Var, boolean z16) throws JSONException {
        JSONObject jSONObject = this.f333182c;
        if (this.f333180a.compareAndSet(false, true)) {
            try {
                jSONObject.remove("mapId");
                jSONObject.put("mapId", this.f333184e);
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
                m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
            }
            String string = jSONObject.toString();
            h1 h1Var = this.f333183d;
            h1Var.f76779f = string;
            this.f333185f.j(h1Var, null);
            this.f333181b = o1Var.f342258a;
        }
    }

    @Override // r51.q2
    public void b(r51.o1 o1Var, boolean z16) throws JSONException {
        y2 y2Var = this.f333186g;
        JSONObject jSONObject = this.f333182c;
        if (this.f333180a.compareAndSet(true, false)) {
            try {
                jSONObject.remove("mapId");
                jSONObject.put("mapId", this.f333184e);
                jSONObject.remove("type");
                jSONObject.put("type", "end");
                jSONObject.remove("causedBy");
                boolean z17 = o1Var.f342258a != this.f333181b;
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
                jSONObject.put("scale", ((r51.n1) y2Var).f342200e.getMap().getCameraPosition().getZoom());
                a.b(y2Var, jSONObject);
                a.a(y2Var, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiInsertMap", "put JSON data error : %s", e16);
            }
            String string = jSONObject.toString();
            h1 h1Var = this.f333183d;
            h1Var.f76779f = string;
            this.f333185f.j(h1Var, null);
            jSONObject.toString();
        }
    }
}
