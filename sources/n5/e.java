package n5;

import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public final class e extends Property {
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return null;
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view = (View) obj;
        PointF pointF = (PointF) obj2;
        w1.b(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
    }
}
