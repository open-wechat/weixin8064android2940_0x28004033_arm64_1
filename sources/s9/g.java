package s9;

import android.util.Property;

/* loaded from: classes12.dex */
public class g extends Property {

    /* renamed from: a, reason: collision with root package name */
    public static final Property f354038a = new g("circularReveal");

    public g(String str) {
        super(i.class, str);
    }

    @Override // android.util.Property
    public Object get(Object obj) {
        return ((j) obj).getRevealInfo();
    }

    @Override // android.util.Property
    public void set(Object obj, Object obj2) {
        ((j) obj).setRevealInfo((i) obj2);
    }
}
