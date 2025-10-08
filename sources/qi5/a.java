package qi5;

import java.util.ServiceLoader;
import ph5.n0;

/* loaded from: classes11.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final a f337477d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(c.class, c.class.getClassLoader());
        kotlin.jvm.internal.o.d(serviceLoaderLoad);
        c cVar = (c) n0.W(serviceLoaderLoad);
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
    }
}
