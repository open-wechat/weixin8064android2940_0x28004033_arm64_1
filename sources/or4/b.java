package or4;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public abstract class b extends d {

    /* renamed from: d, reason: collision with root package name */
    public final k f321514d;

    /* renamed from: e, reason: collision with root package name */
    public e f321515e;

    public b(k kVar) {
        this.f321514d = kVar;
    }

    public Object CLIENT_CALL(String str, Object... objArr) {
        Bundle bundleC = c(objArr);
        try {
            this.f321515e.onCallback(str, bundleC, true);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.BaseClientRequest", "exception:%s", c4.c(e16));
        }
        return bundleC.get("result_key");
    }

    public Object REMOTE_CALL(String str, Object... objArr) {
        k kVar = this.f321514d;
        if (!kVar.c()) {
            kVar.a(new a(this, objArr, str));
            return null;
        }
        Bundle bundleC = c(objArr);
        kVar.b(this, str, bundleC);
        bundleC.setClassLoader(getClass().getClassLoader());
        return bundleC.get("result_key");
    }

    public Bundle c(Object... objArr) {
        Bundle bundle = new Bundle();
        int length = objArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = objArr[i16];
            if (obj instanceof Bundle) {
                bundle.putBundle("" + i16, (Bundle) objArr[i16]);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable("" + i16, (Parcelable) objArr[i16]);
            } else {
                bundle.putSerializable("" + i16, (Serializable) objArr[i16]);
            }
        }
        return bundle;
    }

    public Object[] getArgs(Bundle bundle) {
        LinkedList linkedList = new LinkedList();
        int size = bundle.size();
        for (int i16 = 0; i16 < size; i16++) {
            String str = "" + i16;
            if (bundle.containsKey(str)) {
                linkedList.add(bundle.get(str));
            }
        }
        return linkedList.toArray();
    }

    public void onCallback(String str, Bundle bundle, boolean z16) {
        Method method;
        try {
            Method[] methods = getClass().getMethods();
            int length = methods.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    method = null;
                    break;
                }
                method = methods[i16];
                if (method.getName().equalsIgnoreCase(str)) {
                    break;
                } else {
                    i16++;
                }
            }
            if (method != null) {
                if (method.isAnnotationPresent(z16 ? l.class : m.class)) {
                    Object objInvoke = method.invoke(this, getArgs(bundle));
                    if (method.getReturnType() != Void.TYPE) {
                        bundle.putSerializable("result_key", (Serializable) objInvoke);
                    }
                }
            }
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.BaseClientRequest", "exception:%s", c4.c(e16));
        }
    }
}
