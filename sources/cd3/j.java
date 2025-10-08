package cd3;

import android.os.IInterface;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class j extends o {

    /* renamed from: c */
    public final /* synthetic */ Integer f23080c;

    /* renamed from: d */
    public final /* synthetic */ View f23081d;

    /* renamed from: e */
    public final /* synthetic */ k f23082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, IInterface iInterface, Integer num, View view) {
        super(kVar.f23085f, iInterface);
        this.f23082e = kVar;
        this.f23080c = num;
        this.f23081d = view;
    }

    @Override // cd3.o, java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        boolean zEquals = u.f23126z.equals(name);
        View view = this.f23081d;
        Integer num = this.f23080c;
        k kVar = this.f23082e;
        if (zEquals) {
            ArrayList arrayList = new ArrayList();
            Object obj2 = objArr[0];
            if (obj2 != null) {
                arrayList.add((AccessibilityNodeInfo) obj2);
            }
            u.c(kVar.f23085f, num.intValue(), view, arrayList);
            if (arrayList.isEmpty()) {
                objArr[0] = null;
            } else {
                objArr[0] = arrayList.get(0);
            }
        } else if (u.A.equals(name)) {
            List arrayList2 = (List) objArr[0];
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            u.c(kVar.f23085f, num.intValue(), view, arrayList2);
        }
        return super.invoke(obj, method, objArr);
    }
}
