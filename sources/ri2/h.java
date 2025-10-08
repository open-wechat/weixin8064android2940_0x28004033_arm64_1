package ri2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import ph5.c0;
import wk5.g0;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f346324a;

    /* renamed from: b, reason: collision with root package name */
    public final int f346325b;

    /* renamed from: c, reason: collision with root package name */
    public final int f346326c;

    /* renamed from: d, reason: collision with root package name */
    public final int f346327d;

    /* renamed from: e, reason: collision with root package name */
    public final int f346328e;

    /* renamed from: f, reason: collision with root package name */
    public final float f346329f;

    /* renamed from: g, reason: collision with root package name */
    public long f346330g;

    /* renamed from: h, reason: collision with root package name */
    public long f346331h;

    /* renamed from: i, reason: collision with root package name */
    public long f346332i;

    /* renamed from: j, reason: collision with root package name */
    public long f346333j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f346334k;

    /* renamed from: l, reason: collision with root package name */
    public int f346335l;

    /* renamed from: m, reason: collision with root package name */
    public long f346336m;

    /* renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList f346337n;

    /* renamed from: o, reason: collision with root package name */
    public long f346338o;

    /* renamed from: p, reason: collision with root package name */
    public String f346339p;

    public h(String scene, int i16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f346324a = scene;
        this.f346325b = i16;
        this.f346326c = 3;
        this.f346327d = 1;
        this.f346328e = 2;
        this.f346329f = 0.041666668f;
        this.f346334k = new ArrayList();
        this.f346337n = new CopyOnWriteArrayList();
        this.f346339p = "";
    }

    public final int a() {
        long jB = b();
        int iB = fi5.d.b(jB > 0 ? (this.f346335l * 1000.0f) / jB : 0.0f);
        int i16 = this.f346325b;
        return i16 > iB ? iB : i16;
    }

    public final long b() {
        if (this.f346336m == 0) {
            this.f346336m = TimeUnit.NANOSECONDS.toMillis(this.f346332i - this.f346333j);
        }
        return this.f346336m;
    }

    public final int c() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f346337n;
        if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
            return 0;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if ((((g) it.next()).f346323b == this.f346328e) && (i16 = i16 + 1) < 0) {
                c0.o();
                throw null;
            }
        }
        return i16;
    }

    public final long d() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        Iterator it = this.f346337n.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            j16 += ((g) it.next()).f346322a;
        }
        return timeUnit.toMillis(j16);
    }

    public final int e() {
        if (d() == 0) {
            return 0;
        }
        int size = (int) ((this.f346337n.size() / d()) * 1000);
        int i16 = this.f346325b;
        return i16 > size ? size : i16;
    }

    public final int f() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f346337n;
        if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
            return 0;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if ((((g) it.next()).f346323b == this.f346327d) && (i16 = i16 + 1) < 0) {
                c0.o();
                throw null;
            }
        }
        return i16;
    }

    public final float g() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f346337n;
        Iterator it = copyOnWriteArrayList.iterator();
        long j16 = 0;
        long j17 = 0;
        while (it.hasNext()) {
            j17 += ((g) it.next()).f346322a;
        }
        if (j17 == 0) {
            return 0.0f;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it5 = copyOnWriteArrayList.iterator();
        while (true) {
            boolean z16 = true;
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            int i16 = ((g) next).f346323b;
            if (i16 != this.f346327d && i16 != this.f346328e) {
                z16 = false;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            j16 += ((g) it6.next()).f346322a;
        }
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(j16 / j17)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Float fE = g0.e(str);
        if (fE != null) {
            return fE.floatValue();
        }
        return 0.0f;
    }

    public String toString() {
        boolean z16;
        int iA = a();
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = z.f182616a;
            z16 = false;
        }
        if (!z16) {
            return "";
        }
        return this.f346339p + " jank:" + f() + " bigJank:" + c() + " stutter:" + g() + " FrameTimeDuration:" + d() + " Duration=" + b() + "ms FrameTimeFPS:" + e() + " FPS=" + iA + " RefreshRate=" + this.f346325b + " FrameCount=" + this.f346335l + " FrameTimeCount=" + this.f346337n.size() + " DropList=" + this.f346334k;
    }
}
