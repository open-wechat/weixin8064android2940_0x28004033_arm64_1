package vr0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.h2;
import wr0.o;
import wr0.p;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a */
    public static final h f385616a = new h();

    /* renamed from: b */
    public static final HashMap f385617b = new HashMap();

    public final e1 a(List imageList, p scene, o oVar, Map map) {
        kotlin.jvm.internal.o.g(imageList, "imageList");
        kotlin.jvm.internal.o.g(scene, "scene");
        return kotlinx.coroutines.l.b(h2.f293122d, null, null, new f(imageList, scene, map, oVar, null), 3, null);
    }

    public final e1 b(List imageList, p scene, o oVar) {
        kotlin.jvm.internal.o.g(imageList, "imageList");
        kotlin.jvm.internal.o.g(scene, "scene");
        return kotlinx.coroutines.l.b(h2.f293122d, null, null, new g(imageList, scene, oVar, null), 3, null);
    }
}
