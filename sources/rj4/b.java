package rj4;

import android.net.Uri;
import com.tencent.mm.plugin.webview.core.g3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class b extends g3 {

    /* renamed from: b, reason: collision with root package name */
    public final int f346608b;

    /* renamed from: c, reason: collision with root package name */
    public final a f346609c;

    public b(int i16, a aVar) {
        this.f346608b = i16;
        this.f346609c = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0130  */
    @Override // com.tencent.mm.plugin.webview.core.g3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.xweb.y0 f(com.tencent.xweb.WebView r10, com.tencent.xweb.x0 r11) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj4.b.f(com.tencent.xweb.WebView, com.tencent.xweb.x0):com.tencent.xweb.y0");
    }

    public final String v(Uri uri, String str) {
        if (uri == null || x8.K0(str)) {
            m2.s("MicroMsg.WebImgPreloadInterceptor", "getQueryParameterSafely uri or key null", null);
            return "";
        }
        try {
            if (!uri.isHierarchical()) {
                return "";
            }
            String queryParameter = uri.getQueryParameter(str);
            return queryParameter == null ? "" : queryParameter;
        } catch (Exception e16) {
            m2.e("MicroMsg.WebImgPreloadInterceptor", "getQueryParameterSafely failed " + e16, null);
            return "";
        }
    }
}
