package sb0;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f354363d = new q1();

    public q1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g1 it = (g1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        WeakReference weakReference = it.f354309a;
        return Boolean.valueOf((weakReference != null ? (BaseWebSearchWebView) weakReference.get() : null) == null);
    }
}
