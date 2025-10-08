package vr0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.c1;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    public static final b f385589a = new b();

    /* renamed from: b */
    public static final Map f385590b = c1.k(new oh5.l(a.f385586d, new ArrayList()), new oh5.l(a.f385587e, new ArrayList()));

    public final void a(a scene, di5.a listener) {
        o.g(scene, "scene");
        o.g(listener, "listener");
        synchronized (this) {
            List list = (List) ((LinkedHashMap) f385590b).get(scene);
            if (list != null) {
                list.add(listener);
            }
        }
    }

    public final void b(di5.a listener) {
        o.g(listener, "listener");
        synchronized (this) {
            for (a aVar : a.values()) {
                List list = (List) ((LinkedHashMap) f385590b).get(aVar);
                if (list != null) {
                    list.remove(listener);
                }
            }
        }
    }
}
