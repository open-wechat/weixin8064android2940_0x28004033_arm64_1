package s9;

import android.util.Property;

/* loaded from: classes12.dex */
public class h extends Property {

    /* renamed from: a, reason: collision with root package name */
    public static final Property f354039a = new h("circularRevealScrimColor");

    public h(String str) {
        super(Integer.class, str);
    }

    @Override // android.util.Property
    public Object get(Object obj) {
        return Integer.valueOf(((j) obj).getCircularRevealScrimColor());
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) {
        ((j) obj).setCircularRevealScrimColor(((Integer) obj2).intValue());
    }
}
