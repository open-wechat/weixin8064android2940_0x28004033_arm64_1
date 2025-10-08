package n5;

import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public final class f extends Property {
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return null;
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View view = (View) obj;
        PointF pointF = (PointF) obj2;
        int iRound = Math.round(pointF.x);
        int iRound2 = Math.round(pointF.y);
        w1.b(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
    }
}
