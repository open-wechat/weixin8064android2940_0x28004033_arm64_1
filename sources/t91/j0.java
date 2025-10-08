package t91;

import com.tencent.mm.plugin.appbrand.appstorage.f2;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class j0 implements InvocationHandler {

    /* renamed from: a */
    public final f2 f362654a;

    /* renamed from: b */
    public final t1 f362655b;

    public j0(String str) {
        i3 i3Var;
        LinkedList linkedList = new LinkedList();
        String uin = rj.v.a(rg0.m.i());
        kotlin.jvm.internal.o.g(uin, "uin");
        if (str == null || str.length() == 0) {
            i3Var = new i3(com.tencent.mm.plugin.appbrand.jsapi.file.f2.g(uin, "magicbrushframedata"), "wxfile://magicbrushframedata");
            i3Var.f71819f = 10485760L;
        } else {
            i3Var = new i3((String) new r91.a(uin, str).invoke(), "wxfile://magicbrushframedata");
            i3Var.f71819f = 10485760L;
        }
        linkedList.add(i3Var);
        this.f362654a = new f2(linkedList);
        this.f362655b = (t1) Proxy.newProxyInstance(j0.class.getClassLoader(), new Class[]{t1.class}, this);
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        if (objArr != null && objArr.length >= 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof String) {
                String strI = k1.i((String) obj2);
                if (!strI.startsWith("wxfile://")) {
                    objArr[0] = "wxfile://magicbrushframedata/".concat(strI);
                }
            }
        }
        return method.invoke(this.f362654a, objArr);
    }
}
