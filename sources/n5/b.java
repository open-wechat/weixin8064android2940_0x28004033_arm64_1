package n5;

import android.graphics.PointF;
import android.util.Property;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes15.dex */
public final class b extends Property {
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return null;
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        j jVar = (j) obj;
        PointF pointF = (PointF) obj2;
        jVar.getClass();
        jVar.f308795a = Math.round(pointF.x);
        int iRound = Math.round(pointF.y);
        jVar.f308796b = iRound;
        int i16 = jVar.f308800f + 1;
        jVar.f308800f = i16;
        if (i16 == jVar.f308801g) {
            w1.b(jVar.f308799e, jVar.f308795a, iRound, jVar.f308797c, jVar.f308798d);
            jVar.f308800f = 0;
            jVar.f308801g = 0;
        }
    }
}
