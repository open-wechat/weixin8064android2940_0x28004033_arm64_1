package b33;

import d33.h;
import d33.l;
import d33.s;
import d33.t;
import i33.j;
import i33.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;
import r33.d;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f11680a = new c();

    public final List a(String bizName) {
        o.g(bizName, "bizName");
        List listT0 = n0.T0(c0.i(new r33.a(bizName), new d(bizName), new b(), new a(), new l(), new j(), new k(), new j33.c(), new j33.b()));
        if (o.b(bizName, "MagicAdBrandService") || o.b(bizName, "MagicEcsTimeline")) {
            ((ArrayList) listT0).addAll(c0.i(new s(), new t(), new d33.c(), new h(), new h33.b(), new m33.c(), new d33.o()));
        }
        return listT0;
    }
}
