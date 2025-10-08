package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;

/* loaded from: classes10.dex */
public final class h implements com.tencent.mm.plugin.mmsight.ui.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CaptureContainer f224170a;

    public h(CaptureContainer captureContainer) {
        this.f224170a = captureContainer;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void a() {
        this.f224170a.f93117y.p(true, false, 1);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void b() {
        this.f224170a.f93117y.p(false, false, 1);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void c(float f16, float f17) {
        CaptureContainer captureContainer = this.f224170a;
        captureContainer.f93117y.c(f16, f17, captureContainer.f93101f.getWidth(), captureContainer.f93101f.getHeight(), 400L);
        captureContainer.f93109q.a(f16, f17);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void d() {
        CaptureContainer captureContainer = this.f224170a;
        dn0.j jVar = captureContainer.f93117y;
        if (jVar.f215053l == 0) {
            jVar.f215043b.p();
        }
        captureContainer.e();
    }
}
