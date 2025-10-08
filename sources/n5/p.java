package n5;

import android.graphics.PointF;
import android.util.Property;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public final class p extends Property {
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return null;
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        s sVar = (s) obj;
        PointF pointF = (PointF) obj2;
        sVar.getClass();
        sVar.f308848d = pointF.x;
        sVar.f308849e = pointF.y;
        sVar.a();
    }
}
