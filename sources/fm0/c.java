package fm0;

import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements h {

    /* renamed from: a */
    public final /* synthetic */ CameraFocusAndMeteringView f231620a;

    /* renamed from: b */
    public final /* synthetic */ Integer f231621b;

    /* renamed from: c */
    public final /* synthetic */ int f231622c;

    public c(CameraFocusAndMeteringView cameraFocusAndMeteringView, Integer num, int i16) {
        this.f231620a = cameraFocusAndMeteringView;
        this.f231621b = num;
        this.f231622c = i16;
    }

    public void a(boolean z16) {
        StringBuilder sb6 = new StringBuilder("onMoveFinish >> ");
        CameraFocusAndMeteringView cameraFocusAndMeteringView = this.f231620a;
        sb6.append(cameraFocusAndMeteringView.f64884r);
        sb6.append(", ");
        Integer toDur = this.f231621b;
        sb6.append(toDur);
        sb6.append(' ');
        sb6.append(z16);
        m2.j("MicroMsg.Camera.CameraFocusAndMeteringView", sb6.toString(), null);
        if (z16) {
            o.f(toDur, "$toDur");
            int iIntValue = toDur.intValue();
            int i16 = cameraFocusAndMeteringView.f64884r;
            int i17 = this.f231622c;
            if (iIntValue < i16) {
                b bVar = cameraFocusAndMeteringView.f64873d;
                if (bVar != null) {
                    ((CameraKitView) bVar).l(i17);
                }
            } else {
                b bVar2 = cameraFocusAndMeteringView.f64873d;
                if (bVar2 != null) {
                    ((CameraKitView) bVar2).k(i17);
                }
            }
            o.f(toDur, "$toDur");
            cameraFocusAndMeteringView.f64884r = toDur.intValue();
        }
        cameraFocusAndMeteringView.f64885s = false;
    }
}
