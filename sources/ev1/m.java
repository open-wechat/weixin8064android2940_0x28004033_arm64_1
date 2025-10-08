package ev1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;

/* loaded from: classes10.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224182d;

    public m(CaptureContainer captureContainer) {
        this.f224182d = captureContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = CaptureContainer.I0;
        this.f224182d.f(true, R.string.aqj);
    }
}
