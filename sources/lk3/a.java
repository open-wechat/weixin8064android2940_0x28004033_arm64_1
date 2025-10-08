package lk3;

import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import ph5.r0;

/* loaded from: classes8.dex */
public abstract class a implements c {
    public Set a() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Set setB = b();
        HashSet hashSet = new HashSet(c());
        Iterator it = setB.iterator();
        while (it.hasNext()) {
            Object objNewInstance = ((Class) it.next()).getConstructors()[0].newInstance(new Object[0]);
            if (objNewInstance instanceof c) {
                hashSet.addAll(((a) ((c) objNewInstance)).a());
            }
        }
        return hashSet;
    }

    public Set b() {
        return r0.f327433d;
    }

    public Set c() {
        return r0.f327433d;
    }
}
