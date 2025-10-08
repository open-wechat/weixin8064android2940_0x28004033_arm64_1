package ul0;

import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView;

/* loaded from: classes13.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final View f373977a;

    /* renamed from: b, reason: collision with root package name */
    public final CameraFocusAndMeteringView f373978b;

    public b(View view, CameraFocusAndMeteringView cameraFocusAndMeteringView, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3) {
        this.f373977a = view;
        this.f373978b = cameraFocusAndMeteringView;
    }

    @Override // q5.a
    public View h() {
        return this.f373977a;
    }
}
