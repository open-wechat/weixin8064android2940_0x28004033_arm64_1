package ki3;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.CameraActionsLogStruct;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a4 implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f289942d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f289943e;

    /* renamed from: f, reason: collision with root package name */
    public c f289944f;

    /* renamed from: g, reason: collision with root package name */
    public float f289945g;

    public a4(WeImageView view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f289942d = view;
        this.f289943e = status;
        this.f289944f = c.f289971e;
        view.s(R.raw.icons_filled_camera_flash_off, R.color.BW_100_Alpha_0_9);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/RecordSwitchFlashPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordSwitchFlashPlugin", "onClick >> " + this.f289944f, null);
        c cVar = this.f289944f;
        c cVar2 = c.f289971e;
        if (cVar == cVar2) {
            cVar2 = c.f289970d;
        }
        this.f289944f = cVar2;
        c cVar3 = c.f289970d;
        this.f289942d.s(cVar2 == cVar3 ? R.raw.icons_filled_camera_flash_on : R.raw.icons_filled_camera_flash_off, R.color.BW_100_Alpha_0_9);
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_1_BOOLEAN", this.f289944f == cVar3);
        this.f289943e.l(ui3.y.f373215g, bundle);
        StringBuilder sb6 = new StringBuilder("setClickFlashLightCount >> ");
        CameraActionsLogStruct cameraActionsLogStruct = yi3.e.f437069b;
        sb6.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
        sb6.append(", ");
        CameraActionsLogStruct cameraActionsLogStruct2 = yi3.e.f437069b;
        sb6.append(cameraActionsLogStruct2 != null ? Long.valueOf(cameraActionsLogStruct2.f52800m) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct3 = yi3.e.f437069b;
        if (cameraActionsLogStruct3 != null) {
            cameraActionsLogStruct3.f52800m++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/RecordSwitchFlashPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f289942d.setVisibility(i16);
    }
}
