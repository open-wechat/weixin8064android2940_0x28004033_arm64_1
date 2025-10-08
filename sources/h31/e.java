package h31;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import di5.l;
import kotlin.jvm.internal.o;
import org.webrtc.IRenderer;

/* loaded from: classes8.dex */
public final class e implements kd.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IRenderer f258686a;

    public e(IRenderer iRenderer) {
        this.f258686a = iRenderer;
    }

    @Override // kd.a
    public void a(AppBrandRuntime runtime, final l callback) {
        o.g(runtime, "runtime");
        o.g(callback, "callback");
        this.f258686a.requestCaptureOnce(new IRenderer.OnCaptureListener(callback) { // from class: h31.f

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ l f258687a;

            {
                o.g(callback, "function");
                this.f258687a = callback;
            }

            @Override // org.webrtc.IRenderer.OnCaptureListener
            public final /* synthetic */ void onCapture(Bitmap bitmap) {
                this.f258687a.invoke(bitmap);
            }
        });
    }
}
