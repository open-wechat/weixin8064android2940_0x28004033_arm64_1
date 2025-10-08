package n5;

import android.util.Property;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public final class o extends Property {
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return null;
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        s sVar = (s) obj;
        float[] fArr = (float[]) obj2;
        sVar.getClass();
        System.arraycopy(fArr, 0, sVar.f308847c, 0, fArr.length);
        sVar.a();
    }
}
