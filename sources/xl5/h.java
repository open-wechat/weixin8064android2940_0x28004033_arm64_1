package xl5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes11.dex */
public class h implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final List f424759a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f424760b;

    /* renamed from: c, reason: collision with root package name */
    public String f424761c;

    public h(List list) {
        this.f424759a = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (objArr == null) {
            objArr = ql5.e.f338037b;
        }
        if (name.equals("supports") && Boolean.TYPE == returnType) {
            return Boolean.TRUE;
        }
        if (name.equals("unsupported") && Void.TYPE == returnType) {
            this.f424760b = true;
            return null;
        }
        boolean zEquals = name.equals("protocols");
        List list = this.f424759a;
        if (zEquals && objArr.length == 0) {
            return list;
        }
        if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                List list2 = (List) obj2;
                int size = list2.size();
                for (int i16 = 0; i16 < size; i16++) {
                    if (list.contains(list2.get(i16))) {
                        String str = (String) list2.get(i16);
                        this.f424761c = str;
                        return str;
                    }
                }
                String str2 = (String) list.get(0);
                this.f424761c = str2;
                return str2;
            }
        }
        if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
            return method.invoke(this, objArr);
        }
        this.f424761c = (String) objArr[0];
        return null;
    }
}
