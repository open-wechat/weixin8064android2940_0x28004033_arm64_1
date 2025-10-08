package lj4;

import com.tencent.mm.plugin.webview.luggage.ipc.GaussianBlurProxyUI;
import j11.z0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f298399a;

    public b(WeakReference uiRef) {
        o.g(uiRef, "uiRef");
        this.f298399a = uiRef;
    }

    @Override // j11.z0
    public void a() {
        GaussianBlurProxyUI gaussianBlurProxyUI = (GaussianBlurProxyUI) this.f298399a.get();
        if (gaussianBlurProxyUI != null) {
            gaussianBlurProxyUI.finish();
        }
    }

    @Override // j11.z0
    public void b() {
        GaussianBlurProxyUI gaussianBlurProxyUI = (GaussianBlurProxyUI) this.f298399a.get();
        if (gaussianBlurProxyUI != null) {
            gaussianBlurProxyUI.finish();
        }
    }

    @Override // j11.z0
    public void c(String str) {
    }

    @Override // j11.z0
    public void d() {
    }

    @Override // j11.z0
    public void e(boolean z16) {
        GaussianBlurProxyUI gaussianBlurProxyUI = (GaussianBlurProxyUI) this.f298399a.get();
        if (gaussianBlurProxyUI != null) {
            gaussianBlurProxyUI.finish();
        }
    }
}
