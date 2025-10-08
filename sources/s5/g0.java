package s5;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* loaded from: classes6.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i0 f351885a;

    static {
        i0 sVar;
        try {
            sVar = new j0((WebViewProviderFactoryBoundaryInterface) BoundaryInterfaceReflectionUtil.castToSuppLibClass(WebViewProviderFactoryBoundaryInterface.class, h0.a()));
        } catch (ClassNotFoundException unused) {
            sVar = new s();
        } catch (IllegalAccessException e16) {
            throw new RuntimeException(e16);
        } catch (NoSuchMethodException e17) {
            throw new RuntimeException(e17);
        } catch (InvocationTargetException e18) {
            throw new RuntimeException(e18);
        }
        f351885a = sVar;
    }
}
