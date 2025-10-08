package qt2;

import android.os.SystemClock;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339914d;

    public k4(ImagePreviewUI imagePreviewUI, long j16) {
        this.f339914d = imagePreviewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ImagePreviewUI.S1;
        ImagePreviewUI imagePreviewUI = this.f339914d;
        imagePreviewUI.fullScreenNoTitleBar(false);
        imagePreviewUI.c7(true);
        imagePreviewUI.b7(true);
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
    }
}
