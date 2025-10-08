package xc;

import java.util.Map;

/* loaded from: classes8.dex */
public abstract class a implements l21.a {
    @Override // l21.a
    public void c(String str, Map map, l21.c cVar) {
        d(str, cVar);
    }

    public abstract void d(String str, l21.c cVar);

    public boolean equals(Object obj) {
        if (!(obj instanceof l21.a)) {
            return false;
        }
        if (key().equalsIgnoreCase(((l21.a) obj).key())) {
            return true;
        }
        return super.equals(obj);
    }
}
