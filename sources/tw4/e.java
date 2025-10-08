package tw4;

import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes9.dex */
public class e implements InvocationHandler {

    /* renamed from: a */
    public WeakReference f367611a;

    public e(b bVar) {
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        WeakReference weakReference = this.f367611a;
        if (weakReference == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActivityUtil", "swipe invoke fail, callbackRef NULL!", null);
            return null;
        }
        d dVar = (d) weakReference.get();
        if (dVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActivityUtil", "swipe invoke fail, callback NULL!", null);
            return null;
        }
        boolean zBooleanValue = false;
        if (objArr != null && objArr.length > 0) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Boolean) {
                zBooleanValue = ((Boolean) obj2).booleanValue();
            }
        }
        dVar.onComplete(zBooleanValue);
        return null;
    }
}
