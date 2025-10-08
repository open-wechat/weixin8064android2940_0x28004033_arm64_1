package ct4;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f f205959d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(1);
        this.f205959d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws SecurityException {
        z state = (z) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof w)) {
            System.currentTimeMillis();
            f fVar = this.f205959d;
            Method[] declaredMethods = fVar.getClass().getDeclaredMethods();
            kotlin.jvm.internal.o.f(declaredMethods, "getDeclaredMethods(...)");
            int length = declaredMethods.length;
            int i16 = 0;
            while (true) {
                oh5.g gVar = fVar.f205964b;
                if (i16 < length) {
                    Method method = declaredMethods[i16];
                    if (method.isAnnotationPresent(dt4.a.class) && method.getParameterTypes().length == 2) {
                        Class<?> cls = method.getParameterTypes()[0];
                        Class<?> cls2 = method.getParameterTypes()[1];
                        Class<?> returnType = method.getReturnType();
                        if (!z.class.isAssignableFrom(cls) || kotlin.jvm.internal.o.b(ft4.b.class, cls2) || !ft4.b.class.isAssignableFrom(cls2) || !ft4.b.class.isAssignableFrom(returnType)) {
                            break;
                        }
                        ((HashMap) ((oh5.n) gVar).getValue()).put(cls2.getName(), method);
                    }
                    i16++;
                } else {
                    System.currentTimeMillis();
                    HashMap map = (HashMap) ((oh5.n) gVar).getValue();
                    ArrayList arrayList = new ArrayList(map.size());
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) ((Map.Entry) it.next()).getValue()).getName());
                    }
                    arrayList.toString();
                }
            }
            throw new RuntimeException("Invalid Flow Method Define, Must like public BaseStateAction flowMethod(DemoAction demoAction)");
        }
        return oh5.f0.f319900a;
    }
}
