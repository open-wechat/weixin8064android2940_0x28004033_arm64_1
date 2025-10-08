package ki3;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.CameraActionsLogStruct;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class y3 implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f290324d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290325e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f290326f;

    /* renamed from: g, reason: collision with root package name */
    public float f290327g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f290328h;

    public y3(ImageView view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290324d = view;
        this.f290325e = status;
        this.f290326f = true;
        view.setOnClickListener(this);
        view.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_camera_switch, -1));
    }

    public final void a(boolean z16) {
        ImageView imageView = this.f290324d;
        if (z16) {
            imageView.setContentDescription(imageView.getContext().getString(R.string.hud));
        } else {
            imageView.setContentDescription(imageView.getContext().getString(R.string.hue));
        }
        this.f290328h = z16;
    }

    public final void b(float f16) {
        if (this.f290326f) {
            if ((this.f290327g == f16) || !com.tencent.mm.app.x.INSTANCE.f51246n) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordSwitchCameraPlugin", "updateOrientation " + f16 + "  " + this.f290324d.getRotation(), null);
            this.f290327g = f16;
            this.f290324d.animate().cancel();
            this.f290324d.animate().rotation(f16).setDuration(100L).start();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/RecordSwitchCameraPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordSwitchCameraPlugin", "RecordSwitchCameraPlugin switch " + this.f290328h, null);
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_1_BOOLEAN", this.f290328h);
        this.f290325e.l(ui3.y.f373213f, bundle);
        yi3.h hVar = yi3.h.f437076a;
        hVar.d(1);
        hVar.b(1);
        StringBuilder sb6 = new StringBuilder("setSwitchCameraByButtonCount >> ");
        CameraActionsLogStruct cameraActionsLogStruct = yi3.e.f437069b;
        sb6.append(cameraActionsLogStruct != null ? Long.valueOf(cameraActionsLogStruct.f52798k) : null);
        sb6.append(", ");
        CameraActionsLogStruct cameraActionsLogStruct2 = yi3.e.f437069b;
        sb6.append(cameraActionsLogStruct2 != null ? cameraActionsLogStruct2.f52802o : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct3 = yi3.e.f437069b;
        if (cameraActionsLogStruct3 != null) {
            cameraActionsLogStruct3.f52798k++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/RecordSwitchCameraPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordSwitchCameraPlugin", "onPause", null);
        this.f290326f = false;
    }

    @Override // ki3.r2
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordSwitchCameraPlugin", "onResume", null);
        this.f290326f = true;
    }

    @Override // ki3.r2
    public void release() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordSwitchCameraPlugin", "release", null);
        this.f290326f = false;
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290324d.setVisibility(i16);
    }
}
