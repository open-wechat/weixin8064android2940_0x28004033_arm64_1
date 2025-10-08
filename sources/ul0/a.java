package ul0;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.media.camera.view.CameraKitView;

/* loaded from: classes12.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f373975a;

    /* renamed from: b, reason: collision with root package name */
    public final CameraKitView f373976b;

    public a(ConstraintLayout constraintLayout, CameraKitView cameraKitView) {
        this.f373975a = constraintLayout;
        this.f373976b = cameraKitView;
    }

    @Override // q5.a
    public View h() {
        return this.f373975a;
    }
}
