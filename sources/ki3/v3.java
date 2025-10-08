package ki3;

import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class v3 implements com.tencent.mm.plugin.mmsight.ui.u {

    /* renamed from: a */
    public final /* synthetic */ w3 f290298a;

    /* renamed from: b */
    public final /* synthetic */ ui3.z f290299b;

    public v3(w3 w3Var, ui3.z zVar) {
        this.f290298a = w3Var;
        this.f290299b = zVar;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void a() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_BOOLEAN", true);
        bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_SCROLL_BOOLEAN", false);
        bundle.putInt("PARAM_PREPARE_CAMERA_ZOOM_FACTOR_INT", 1);
        this.f290299b.l(ui3.y.f373211e, bundle);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_BOOLEAN", false);
        bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_SCROLL_BOOLEAN", false);
        bundle.putInt("PARAM_PREPARE_CAMERA_ZOOM_FACTOR_INT", 1);
        this.f290299b.l(ui3.y.f373211e, bundle);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void c(float f16, float f17) {
        Bundle bundle = new Bundle();
        w3 w3Var = this.f290298a;
        bundle.putInt("PARAM_WIDTH_INT", w3Var.f290307f.getWidth());
        bundle.putInt("PARAM_HEIGHT_INT", w3Var.f290307f.getHeight());
        bundle.putFloat("PARAM_POINT_X", f16);
        bundle.putFloat("PARAM_POINT_Y", f17);
        this.f290299b.l(ui3.y.f373217h, bundle);
        w3Var.f290306e.a(f16, f17);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void d() {
        w3 w3Var = this.f290298a;
        long j16 = w3Var.f290308g;
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 < 1000) {
            return;
        }
        w3Var.f290308g = SystemClock.elapsedRealtime();
        ui3.z.p(this.f290299b, ui3.y.f373213f, null, 2, null);
    }
}
