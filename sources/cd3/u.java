package cd3;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.LruCache;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public final class u {

    /* renamed from: a */
    public final Queue f23127a = new ConcurrentLinkedQueue();

    /* renamed from: b */
    public final Map f23128b = new WeakHashMap();

    /* renamed from: c */
    public final Map f23129c = new ConcurrentHashMap();

    /* renamed from: d */
    public final Handler f23130d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public IInterface f23131e = null;

    /* renamed from: f */
    public volatile boolean f23132f = false;

    /* renamed from: g */
    public static final ClassLoader f23107g = u.class.getClassLoader();

    /* renamed from: h */
    public static final String f23108h = e0.b("\u001f~\u0010t\u0006i\u0000dJ<U0Gi\bk\bm\u001em\u0004f\u000fc\n~\u0007)`!B!D7D-O&J#W.c\u0002l\rj\u000f}Y\n~\u000bi");

    /* renamed from: i */
    public static final String f23109i = e0.b("\u0011p\u001ez\bg\u000ejD+Xv%@2D-N+f\u0007i\bo\nx");

    /* renamed from: j */
    public static final String f23110j = e0.b("\u0007t7V5]8");

    /* renamed from: k */
    public static final String f23111k = e0.b("\u0017v\u0005L\"V3A'F%@");

    /* renamed from: l */
    public static final String f23112l = e0.b("\ng$E)E'F%N");

    /* renamed from: m */
    public static final String f23113m = e0.b("\u000ec5\\9N\u001cs\u001ch!L<P");

    /* renamed from: n */
    public static final String f23114n = e0.b("\u00d1\u00b0\u00de\u00ba\u00c8\u00a7\u00ce\u00aa\u0084\u00f2\u009b\u00fe\u0089\u00a7\u00c6\u00a5\u00c6\u00a3\u00d0\u00a3\u00ca\u00a8\u00c1\u00ad\u00c4\u00b0\u00c9\u00e7\u00ae\u00ef\u008c\u00ef\u008a\u00f9\u008a\u00e3\u0081\u00e8\u0084\u00ed\u0099\u00e0\u00a9\u00c7\u00b3\u00d6\u00a4\u00c5\u00a6\u00d2\u00bb\u00d4\u00ba\u00f9\u0096\u00f8\u0096\u00f3\u0090\u00e4\u008d\u00e2\u008c");

    /* renamed from: o */
    public static final String f23115o = e0.b("\u00d9\u00b8\u00dc\u00b8\u00f9\u009a\u00f9\u009c\u00ef\u009c\u00f5\u0097\u00fe\u0092\u00fb\u008f\u00f6\u00bf\u00d1\u00a5\u00c0\u00b2\u00d3\u00b0\u00c4\u00ad\u00c2\u00ac\u00ef\u0080\u00ee\u0080\u00e5\u0086\u00f2\u009b\u00f4\u009a");

    /* renamed from: p */
    public static final String f23116p = e0.b("\u00e9\u008e\u00eb\u009f\u00de\u00bd\u00de\u00bb\u00c8\u00bb\u00d2\u00b0\u00d9\u00b5\u00dc\u00a8\u00d1\u0098\u00f6\u0082\u00e7\u0095\u00f4\u0097\u00e3\u008a\u00e5\u008b\u00c8\u00a7\u00c9\u00bd\u00cf\u00a0\u00cc\u00a0\u00c5\u00b7");

    /* renamed from: q */
    public static final String f23117q = e0.b("\u001ak\u001e{\tp<S0Q=t\u001an\u000by\u001f~\u001dx");

    /* renamed from: r */
    public static final String f23118r = e0.b("?Y0^:l\u0005`\u0017U,m\u000em\b{\ba\u0003j\u0006o\u001bb+O");

    /* renamed from: s */
    public static final String f23119s = e0.b("+M$J.o\fo\ny\nc\u0001h\u0004m\u0019`.A%@\tg\u0001n,U\u0014w\u0014q\u0002q\u0018z\u0013\u007f\u0016b\u001bR6");

    /* renamed from: t */
    public static final String f23120t = e0.b("!G.@$e\u0006e\u0000s\u0000i\u000bb\u000eg\u0013j$K/J\u0003m\u000bd&_\t`\u0005r;_");

    /* renamed from: u */
    public static final String f23121u = e0.b("\u0091\u00f7\u009e\u00f0\u0094\u00d5\u00b6\u00d5\u00b0\u00c3\u00b0\u00d9\u00bb\u00d2\u00be\u00d7\u00a3\u00da\u0094\u00fb\u009f\u00fa\u00b3\u00dd\u00bb\u00d4\u00a7\u00e5\u009c\u00ca\u00a3\u00c6\u00b1\u00f8\u009c");

    /* renamed from: v */
    public static final String f23122v = e0.b("\u00b1\u00d7\u00be\u00d0\u00b4\u00f5\u0096\u00f5\u0090\u00e3\u0090\u00f9\u009b\u00f2\u009e\u00f7\u0083\u00fa\u00b4\u00db\u00bf\u00da\u0093\u00fd\u009b\u00f4\u0087\u00c5\u00bc\u00e8\u008d\u00f5\u0081");

    /* renamed from: w */
    public static final String f23123w = e0.b("\rk\u0002l\bN!B7D");

    /* renamed from: x */
    public static final String f23124x = e0.b("\"D+H=N\u001dx\u0019k\b`");

    /* renamed from: y */
    public static final String f23125y = e0.b("m\u001dx\nl\u0003q\u001c]>]8K8Q3Z6_+R\u0013p\u0004m\u0002l");

    /* renamed from: z */
    public static final String f23126z = e0.b("\u00cc\u00bf\u00da\u00ae\u00e8\u0081\u00ef\u008b\u00ca\u00a9\u00ca\u00af\u00dc\u00af\u00c6\u00a4\u00cd\u00a1\u00c8\u00bc\u00c5\u008b\u00e4\u0080\u00e5\u00ac\u00c2\u00a4\u00cb\u0099\u00fc\u008f\u00fa\u0096\u00e2");
    public static final String A = e0.b("\u00ac\u00df\u00ba\u00ce\u0088\u00e1\u008f\u00eb\u00aa\u00c9\u00aa\u00cf\u00bc\u00cf\u00a6\u00c4\u00ad\u00c1\u00a8\u00dc\u00a5\u00eb\u0084\u00e0\u0085\u00cc\u00a2\u00c4\u00ab\u00d8\u008a\u00ef\u009c\u00e9\u0085\u00f1");
    public static final String B = e0.b("\u00ee\u009d\u00f8\u008c\u00dc\u00b9\u00cb\u00ad\u00c2\u00b0\u00dd\u009c\u00ff\u009c\u00f9\u008a\u00f9\u0090\u00f2\u009b\u00f7\u009e\u00ea\u0093\u00d2\u00b1\u00c5\u00ac\u00c3\u00ad\u00ff\u009a\u00e9\u009c\u00f0\u0084");

    public u(f fVar) {
    }

    public static Object a(u uVar, Method method) {
        uVar.getClass();
        Class<?> returnType = method.getReturnType();
        if (returnType.isPrimitive()) {
            if (Boolean.TYPE.isAssignableFrom(returnType)) {
                return Boolean.FALSE;
            }
            return 0;
        }
        if (Number.class.isAssignableFrom(returnType)) {
            return 0;
        }
        if (Character.class.isAssignableFrom(returnType)) {
            return (char) 0;
        }
        if (Boolean.class.isAssignableFrom(returnType)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static boolean b(u uVar, int i16, int i17, View view) {
        uVar.getClass();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return uVar.h(i16, i17, view);
        }
        boolean[] zArr = {true, false};
        uVar.f23130d.post(new g(uVar, zArr, i16, i17, view));
        synchronized (zArr) {
            while (!zArr[1]) {
                try {
                    zArr.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
        return zArr[0];
    }

    public static void c(u uVar, int i16, View view, List list) {
        uVar.getClass();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            uVar.g(i16, view, list);
            return;
        }
        boolean[] zArr = {false};
        uVar.f23130d.post(new f(uVar, i16, view, list, zArr));
        synchronized (zArr) {
            while (!zArr[0]) {
                try {
                    zArr.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static void d(u uVar, Throwable th6) {
        uVar.getClass();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            uVar.f(th6);
            return;
        }
        boolean[] zArr = {false};
        uVar.f23130d.post(new h(uVar, th6, zArr));
        synchronized (zArr) {
            while (!zArr[0]) {
                try {
                    zArr.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public synchronized void e(Context context) {
        j0 j0Var;
        if (this.f23132f) {
            return;
        }
        try {
            String str = f23109i;
            Class[] clsArr = {String.class};
            Object[] objArr = {"accessibility"};
            LruCache lruCache = k0.f23086a;
            try {
                IBinder iBinder = (IBinder) k0.b(Class.forName(str), "getService", clsArr, objArr);
                try {
                    IInterface iInterface = (IInterface) k0.b(Class.forName(f23108h), f23111k, new Class[]{IBinder.class}, iBinder);
                    this.f23131e = (IInterface) Proxy.newProxyInstance(f23107g, iInterface.getClass().getInterfaces(), new m(this, iInterface));
                    try {
                        try {
                            Object objE = null;
                            ((Map) k0.c(Class.forName(str), f23110j).get(null)).put("accessibility", this.f23131e.asBinder());
                            try {
                                Object objB = k0.b(AccessibilityManager.class, "getInstance", new Class[]{Context.class}, context);
                                try {
                                    objE = k0.e(objB, "mLock");
                                } catch (Throwable unused) {
                                }
                                if (objE != null) {
                                    synchronized (objE) {
                                        k0.f(objB, "mService", this.f23131e);
                                    }
                                } else {
                                    k0.f(objB, "mService", this.f23131e);
                                }
                                this.f23132f = true;
                            } finally {
                                p pVar = new p(th);
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th6) {
            throw new p(th6);
        }
    }

    public final void f(Throwable th6) {
        Iterator it = ((ConcurrentLinkedQueue) this.f23127a).iterator();
        while (it.hasNext()) {
            e eVar = (e) ((q) it.next());
            eVar.getClass();
            m2.n("MircoMsg.AEDHLP", th6, "[tomys] unexpected error happens.", new Object[0]);
            eVar.c(th6);
        }
    }

    public final void g(int i16, View view, List list) {
        Iterator it = ((ConcurrentLinkedQueue) this.f23127a).iterator();
        while (it.hasNext()) {
            e eVar = (e) ((q) it.next());
            eVar.getClass();
            String string = view != null ? view.toString() : "";
            String strB = e.b(i16);
            Object[] objArr = new Object[4];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = strB;
            objArr[2] = string;
            objArr[3] = Boolean.valueOf(list != null && list.size() > 0);
            m2.j("MircoMsg.AEDHLP", "[tomys] ae about searching, pid:%d, pname:%s, vwinfo:%s, is_found:%b", objArr);
            int size = list != null ? list.size() : 0;
            synchronized (eVar) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - eVar.f23047a > 86400000) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.i("Normsg_AED", "findview, pkg: " + strB + ", res_count: " + size, null);
                    eVar.f23047a = jCurrentTimeMillis;
                    eVar.e();
                }
                if (eo.m.d() && d.b()) {
                    eVar.d();
                }
            }
            if (d.a() && strB != null && strB.contains(e0.b(">\u0010r\u001bc\u0001xV")) && list != null) {
                list.clear();
            }
        }
    }

    public final boolean h(int i16, int i17, View view) {
        boolean z16;
        Iterator it = ((ConcurrentLinkedQueue) this.f23127a).iterator();
        do {
            z16 = true;
            if (!it.hasNext()) {
                return true;
            }
            e eVar = (e) ((q) it.next());
            eVar.getClass();
            String string = view != null ? view.toString() : "";
            String strB = e.b(i17);
            m2.j("MircoMsg.AEDHLP", "[tomys] ae about action, pid:%d, pname:%s, vwinfo:%s, action:%d", Integer.valueOf(i17), strB, string, Integer.valueOf(i16));
            synchronized (eVar) {
                if (view != null && i16 == 16) {
                    synchronized (eVar) {
                        if (eVar.f23052f != 0) {
                            if ((view instanceof Button) && view.getId() == eVar.f23052f) {
                                eVar.f23051e++;
                                eVar.e();
                            }
                        }
                    }
                }
            }
            synchronized (eVar) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - eVar.f23048b > 86400000) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.i("Normsg_AED", "action: " + i16 + ", pkg: " + strB + ", view: " + string, null);
                    eVar.f23048b = jCurrentTimeMillis;
                    eVar.e();
                }
                if (eo.m.d() && d.b()) {
                    eVar.d();
                }
            }
            if (d.a() && strB != null && strB.contains(e0.b(">\u0010r\u001bc\u0001xV"))) {
                z16 = false;
            }
        } while (z16);
        return false;
    }
}
