package ne;

import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.skyline.IRouteDoneCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b0 implements IRouteDoneCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f310519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f310520e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd f310521f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f310522g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f310523h;

    public b0(w wVar, boolean z16, long j16, qd qdVar, JSONObject jSONObject) {
        this.f310523h = wVar;
        this.f310519d = z16;
        this.f310520e = j16;
        this.f310521f = qdVar;
        this.f310522g = jSONObject;
    }

    @Override // com.tencent.skyline.IRouteDoneCallback
    public void onDone() throws JSONException {
        if (this.f310519d) {
            w wVar = this.f310523h;
            if (wVar.N() != null) {
                wVar.N().q(this.f310520e, this.f310521f, this.f310522g);
            }
        }
    }
}
