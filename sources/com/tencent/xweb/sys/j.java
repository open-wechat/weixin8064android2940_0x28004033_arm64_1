package com.tencent.xweb.sys;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.tencent.xweb.v0;
import com.tencent.xweb.x0;
import java.util.Map;

/* loaded from: classes6.dex */
public class j implements x0 {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f204547a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f204548b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f204549c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f204550d;

    /* renamed from: e, reason: collision with root package name */
    public final String f204551e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f204552f;

    /* renamed from: g, reason: collision with root package name */
    public final v0 f204553g;

    public j(WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null) {
            this.f204547a = webResourceRequest.getUrl();
            this.f204548b = webResourceRequest.isForMainFrame();
            this.f204549c = webResourceRequest.hasGesture();
            this.f204551e = webResourceRequest.getMethod();
            this.f204550d = webResourceRequest.isRedirect();
            this.f204552f = webResourceRequest.getRequestHeaders();
            this.f204553g = new v0(this);
        }
    }

    @Override // com.tencent.xweb.x0
    public String getMethod() {
        return this.f204551e;
    }

    @Override // com.tencent.xweb.x0
    public Map getRequestHeaders() {
        return this.f204552f;
    }

    @Override // com.tencent.xweb.x0
    public Uri getUrl() {
        return this.f204547a;
    }

    @Override // com.tencent.xweb.x0
    public boolean hasGesture() {
        return this.f204549c;
    }

    @Override // com.tencent.xweb.x0
    public boolean isForMainFrame() {
        return this.f204548b;
    }

    @Override // com.tencent.xweb.x0
    public boolean isRedirect() {
        return this.f204550d;
    }
}
