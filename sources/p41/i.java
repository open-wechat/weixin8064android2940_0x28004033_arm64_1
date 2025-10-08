package p41;

import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.mmsight.api.MMSightRecordView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i implements t63.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandCameraView f324152a;

    public i(AppBrandCameraView appBrandCameraView) {
        this.f324152a = appBrandCameraView;
    }

    @Override // t63.e
    public void a() {
        AppBrandCameraView appBrandCameraView = this.f324152a;
        appBrandCameraView.Q = true;
        m2.j("MicroMsg.AppBrandCameraView", "InitDoneCallback", null);
        c0 c0Var = new c0();
        HashMap map = new HashMap();
        map.put("cameraId", Integer.valueOf(appBrandCameraView.f75655i));
        MMSightRecordView mMSightRecordView = appBrandCameraView.F;
        float[] supportZoomMultiple = mMSightRecordView != null ? mMSightRecordView.getSupportZoomMultiple() : null;
        if (supportZoomMultiple != null && supportZoomMultiple.length > 0) {
            appBrandCameraView.R = supportZoomMultiple[supportZoomMultiple.length - 1];
        }
        map.put("maxZoom", Float.valueOf(appBrandCameraView.R));
        c0Var.f76779f = new JSONObject(map).toString();
        appBrandCameraView.f75651e.j(c0Var, null);
        List list = appBrandCameraView.W;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ((ArrayList) appBrandCameraView.W).clear();
        }
        z zVar = appBrandCameraView.D;
        if (zVar != null) {
            zVar.a();
        }
    }
}
