package ic;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final Map f269234a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f269235b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public Class f269236c;

    public void a() throws SecurityException {
        for (Method method : this.f269236c.getMethods()) {
            Annotation annotation = method.getAnnotation(b.class);
            if (annotation != null) {
                b bVar = (b) annotation;
                e eVar = new e(this);
                eVar.f269230a = method;
                if (bVar.returnType() != null && bVar.returnType() != h.class) {
                    eVar.f269233d = bVar.returnType();
                }
                if (bVar.uiThread()) {
                    if (bVar.isReturnBuffer()) {
                        eVar.f269231b = Boolean.TRUE;
                    } else {
                        eVar.f269231b = Boolean.FALSE;
                    }
                    ((HashMap) this.f269235b).put(method.getName(), eVar);
                } else {
                    ((HashMap) this.f269234a).put(method.getName(), eVar);
                }
            }
        }
    }
}
