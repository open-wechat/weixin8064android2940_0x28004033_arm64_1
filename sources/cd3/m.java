package cd3;

import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.util.LruCache;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public final class m extends o {

    /* renamed from: c, reason: collision with root package name */
    public final InvocationHandler f23093c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f23094d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(u uVar, IInterface iInterface) {
        super(uVar, iInterface);
        this.f23094d = uVar;
        this.f23093c = new l(this);
    }

    @Override // cd3.o
    public IBinder a() {
        return (IBinder) Proxy.newProxyInstance(u.f23107g, new Class[]{IBinder.class}, this.f23093c);
    }

    @Override // cd3.o, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        j0 j0Var;
        if (u.f23115o.equals(method.getName()) && objArr != null && objArr.length >= 2) {
            Object obj2 = objArr[1];
            try {
                String str = u.f23114n;
                LruCache lruCache = k0.f23086a;
                try {
                    if (!Class.forName(str).isAssignableFrom(obj2.getClass())) {
                        throw new IllegalStateException("mismatched conn class: " + obj2.getClass() + ", give up intercepting.");
                    }
                    WeakReference weakReference = (WeakReference) k0.e(obj2, u.f23113m);
                    Object obj3 = weakReference.get();
                    if (obj3 == null) {
                        m2.e("MicroMsg.AED", "lost viewRootImpl instance, give up intercepting.", null);
                    } else {
                        Object objE = k0.e(k0.a(obj3, u.f23116p, null, new Object[0]), "mHandler");
                        String str2 = u.f23112l;
                        Handler.Callback callback = (Handler.Callback) k0.e(objE, str2);
                        if (!(callback instanceof k)) {
                            k0.f(objE, str2, new k(this.f23094d, obj3, callback));
                        }
                        synchronized (this.f23094d.f23128b) {
                            IBinder iBinder = (IBinder) ((WeakHashMap) this.f23094d.f23128b).get(obj3);
                            if (iBinder == null) {
                                i iVar = new i(this.f23094d, weakReference.get(), ((IInterface) obj2).asBinder());
                                ((WeakHashMap) this.f23094d.f23128b).put(obj3, iVar);
                                iBinder = iVar;
                            }
                            try {
                                objArr[1] = (IInterface) k0.b(Class.forName(str + "$Stub"), "asInterface", new Class[]{IBinder.class}, iBinder);
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.AED", th6, "unexpected exception.", new Object[0]);
                u.d(this.f23094d, th6);
                objArr[1] = obj2;
            }
        }
        return super.invoke(obj, method, objArr);
    }
}
