package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;

/* loaded from: classes10.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224188d;

    public p(CaptureContainer captureContainer) {
        this.f224188d = captureContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = CaptureContainer.I0;
        this.f224188d.f(false, 0);
    }
}
