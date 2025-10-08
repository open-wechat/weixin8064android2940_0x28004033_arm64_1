package s5;

import android.webkit.SafeBrowsingResponse;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* loaded from: classes6.dex */
public class w extends r5.f {

    /* renamed from: a, reason: collision with root package name */
    public SafeBrowsingResponse f351896a;

    /* renamed from: b, reason: collision with root package name */
    public SafeBrowsingResponseBoundaryInterface f351897b;

    public w(InvocationHandler invocationHandler) {
        this.f351897b = (SafeBrowsingResponseBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    public w(SafeBrowsingResponse safeBrowsingResponse) {
        this.f351896a = safeBrowsingResponse;
    }
}
