package pz1;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.facedetect.views.FaceDetectCameraView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f331887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f331888e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f331889f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FaceDetectCameraView f331890g;

    public b(FaceDetectCameraView faceDetectCameraView, int i16, int i17, int i18) {
        this.f331890g = faceDetectCameraView;
        this.f331887d = i16;
        this.f331888e = i17;
        this.f331889f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f331887d;
        int i17 = this.f331888e;
        int i18 = i16 - i17;
        m2.j("MicroMsg.FaceDetectCameraView", "restHeight: %d", Integer.valueOf(i18));
        if (i18 <= 0) {
            return;
        }
        int i19 = i18 / 2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f331889f, i17);
        FaceDetectCameraView faceDetectCameraView = this.f331890g;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(faceDetectCameraView.getLayoutParams());
        layoutParams.setMargins(marginLayoutParams.leftMargin, i19, marginLayoutParams.rightMargin, marginLayoutParams.height + i19);
        faceDetectCameraView.setLayoutParams(layoutParams);
        faceDetectCameraView.invalidate();
    }
}
