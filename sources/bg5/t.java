package bg5;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.tencent.xweb.v0;
import com.tencent.xweb.x0;
import java.util.Map;

/* loaded from: classes6.dex */
public class t implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f15798a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15799b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15800c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f15801d;

    /* renamed from: e, reason: collision with root package name */
    public final String f15802e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f15803f;

    /* renamed from: g, reason: collision with root package name */
    public final v0 f15804g = new v0(this);

    public t(WebResourceRequest webResourceRequest) {
        this.f15798a = webResourceRequest.getUrl();
        this.f15799b = webResourceRequest.isForMainFrame();
        this.f15800c = webResourceRequest.hasGesture();
        this.f15802e = webResourceRequest.getMethod();
        this.f15801d = webResourceRequest.isRedirect();
        this.f15803f = webResourceRequest.getRequestHeaders();
    }

    @Override // com.tencent.xweb.x0
    public String getMethod() {
        return this.f15802e;
    }

    @Override // com.tencent.xweb.x0
    public Map getRequestHeaders() {
        return this.f15803f;
    }

    @Override // com.tencent.xweb.x0
    public Uri getUrl() {
        return this.f15798a;
    }

    @Override // com.tencent.xweb.x0
    public boolean hasGesture() {
        return this.f15800c;
    }

    @Override // com.tencent.xweb.x0
    public boolean isForMainFrame() {
        return this.f15799b;
    }

    @Override // com.tencent.xweb.x0
    public boolean isRedirect() {
        return this.f15801d;
    }
}
