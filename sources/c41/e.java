package c41;

import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f19496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f19497e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f19498f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f19499g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f19500h;

    public e(f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, c0 c0Var, JSONObject jSONObject, int i16) {
        this.f19500h = fVar;
        this.f19496d = lVar;
        this.f19497e = c0Var;
        this.f19498f = jSONObject;
        this.f19499g = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        this.f19500h.I(this.f19496d, this.f19497e, this.f19498f, this.f19499g);
    }
}
