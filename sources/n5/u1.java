package n5;

import android.util.Property;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public final class u1 extends Property {
    @Override // android.util.Property
    public Object get(Object obj) {
        return Float.valueOf(w1.f308875a.a((View) obj));
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        w1.c((View) obj, ((Float) obj2).floatValue());
    }
}
