package ik4;

import android.net.Uri;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gj4.p2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class g0 {

    /* renamed from: a */
    public final String f270630a;

    /* renamed from: b */
    public final int f270631b;

    /* renamed from: c */
    public BaseWebSearchWebView f270632c;

    /* renamed from: d */
    public vh4.j f270633d;

    /* renamed from: e */
    public p2 f270634e;

    /* renamed from: f */
    public x f270635f;

    /* renamed from: g */
    public final AtomicBoolean f270636g;

    public g0(String url, int i16) throws NumberFormatException {
        kotlin.jvm.internal.o.g(url, "url");
        this.f270630a = url;
        this.f270631b = i16;
        this.f270636g = new AtomicBoolean(false);
        Uri uri = Uri.parse(url);
        try {
            String queryParameter = uri.getQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            if (queryParameter != null) {
                Integer.parseInt(queryParameter);
            }
        } catch (Exception unused) {
        }
        uri.getQueryParameter("sessionId");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return kotlin.jvm.internal.o.b(this.f270630a, g0Var.f270630a) && this.f270631b == g0Var.f270631b;
    }

    public int hashCode() {
        return (this.f270630a.hashCode() * 31) + Integer.hashCode(this.f270631b);
    }

    public String toString() {
        return "WebSearchPreloadObj(url=" + this.f270630a + ", preloadScene=" + this.f270631b + ')';
    }
}
