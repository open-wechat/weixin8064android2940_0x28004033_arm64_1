package nj4;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import java.util.Map;

/* loaded from: classes6.dex */
public class z implements WebResourceRequest {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f311914a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f311915b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f311916c;

    /* renamed from: d, reason: collision with root package name */
    public final String f311917d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f311918e;

    public z(Uri uri, boolean z16, boolean z17, boolean z18, String str, Map map) {
        this.f311914a = uri;
        this.f311915b = z16;
        this.f311916c = z18;
        this.f311917d = str;
        this.f311918e = map;
    }

    @Override // android.webkit.WebResourceRequest
    public String getMethod() {
        return this.f311917d;
    }

    @Override // android.webkit.WebResourceRequest
    public Map getRequestHeaders() {
        return this.f311918e;
    }

    @Override // android.webkit.WebResourceRequest
    public Uri getUrl() {
        return this.f311914a;
    }

    @Override // android.webkit.WebResourceRequest
    public boolean hasGesture() {
        return this.f311916c;
    }

    @Override // android.webkit.WebResourceRequest
    public boolean isForMainFrame() {
        return this.f311915b;
    }

    @Override // android.webkit.WebResourceRequest
    public boolean isRedirect() {
        return false;
    }
}
