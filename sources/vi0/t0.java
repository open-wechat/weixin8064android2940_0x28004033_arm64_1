package vi0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class t0 {

    /* renamed from: e */
    public static boolean f382088e;

    /* renamed from: a */
    public static final t0 f382084a = new t0();

    /* renamed from: b */
    public static final String f382085b = vj0.b.h() + "live/filters";

    /* renamed from: c */
    public static final String f382086c = vj0.b.h() + "live/filters_v000";

    /* renamed from: d */
    public static final kotlinx.coroutines.sync.d f382087d = kotlinx.coroutines.sync.l.a(false, 1, null);

    /* renamed from: f */
    public static String f382089f = oa.b.ORIGIN;

    /* renamed from: g */
    public static final List f382090g = new ArrayList();

    /* renamed from: h */
    public static String f382091h = "";

    /* renamed from: i */
    public static String f382092i = "";

    /* renamed from: j */
    public static final oh5.g f382093j = oh5.h.a(s0.f382082d);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0013  */
    /* JADX WARN: Type inference failed for: r8v0, types: [vi0.h0] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.lang.Boolean, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(vi0.h0 r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vi0.t0.a(vi0.h0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i0 b(String id6) {
        Object next;
        kotlin.jvm.internal.o.g(id6, "id");
        Iterator it = f382090g.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((i0) next).f382021a, id6)) {
                break;
            }
        }
        return (i0) next;
    }

    public final List c() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) f382090g).iterator();
        while (it.hasNext()) {
            i0 i0Var = (i0) it.next();
            arrayList.add(new i0(i0Var.f382021a, i0Var.f382022b, i0Var.f382023c, i0Var.f382024d, i0Var.f382025e, i0Var.f382026f, i0Var.f382027g, i0Var.f382028h));
        }
        return arrayList;
    }

    public final boolean d() {
        Iterator it = c().iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            if (d.f381963a.c(b.f381952g, ((i0) it.next()).f382027g)) {
                z16 = true;
            }
        }
        return z16;
    }

    public final void e(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        ((r4) ((oh5.n) f382093j).getValue()).putString(rg0.j1.b().h() + "_select_which", key);
    }

    public final void f(String key, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        ((r4) ((oh5.n) f382093j).getValue()).putInt(rg0.j1.b().h() + "_filter_value_" + key, i16);
    }

    public final void g(String resUrl, String resMd5) {
        kotlin.jvm.internal.o.g(resUrl, "resUrl");
        kotlin.jvm.internal.o.g(resMd5, "resMd5");
        f382091h = resUrl;
        f382092i = resMd5;
        m2.j("LiveCore.LiveFilterUtil", "#updateResUrl resUrl=" + resUrl + " resMd5=" + resMd5, null);
    }
}
