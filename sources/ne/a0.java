package ne;

import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.skyline.IRouteDoneCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a0 implements IRouteDoneCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f310511d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f310512e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd f310513f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f310514g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f310515h;

    public a0(w wVar, boolean z16, long j16, qd qdVar, JSONObject jSONObject) {
        this.f310515h = wVar;
        this.f310511d = z16;
        this.f310512e = j16;
        this.f310513f = qdVar;
        this.f310514g = jSONObject;
    }

    @Override // com.tencent.skyline.IRouteDoneCallback
    public void onDone() throws JSONException {
        if (this.f310511d) {
            w wVar = this.f310515h;
            if (wVar.N() != null) {
                wVar.N().q(this.f310512e, this.f310513f, this.f310514g);
            }
        }
    }
}
