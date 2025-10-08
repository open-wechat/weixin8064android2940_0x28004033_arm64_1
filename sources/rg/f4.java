package rg;

import android.app.Activity;
import android.content.Context;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final f4 f345282d = new f4();

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException {
        Field field;
        k4 k4Var = k4.f345325a;
        Iterator it = ((Map) k4.f345331g.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) ((Map.Entry) it.next()).getValue();
            Context context = (Context) ((WeakReference) lVar.f319907d).get();
            ViewTreeObserver viewTreeObserver = (ViewTreeObserver) ((WeakReference) lVar.f319908e).get();
            if ((context instanceof Activity) && viewTreeObserver != null && ((Activity) context).isFinishing()) {
                k4 k4Var2 = k4.f345325a;
                for (Map.Entry entry : ((HashMap) k4.f345330f.getValue()).entrySet()) {
                    String str = (String) entry.getKey();
                    Object obj = ((Field) entry.getValue()).get(viewTreeObserver);
                    Object obj2 = (obj == null || (obj instanceof List) || (field = k4.f345329e) == null) ? null : field.get(obj);
                    if (obj != null) {
                        e4 e4Var = new e4(context, viewTreeObserver, str);
                        if ((obj instanceof List) && (!((Collection) obj).isEmpty())) {
                            e4Var.invoke(obj);
                        }
                        if ((obj2 instanceof List) && (!((Collection) obj2).isEmpty())) {
                            e4Var.invoke(obj2);
                        }
                    }
                }
            }
        }
    }
}
