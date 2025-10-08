package tg;

import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import java.lang.reflect.Field;
import java.util.Comparator;
import kotlin.jvm.internal.i0;

/* loaded from: classes11.dex */
public final class g implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) throws IllegalAccessException, InstantiationException, SecurityException {
        Field field = (Field) obj;
        field.setAccessible(true);
        FlattProperty flattProperty = (FlattProperty) field.getAnnotation(FlattProperty.class);
        com.tencent.matrix.battery.accumulate.persist.a aVar = com.tencent.matrix.battery.accumulate.persist.a.f33966a;
        aVar.a(field, flattProperty != null ? i0.a(flattProperty.type()) : null);
        kotlin.jvm.internal.o.d(flattProperty);
        Integer numValueOf = Integer.valueOf(flattProperty.index());
        Field field2 = (Field) obj2;
        field2.setAccessible(true);
        FlattProperty flattProperty2 = (FlattProperty) field2.getAnnotation(FlattProperty.class);
        aVar.a(field2, flattProperty2 != null ? i0.a(flattProperty2.type()) : null);
        kotlin.jvm.internal.o.d(flattProperty2);
        return rh5.a.b(numValueOf, Integer.valueOf(flattProperty2.index()));
    }
}
