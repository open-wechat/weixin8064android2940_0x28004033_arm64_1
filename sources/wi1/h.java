package wi1;

import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.sdk.platformtools.m2;
import j11.z0;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class h implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f392193a;

    /* renamed from: b, reason: collision with root package name */
    public final String f392194b;

    public h(WeakReference weakUI) {
        kotlin.jvm.internal.o.g(weakUI, "weakUI");
        this.f392193a = weakUI;
        this.f392194b = "MicroMsg.BizSchemeMiniProgram";
    }

    @Override // j11.z0
    public void a() {
        m2.j(this.f392194b, "onAppBrandProcessDied", null);
        BizComSchIntermediateUI bizComSchIntermediateUI = (BizComSchIntermediateUI) this.f392193a.get();
        if (bizComSchIntermediateUI != null) {
            bizComSchIntermediateUI.finish();
        }
    }

    @Override // j11.z0
    public void b() {
        m2.j(this.f392194b, "onAppBrandPreconditionError", null);
        BizComSchIntermediateUI bizComSchIntermediateUI = (BizComSchIntermediateUI) this.f392193a.get();
        if (bizComSchIntermediateUI != null) {
            bizComSchIntermediateUI.finish();
        }
    }

    @Override // j11.z0
    public void c(String str) {
        m2.j(this.f392194b, "onTriggerHalfScreenShare", null);
    }

    @Override // j11.z0
    public void d() {
        m2.j(this.f392194b, "onAppBrandUIEnter", null);
        BizComSchIntermediateUI bizComSchIntermediateUI = (BizComSchIntermediateUI) this.f392193a.get();
        if (bizComSchIntermediateUI != null) {
            bizComSchIntermediateUI.finish();
        }
    }

    @Override // j11.z0
    public void e(boolean z16) {
        m2.j(this.f392194b, "onAppBrandUIExit", null);
        BizComSchIntermediateUI bizComSchIntermediateUI = (BizComSchIntermediateUI) this.f392193a.get();
        if (bizComSchIntermediateUI != null) {
            bizComSchIntermediateUI.finish();
        }
    }
}
