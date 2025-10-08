package jm2;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final Set f281232a;

    public x() {
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        kotlin.jvm.internal.o.f(setSynchronizedSet, "synchronizedSet(...)");
        this.f281232a = setSynchronizedSet;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f281232a.iterator();
        while (it.hasNext()) {
            sb6.append(((String) it.next()) + ';');
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
