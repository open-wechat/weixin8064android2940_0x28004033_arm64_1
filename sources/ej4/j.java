package ej4;

import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;
import com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.m;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class j implements e {

    /* renamed from: a, reason: collision with root package name */
    public final FtsWebVideoView f221818a;

    /* renamed from: b, reason: collision with root package name */
    public e4 f221819b;

    /* renamed from: c, reason: collision with root package name */
    public int f221820c;

    /* renamed from: d, reason: collision with root package name */
    public final m f221821d;

    public j(FtsWebVideoView ftsWebVideoView, f fVar, m mVar) {
        this.f221818a = ftsWebVideoView;
        ((HashSet) ((BaseSearchWebViewUI) fVar).G3).add(this);
        this.f221821d = mVar;
    }

    @Override // ej4.e
    public void a() {
    }

    @Override // ej4.e
    public void b() {
    }

    @Override // ej4.e
    public void c() {
    }

    @Override // ej4.e
    public void d() {
    }

    @Override // ej4.e
    public void e() {
    }

    public void f() {
        m2.j("MicroMsg.JsApiVideoCallback", "clean %s", toString());
        e4 e4Var = this.f221819b;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    public final JSONObject g(int i16, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("playerId", this.f221818a.getmVideoPlayerId());
        jSONObject2.put("event", i16);
        if (jSONObject != null) {
            jSONObject2.put("detail", jSONObject);
        }
        return jSONObject2;
    }

    public final JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", this.f221818a.getCookieData());
        return jSONObject;
    }

    public void i() {
        try {
            JSONObject jSONObjectH = h();
            jSONObjectH.put("currentTime", this.f221818a.getCurrPosSec());
            j(g(6, jSONObjectH));
        } catch (JSONException e16) {
            m2.n("MicroMsg.JsApiVideoCallback", e16, null, new Object[0]);
        }
    }

    public final void j(JSONObject jSONObject) {
        this.f221821d.g0("onVideoPlayerCallback", null, jSONObject);
    }

    @Override // ej4.e
    public boolean onBackPressed() {
        return false;
    }

    @Override // ej4.e
    public void onDestroy() {
        f();
        this.f221818a.setCallback(null);
    }
}
