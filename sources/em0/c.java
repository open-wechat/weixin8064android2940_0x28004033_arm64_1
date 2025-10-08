package em0;

import com.tencent.mm.media.camera.view.CameraKitView;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraKitView f222056d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(CameraKitView cameraKitView) {
        super(0);
        this.f222056d = cameraKitView;
    }

    @Override // di5.a
    public Object invoke() {
        return (sl0.c) this.f222056d.getCameraKitModel().f16977a;
    }
}
