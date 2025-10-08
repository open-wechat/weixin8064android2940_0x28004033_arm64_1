package p41;

import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h implements t63.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandCameraView f324151a;

    public h(AppBrandCameraView appBrandCameraView) {
        this.f324151a = appBrandCameraView;
    }

    @Override // t63.f
    public void a() {
        m2.s("MicroMsg.AppBrandCameraView", "InitErrorCallback", null);
        HashMap map = new HashMap();
        AppBrandCameraView appBrandCameraView = this.f324151a;
        map.put("cameraId", Integer.valueOf(appBrandCameraView.f75655i));
        String string = new JSONObject(map).toString();
        d0 d0Var = new d0();
        d0Var.f76779f = string;
        appBrandCameraView.f75651e.j(d0Var, null);
    }
}
