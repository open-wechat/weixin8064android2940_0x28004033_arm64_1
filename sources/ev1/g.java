package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;

/* loaded from: classes10.dex */
public final class g implements com.tencent.mm.plugin.mmsight.ui.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224168a;

    public g(CaptureContainer captureContainer) {
        this.f224168a = captureContainer;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.i0
    public void a(int i16) {
        this.f224168a.f93117y.p(true, true, i16);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.i0
    public void b(int i16) {
        this.f224168a.f93117y.p(false, true, i16);
    }
}
