package an3;

import android.content.MutableContextWrapper;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.t1;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w f4719d = new w();

    public w() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        synchronized (z.f4722a) {
            Object[] objArr = new Object[2];
            objArr[0] = z.f4723b;
            BoxWebView boxWebView = z.f4723b;
            objArr[1] = boxWebView != null ? Boolean.valueOf(boxWebView.f197979x) : null;
            m2.j("MicroMsg.BoxWebViewPreloadManager", "preloadBoxWebViewInner cacheWebView: %s, isDestroyed: %s", objArr);
            synchronized (z.f4727f) {
                if (z.f4723b != null) {
                    BoxWebView boxWebView2 = z.f4723b;
                    kotlin.jvm.internal.o.d(boxWebView2);
                    if (boxWebView2.f197979x) {
                    }
                }
                z.f4723b = new BoxWebView(new MutableContextWrapper(a3.f181960a));
            }
        }
        boolean z16 = AppExplicitBackgroundOwner.INSTANCE.isBackground() || AppDeepBackgroundOwner.INSTANCE.isBackground() || ProcessExplicitBackgroundOwner.INSTANCE.isBackground();
        if (t3.b() && !t1.f() && !z16) {
            m2.j("MicroMsg.BoxWebViewPreloadManager", "WebView preInitChildProcess", null);
            zf5.j.d(80020, null);
            zf5.j.d(80019, null);
        }
        return oh5.f0.f319900a;
    }
}
