package qt2;

import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes10.dex */
public class e4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339798d;

    public e4(ImagePreviewUI imagePreviewUI) {
        this.f339798d = imagePreviewUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ImagePreviewUI imagePreviewUI = this.f339798d;
        boolean z16 = !imagePreviewUI.K;
        imagePreviewUI.K = z16;
        if (z16) {
            imagePreviewUI.fullScreenNoTitleBar(false);
            imagePreviewUI.c7(z16);
            imagePreviewUI.b7(true);
        } else {
            imagePreviewUI.fullScreenNoTitleBar(true);
            imagePreviewUI.c7(z16);
            imagePreviewUI.b7(false);
        }
        imagePreviewUI.f130176f.l();
        return false;
    }
}
