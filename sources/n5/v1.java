package n5;

import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class v1 extends Property {
    @Override // android.util.Property
    public Object get(Object obj) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        return g4.z0.a((View) obj);
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.z0.c((View) obj, (Rect) obj2);
    }
}
