package jk5;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import wk5.n0;

/* loaded from: classes14.dex */
public class u implements c0 {

    /* renamed from: d */
    public static final String f280824d = n0.o0(u.class.getCanonicalName(), ".", "");

    /* renamed from: e */
    public static final c0 f280825e = new d("NO_LOCKS", k.f280808a, c.f280804b);

    /* renamed from: a */
    public final z f280826a;

    /* renamed from: b */
    public final k f280827b;

    /* renamed from: c */
    public final String f280828c;

    public u(String str, k kVar, z zVar) {
        if (str == null) {
            a(4);
            throw null;
        }
        if (kVar == null) {
            a(5);
            throw null;
        }
        if (zVar == null) {
            a(6);
            throw null;
        }
        this.f280826a = zVar;
        this.f280827b = kVar;
        this.f280828c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(int r13) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk5.u.a(int):void");
    }

    public static Throwable g(Throwable th6) {
        if (th6 == null) {
            a(36);
            throw null;
        }
        StackTraceElement[] stackTrace = th6.getStackTrace();
        int length = stackTrace.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                i16 = -1;
                break;
            }
            if (!stackTrace[i16].getClassName().startsWith(f280824d)) {
                break;
            }
            i16++;
        }
        List listSubList = Arrays.asList(stackTrace).subList(i16, length);
        th6.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
        return th6;
    }

    public x b(di5.a aVar) {
        if (aVar != null) {
            return new o(this, aVar);
        }
        a(23);
        throw null;
    }

    public v c(di5.l lVar) {
        if (lVar != null) {
            return new r(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
        }
        a(9);
        throw null;
    }

    public w d(di5.l lVar) {
        if (lVar != null) {
            return new q(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
        }
        a(19);
        throw null;
    }

    public y e(di5.a aVar) {
        if (aVar != null) {
            return new m(this, aVar);
        }
        a(30);
        throw null;
    }

    public t f(String str, Object obj) {
        String str2;
        if (str == null) {
            a(35);
            throw null;
        }
        StringBuilder sb6 = new StringBuilder("Recursion detected ");
        sb6.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb6.append(str2);
        sb6.append(" under ");
        sb6.append(this);
        AssertionError assertionError = new AssertionError(sb6.toString());
        g(assertionError);
        throw assertionError;
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f280828c + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u(String str) {
        k kVar = k.f280808a;
        int i16 = z.f280829a;
        this(str, kVar, new b(new ReentrantLock()));
    }
}
