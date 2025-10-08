package ki3;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class n3 implements com.tencent.mm.plugin.mmsight.ui.i0 {

    /* renamed from: a */
    public final /* synthetic */ r3 f290146a;

    public n3(r3 r3Var) {
        this.f290146a = r3Var;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.i0
    public void a(int i16) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_BOOLEAN", true);
        bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_SCROLL_BOOLEAN", true);
        bundle.putInt("PARAM_PREPARE_CAMERA_ZOOM_FACTOR_INT", i16);
        this.f290146a.f290224e.l(ui3.y.f373211e, bundle);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.i0
    public void b(int i16) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_BOOLEAN", false);
        bundle.putBoolean("PARAM_PREPARE_CAMERA_ZOOM_SCROLL_BOOLEAN", true);
        bundle.putInt("PARAM_PREPARE_CAMERA_ZOOM_FACTOR_INT", i16);
        this.f290146a.f290224e.l(ui3.y.f373211e, bundle);
    }
}
