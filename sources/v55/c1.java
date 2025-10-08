package v55;

import com.tencent.mm.app.g5;
import com.tencent.mm.app.h5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class c1 {

    /* renamed from: a */
    public static final c1 f378898a;

    /* renamed from: b */
    public static final HashMap f378899b;

    /* renamed from: c */
    public static r4 f378900c;

    /* renamed from: d */
    public static final AtomicBoolean f378901d;

    /* renamed from: e */
    public static final oh5.g f378902e;

    /* renamed from: f */
    public static final oh5.g f378903f;

    static {
        c1 c1Var = new c1();
        f378898a = c1Var;
        f378899b = new HashMap();
        f378901d = new AtomicBoolean(false);
        f378902e = oh5.h.a(z0.f379117d);
        f378903f = oh5.h.a(y0.f379116d);
        if (h5.a(a3.f181960a).f50855g == g5.ISOLATED) {
            return;
        }
        final a1 a1Var = a1.f378878d;
        if (c1Var.a()) {
            a1Var.invoke();
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable(a1Var) { // from class: v55.b1

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f378889d;

                {
                    kotlin.jvm.internal.o.g(a1Var, "function");
                    this.f378889d = a1Var;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f378889d.invoke();
                }
            }, "RepairerConfigThread");
        }
    }

    public final boolean a() {
        return ((Boolean) f378903f.getValue()).booleanValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object b(String key, Object defaultValue) {
        r4 r4Var;
        r4 r4Var2;
        r4 r4Var3;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        HashMap map = f378899b;
        if (map.containsKey(key)) {
            Object obj = map.get(key);
            return obj == null ? defaultValue : obj;
        }
        r4 r4Var4 = f378900c;
        boolean z16 = false;
        if (r4Var4 != null && r4Var4.f(key)) {
            z16 = true;
        }
        if (z16) {
            List listB0 = wk5.n0.b0(key, new String[]{"_"}, false, 0, 6, null);
            String str = (String) listB0.get(listB0.size() - 1);
            switch (str.hashCode()) {
                case -1808118735:
                    if (str.equals("String")) {
                        r4 r4Var5 = f378900c;
                        String strT = r4Var5 != null ? r4Var5.t(key, (String) defaultValue) : null;
                        if (strT != null) {
                            defaultValue = strT;
                            break;
                        }
                    }
                    break;
                case 73679:
                    if (str.equals("Int") && (r4Var = f378900c) != null) {
                        defaultValue = Integer.valueOf(r4Var.n(key, ((Integer) defaultValue).intValue()));
                        break;
                    }
                    break;
                case 2374300:
                    if (str.equals("Long") && (r4Var2 = f378900c) != null) {
                        defaultValue = Long.valueOf(r4Var2.p(key, ((Long) defaultValue).longValue()));
                        break;
                    }
                    break;
                case 67973692:
                    if (str.equals("Float") && (r4Var3 = f378900c) != null) {
                        defaultValue = Float.valueOf(r4Var3.l(key, ((Float) defaultValue).floatValue()));
                        break;
                    }
                    break;
            }
            map.put(key, defaultValue);
        }
        return defaultValue;
    }

    public final Object c(ur4.d keyObj) {
        kotlin.jvm.internal.o.g(keyObj, "keyObj");
        return b(keyObj.k(), keyObj.h());
    }

    public final Object d(y key, Object defaultValue) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        return b(key.name(), defaultValue);
    }

    public final float e(ur4.d keyObj) {
        kotlin.jvm.internal.o.g(keyObj, "keyObj");
        Object objB = b(keyObj.k(), keyObj.h());
        kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objB).floatValue();
    }

    public final float f(y key, float f16) {
        kotlin.jvm.internal.o.g(key, "key");
        Object objD = d(key, Float.valueOf(f16));
        kotlin.jvm.internal.o.e(objD, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objD).floatValue();
    }

    public final int g(ur4.d keyObj) {
        kotlin.jvm.internal.o.g(keyObj, "keyObj");
        Object objB = b(keyObj.k(), keyObj.h());
        kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objB).intValue();
    }

    public final int h(ur4.d keyObj, int i16) {
        kotlin.jvm.internal.o.g(keyObj, "keyObj");
        Object objB = b(keyObj.k(), Integer.valueOf(i16));
        kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objB).intValue();
    }

    public final int i(y key, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        Object objD = d(key, Integer.valueOf(i16));
        kotlin.jvm.internal.o.e(objD, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objD).intValue();
    }

    public final long j(ur4.d keyObj) {
        kotlin.jvm.internal.o.g(keyObj, "keyObj");
        Object objB = b(keyObj.k(), keyObj.h());
        kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objB).longValue();
    }

    public final String k(ur4.d keyObj) {
        kotlin.jvm.internal.o.g(keyObj, "keyObj");
        Object objB = b(keyObj.k(), keyObj.h());
        kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type kotlin.String");
        return (String) objB;
    }

    public final String l(y key, String defaultValue) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        Object objD = d(key, defaultValue);
        kotlin.jvm.internal.o.e(objD, "null cannot be cast to non-null type kotlin.String");
        return (String) objD;
    }

    public final int m(ur4.d keyObj) {
        kotlin.jvm.internal.o.g(keyObj, "keyObj");
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        boolean z16 = true;
        if (!(i16 == 788529167 || i16 == 788529166) && !vs4.c.a()) {
            z16 = false;
        }
        if (z16) {
            String str = "ValueStrategy_" + keyObj.k();
            HashMap map = f378899b;
            if (map.containsKey(str)) {
                Object obj = map.get(str);
                if (obj == null) {
                    obj = 0;
                }
                return ((Integer) obj).intValue();
            }
            r4 r4Var = f378900c;
            iN = r4Var != null ? r4Var.n(str, 0) : 0;
            map.put(str, Integer.valueOf(iN));
        }
        return iN;
    }

    public final void n(t0 listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        if (f378901d.get()) {
            return;
        }
        ((ConcurrentLinkedDeque) ((oh5.n) f378902e).getValue()).add(new WeakReference(listener));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void o(String key, Object value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        String str = (String) wk5.n0.b0(key, new String[]{"_"}, false, 0, 6, null).get(r0.size() - 1);
        int iHashCode = str.hashCode();
        HashMap map = f378899b;
        switch (iHashCode) {
            case -1808118735:
                if (str.equals("String")) {
                    r4 r4Var = f378900c;
                    if (r4Var != null) {
                        r4Var.A(key, (String) value);
                    }
                    map.put(key, value);
                    break;
                }
                break;
            case 73679:
                if (str.equals("Int")) {
                    r4 r4Var2 = f378900c;
                    if (r4Var2 != null) {
                        r4Var2.x(key, ((Integer) value).intValue());
                    }
                    map.put(key, value);
                    break;
                }
                break;
            case 2374300:
                if (str.equals("Long")) {
                    r4 r4Var3 = f378900c;
                    if (r4Var3 != null) {
                        r4Var3.y(key, ((Long) value).longValue());
                    }
                    map.put(key, value);
                    break;
                }
                break;
            case 67973692:
                if (str.equals("Float")) {
                    r4 r4Var4 = f378900c;
                    if (r4Var4 != null) {
                        r4Var4.w(key, ((Float) value).floatValue());
                    }
                    map.put(key, value);
                    break;
                }
                break;
        }
    }

    public final void p(y key, Object value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        o(key.name(), value);
    }

    public final void q(ur4.d keyObj, int i16) {
        kotlin.jvm.internal.o.g(keyObj, "keyObj");
        String str = "ValueStrategy_" + keyObj.k();
        f378899b.put(str, Integer.valueOf(i16));
        r4 r4Var = f378900c;
        if (r4Var != null) {
            r4Var.x(str, i16);
        }
    }
}
