package s5;

import android.webkit.WebResourceError;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* loaded from: classes6.dex */
public class b0 extends r5.k {

    /* renamed from: a, reason: collision with root package name */
    public WebResourceError f351874a;

    /* renamed from: b, reason: collision with root package name */
    public WebResourceErrorBoundaryInterface f351875b;

    public b0(InvocationHandler invocationHandler) {
        this.f351875b = (WebResourceErrorBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }

    public b0(WebResourceError webResourceError) {
        this.f351874a = webResourceError;
    }
}
