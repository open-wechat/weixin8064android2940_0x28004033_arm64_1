package h31;

import android.util.SparseArray;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.webrtc.n;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j extends n {

    /* renamed from: g, reason: collision with root package name */
    public final SparseArray f258690g;

    public j(SparseArray captureDelegateContainer) {
        o.g(captureDelegateContainer, "captureDelegateContainer");
        this.f258690g = captureDelegateContainer;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webrtc.n, c41.f
    public /* bridge */ /* synthetic */ boolean J(t tVar, int i16, View view, JSONObject jSONObject) {
        J((com.tencent.luggage.sdk.jsapi.component.b) tVar, i16, view, jSONObject);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.webrtc.n
    /* renamed from: K */
    public boolean J(com.tencent.luggage.sdk.jsapi.component.b bVar, int i16, View view, JSONObject jSONObject) {
        jd.g gVar;
        SparseArray sparseArray = this.f258690g;
        kd.a aVar = (kd.a) sparseArray.get(i16);
        if (aVar != null) {
            if (bVar != null && (gVar = (jd.g) bVar.P0(jd.g.class)) != null) {
                ((jd.o) gVar).f279276t.remove(aVar);
            }
            sparseArray.remove(i16);
        }
        super.J(bVar, i16, view, jSONObject);
        return true;
    }
}
