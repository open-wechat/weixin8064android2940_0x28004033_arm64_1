package p41;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i0 implements s3.f {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f324153d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f324154e;

    /* renamed from: f */
    public final /* synthetic */ c41.n f324155f;

    /* renamed from: g */
    public final /* synthetic */ k0 f324156g;

    public i0(k0 k0Var, WeakReference weakReference, WeakReference weakReference2, c41.n nVar) {
        this.f324156g = k0Var;
        this.f324153d = weakReference;
        this.f324154e = weakReference2;
        this.f324155f = nVar;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        a0 a0Var = (a0) this.f324153d.get();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) this.f324154e.get();
        if (i16 == 16) {
            if (iArr != null && iArr.length > 0 && iArr[0] == 0 && a0Var != null && lVar != null) {
                b.f324142a.f324143a = true;
                this.f324156g.P(lVar, a0Var, this.f324155f);
                return;
            }
            HashMap map = new HashMap();
            if (a0Var != null) {
                map.put("cameraId", Integer.valueOf(a0Var.getCameraId()));
            } else {
                m2.s("MicroMsg.JsApiInsertCamera", "onRequestPermissionsResult weak camera is null, get Camera id fail", null);
            }
            if (lVar != null) {
                String string = new JSONObject(map).toString();
                d0 d0Var = new d0();
                d0Var.p(lVar);
                d0Var.r(string);
                d0Var.m();
            } else {
                m2.s("MicroMsg.JsApiInsertCamera", "onRequestPermissionsResult weak camera is null, dispatch data fail", null);
            }
            b.f324142a.f324143a = false;
        }
    }
}
