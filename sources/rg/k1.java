package rg;

import android.os.Looper;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes11.dex */
public final class k1 extends d {

    /* renamed from: n */
    public static final boolean f345319n = ((Boolean) p2.f345367b.getValue()).booleanValue();

    /* renamed from: l */
    public final oh5.g f345320l;

    /* renamed from: m */
    public final oh5.g f345321m;

    public k1() {
        oh5.i iVar = oh5.i.f319903d;
        this.f345320l = oh5.h.b(iVar, j1.f345315d);
        oh5.h.b(iVar, new h1(this));
        this.f345321m = oh5.h.b(iVar, new i1(this));
    }

    public static final void y(k1 k1Var, g1 g1Var) {
        Map map = (Map) ((ThreadLocal) k1Var.f345320l.getValue()).get();
        g1 g1Var2 = map != null ? (g1) map.remove(Integer.valueOf(g1Var.f345293e)) : null;
        if (g1Var2 != null) {
            k1Var.w(g1Var2.a(), g1Var2.f345293e);
        }
    }

    public static final void z(k1 k1Var, g1 g1Var) {
        ThreadLocal threadLocal = (ThreadLocal) k1Var.f345320l.getValue();
        Object linkedHashMap = threadLocal.get();
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            threadLocal.set(linkedHashMap);
        }
        ((Map) linkedHashMap).put(Integer.valueOf(g1Var.f345293e), g1Var);
        k1Var.x(g1Var.a(), g1Var.f345293e);
    }

    public final boolean A() {
        List list = this.f436284a.f423264d.f423233w;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        if (list.size() != 1) {
            return false;
        }
        String lowerCase = ((String) list.get(0)).toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        return kotlin.jvm.internal.o.b(lowerCase, FlattProperty.PROC_ALL);
    }

    public final boolean B() {
        Collection collection = this.f436284a.f423264d.f423233w;
        if (collection == null) {
            collection = ph5.p0.f327427d;
        }
        if (!collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                if (kotlin.jvm.internal.o.b(lowerCase, FlattProperty.PROC_MM)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // yg.a, yg.e3
    public void a(boolean z16) {
        super.a(z16);
    }

    @Override // yg.e3
    public int b() {
        return 0;
    }

    @Override // rg.d, yg.g, yg.a, yg.e3
    public void c() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> cls;
        String message;
        boolean z16 = f345319n;
        super.c();
        if (!wi.a.f392163a) {
            try {
                wi.a.f392163a = true;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ArtReflectExemptions", th6, "unseal failed", new Object[0]);
            }
        }
        a1 a1Var = (a1) this.f345321m.getValue();
        a1Var.getClass();
        try {
            Object objA = a1Var.a();
            Class<?> cls2 = Class.forName("android.os.Looper$Observer");
            wi.d.f392164a.a(Looper.class, "setObserver", new Class[]{cls2}).invoke(null, Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new z0(objA, a1Var.f345227a, cls2)));
        } catch (Throwable th7) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.LooperTaskMonitorFeatureKt", th7, "hook Looper.Observer failed", new Object[0]);
            if (z16) {
                zn.a.a(1, "errHookLooper", th7, null, "setObserver", th7.getMessage());
            }
        }
        if (!wi.a.f392163a) {
            try {
                wi.a.f392163a = true;
            } catch (Throwable th8) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ArtReflectExemptions", th8, "unseal failed", new Object[0]);
            }
        }
        kotlin.jvm.internal.o.f(this.f436284a.d(), "getContext(...)");
        p2 p2Var = p2.f345366a;
        p2Var.a(b0.f345237f);
        k4 k4Var = k4.f345325a;
        kotlin.jvm.internal.o.f(this.f436284a.d(), "getContext(...)");
        p2Var.a(t3.f345403f);
        try {
            cls = Class.forName("android.view.ViewTreeObserver$CopyOnWriteArray");
            try {
                try {
                    Field declaredField = Class.class.getDeclaredField("accessFlags");
                    declaredField.setAccessible(true);
                    declaredField.setInt(cls, (declaredField.getInt(cls) & (-3)) | 1);
                    String.valueOf(declaredField.getInt(cls));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("Matrix.MatrixReportUtils", e16, "modifyAndGetClassAccessFlags failed", new Object[0]);
                    e16.getMessage();
                }
                k4.f345326b = cls;
                AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new c4());
            } catch (Throwable th9) {
                th = th9;
                com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.TraversalTracker", th, "buildErr: " + th.getMessage(), new Object[0]);
                if (z16) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (cls != null) {
                        try {
                            Field declaredField2 = Class.class.getDeclaredField("accessFlags");
                            declaredField2.setAccessible(true);
                            declaredField2.setInt(cls, (declaredField2.getInt(cls) & (-3)) | 1);
                            message = String.valueOf(declaredField2.getInt(cls));
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.n("Matrix.MatrixReportUtils", e17, "modifyAndGetClassAccessFlags failed", new Object[0]);
                            message = e17.getMessage();
                            if (message == null) {
                                message = e17.getClass().getName();
                            }
                        }
                        linkedHashMap.put("accessFlags", message);
                    }
                    zn.a.a(1, "errTrackTraversal", th, linkedHashMap, "build");
                }
                t tVar = t.f345391a;
                kotlin.jvm.internal.o.f(this.f436284a.d(), "getContext(...)");
                p2.f345366a.a(g.f345283f);
                tVar.a(null);
            }
        } catch (Throwable th10) {
            th = th10;
            cls = null;
        }
        t tVar2 = t.f345391a;
        kotlin.jvm.internal.o.f(this.f436284a.d(), "getContext(...)");
        p2.f345366a.a(g.f345283f);
        tVar2.a(null);
    }

    @Override // yg.g, yg.a, yg.e3
    public void e() {
        super.e();
    }

    @Override // yg.g, yg.a
    public String i() {
        return "Matrix.battery.LooperTaskMonitorFeatureKt";
    }

    @Override // rg.d, yg.g
    public boolean t(yg.o2 delta) {
        kotlin.jvm.internal.o.g(delta, "delta");
        super.t(delta);
        return delta.f436477d > 10;
    }
}
