package r51;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f342148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d2 f342149e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f342150f;

    public l(n1 n1Var, boolean z16, d2 d2Var, String str) {
        this.f342148d = z16;
        this.f342149e = d2Var;
        this.f342150f = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        d2 d2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f342148d && (d2Var = this.f342149e) != null) {
            String str = this.f342150f;
            q51.e eVar = (q51.e) d2Var;
            eVar.getClass();
            q51.f fVar = new q51.f(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("mapId", eVar.f333136a);
                jSONObject.put("data", str);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddMapControls", "put JSON data error : %s", e16);
            }
            fVar.f76779f = jSONObject.toString();
            eVar.f333137b.j(fVar, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/map/mapsdk/DefaultTencentMapView$23", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
