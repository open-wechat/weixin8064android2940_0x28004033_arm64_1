package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class f implements com.tencent.mm.plugin.mmsight.ui.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224166a;

    public f(CaptureContainer captureContainer) {
        this.f224166a = captureContainer;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.j0
    public final void a() {
        CaptureContainer captureContainer = this.f224166a;
        m2.j(captureContainer.f93099d, "simpleTapCallback", null);
        CaptureContainer.b(captureContainer, false);
    }
}
