package xe1;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.tencent.xweb.x0;
import java.util.Map;

/* loaded from: classes6.dex */
public final class c implements WebResourceRequest {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f422839a;

    public c(x0 x0Var) {
        this.f422839a = x0Var;
    }

    @Override // android.webkit.WebResourceRequest
    public String getMethod() {
        return this.f422839a.getMethod();
    }

    @Override // android.webkit.WebResourceRequest
    public Map getRequestHeaders() {
        return this.f422839a.getRequestHeaders();
    }

    @Override // android.webkit.WebResourceRequest
    public Uri getUrl() {
        return this.f422839a.getUrl();
    }

    @Override // android.webkit.WebResourceRequest
    public boolean hasGesture() {
        return this.f422839a.hasGesture();
    }

    @Override // android.webkit.WebResourceRequest
    public boolean isForMainFrame() {
        return this.f422839a.isForMainFrame();
    }

    @Override // android.webkit.WebResourceRequest
    public boolean isRedirect() {
        return this.f422839a.isRedirect();
    }
}
