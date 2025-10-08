package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f365293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f365294f;

    public s0(z0 z0Var, int i16, int i17) {
        this.f365292d = z0Var;
        this.f365293e = i16;
        this.f365294f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        q qVar;
        z0 z0Var = this.f365292d;
        int i16 = this.f365293e;
        int i17 = this.f365294f;
        if (!z0Var.I) {
            m2.j(z0Var.x(), "onMediaPlayerVideoSizeChanged, mp released", null);
            return;
        }
        m71.e eVar = z0Var.f365315n;
        int duration = eVar != null ? eVar.getDuration() : 0;
        m2.j(z0Var.x(), "onVideoSizeChanged, width:%d, height:%d, duration:%d, mVideoHasPrepared:%b", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(duration), Boolean.valueOf(z0Var.f365323u));
        if (z0Var.f365323u && z0Var.f365315n != null && ((i16 != z0Var.f365325w || i17 != z0Var.f365326x || duration != z0Var.f365328y) && z0Var.J() && (qVar = z0Var.U) != null)) {
            String str = qVar.f365272a;
            m2.j(str, "onVideoSizeChange width=" + i16 + ", height=" + i17 + ", duration=" + duration, null);
            try {
                JSONObject jSONObjectC = qVar.c();
                jSONObjectC.put("width", i16);
                jSONObjectC.put("height", i17);
                double d16 = (duration * 1.0d) / 1000;
                qVar.f365275d = d16;
                jSONObjectC.put("duration", d16);
                qVar.a("onVideoSizeChange", jSONObjectC);
            } catch (JSONException e16) {
                m2.e(str, "onVideoSizeChange fail", e16);
            }
        }
        z0Var.f365325w = i16;
        z0Var.f365326x = i17;
        z0Var.f365328y = duration;
        z0Var.s();
    }
}
