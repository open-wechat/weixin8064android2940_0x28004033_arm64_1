package p41;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import ib1.e1;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k0 extends c41.d {
    private static final int CTRL_INDEX = 329;
    public static final String NAME = "insertCamera";

    /* renamed from: h, reason: collision with root package name */
    public static j0 f324159h;

    /* renamed from: g, reason: collision with root package name */
    public boolean f324160g;

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("cameraId");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    @Override // c41.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View K(com.tencent.mm.plugin.appbrand.jsapi.t r17, org.json.JSONObject r18) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p41.k0.K(com.tencent.mm.plugin.appbrand.jsapi.t, org.json.JSONObject):android.view.View");
    }

    @Override // c41.d
    public boolean M() {
        return true;
    }

    @Override // c41.d
    public void O(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject, c41.n nVar) throws JSONException {
        m2.j("MicroMsg.JsApiInsertCamera", "onInsertView cameraId=%d", Integer.valueOf(i16));
        a0 a0Var = (a0) ((CoverViewContainer) view).d(View.class);
        if (a0Var == null) {
            m2.e("MicroMsg.JsApiInsertCamera", "onInsertView(viewId : %d) failed, cameraView is null", Integer.valueOf(i16));
            nVar.a(o("fail:internal error"));
            return;
        }
        WeakReference weakReference = new WeakReference(a0Var);
        WeakReference weakReference2 = new WeakReference(tVar);
        P(tVar, a0Var, nVar);
        c cVar = b.f324142a;
        cVar.f324146d.put(a0Var.getCameraId(), new WeakReference(a0Var));
        tVar.A(a0Var);
        tVar.x(a0Var);
        tVar.f(a0Var);
        x0.a(tVar.getAppId(), new g0(this, weakReference, weakReference2));
        a0Var.setOutPutCallBack(new h0(this));
    }

    public final boolean P(com.tencent.mm.plugin.appbrand.jsapi.l lVar, a0 a0Var, c41.n nVar) {
        e1.a(String.valueOf(lVar.getAppId()), new i0(this, new WeakReference(a0Var), new WeakReference(lVar), nVar));
        Activity activity = (Activity) lVar.getContext();
        if (activity == null) {
            return false;
        }
        boolean zB = ue.u.b(activity, lVar, "android.permission.WRITE_EXTERNAL_STORAGE");
        c cVar = b.f324142a;
        cVar.getClass();
        m2.j("MicroMsg.AppBrandCameraMrg", "has external storage permission: %b", Boolean.valueOf(zB));
        boolean zA = ue.u.a(activity, lVar, "android.permission.CAMERA", 16, "", "");
        cVar.f324143a = zA;
        if (!zA) {
            return false;
        }
        e1.c(lVar.getAppId());
        if (!this.f324160g) {
            nVar.a(o("ok"));
            ((AppBrandCameraView) a0Var).h();
            this.f324160g = true;
        }
        return true;
    }
}
