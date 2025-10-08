package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class b implements com.tencent.mm.plugin.mmsight.ui.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224157a;

    public b(CaptureContainer captureContainer) {
        this.f224157a = captureContainer;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.x
    public void a(boolean z16) {
        CaptureContainer captureContainer = this.f224157a;
        m2.j(captureContainer.f93099d, w71.m.NAME, null);
        a aVar = new a(captureContainer);
        captureContainer.f93101f.t(new t(captureContainer));
        CaptureContainer.b(captureContainer, captureContainer.f93117y.l(aVar));
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.x
    public void b(ArrayList arrayList) {
    }
}
