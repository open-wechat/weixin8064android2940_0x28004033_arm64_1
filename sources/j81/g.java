package j81;

import android.app.Activity;
import cb1.w0;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import h81.k;
import ib1.e1;
import p41.a0;
import ue.u;

/* loaded from: classes8.dex */
public class g extends a implements k {
    private static final int CTRL_INDEX = 806;
    public static final String NAME = "insertXWebCamera";

    /* renamed from: g, reason: collision with root package name */
    public boolean f278514g;

    /* renamed from: h, reason: collision with root package name */
    public w0 f278515h;

    public final boolean F(l lVar, a0 a0Var, f fVar) {
        e1.a(String.valueOf(lVar.getAppId()), new e(this, lVar, a0Var, fVar));
        Activity activity = (Activity) lVar.getContext();
        if (activity == null) {
            return false;
        }
        boolean zB = u.b(activity, lVar, "android.permission.WRITE_EXTERNAL_STORAGE");
        p41.c cVar = p41.b.f324142a;
        cVar.getClass();
        m2.j("MicroMsg.AppBrandCameraMrg", "has external storage permission: %b", Boolean.valueOf(zB));
        boolean zA = u.a(activity, lVar, "android.permission.CAMERA", 16, "", "");
        cVar.f324143a = zA;
        if (!zA) {
            return false;
        }
        e1.c(lVar.getAppId());
        if (!this.f278514g) {
            if (fVar != null) {
                i81.d dVar = (i81.d) fVar;
                dVar.f268262a.a(dVar.f268263b, dVar.f268264c.o("ok"));
            }
            ((AppBrandCameraView) a0Var).h();
            this.f278514g = true;
        }
        return true;
    }
}
