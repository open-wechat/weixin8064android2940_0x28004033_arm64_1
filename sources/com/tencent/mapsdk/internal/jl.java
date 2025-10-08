package com.tencent.mapsdk.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.tencent.mapsdk.internal.iw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes15.dex */
public class jl extends iw {

    /* renamed from: c, reason: collision with root package name */
    static final int f31435c = 0;

    /* renamed from: d, reason: collision with root package name */
    static final int f31436d = 1;

    /* renamed from: e, reason: collision with root package name */
    static final int f31437e = 0;

    /* renamed from: f, reason: collision with root package name */
    static final int f31438f = 1;

    /* renamed from: g, reason: collision with root package name */
    static final int f31439g = 2;

    /* renamed from: n, reason: collision with root package name */
    public static final int f31440n = 1;

    /* renamed from: o, reason: collision with root package name */
    public static final int f31441o = 2;

    /* renamed from: p, reason: collision with root package name */
    public static final int f31442p = -1;
    private long B;

    /* renamed from: h, reason: collision with root package name */
    long f31451h;

    /* renamed from: k, reason: collision with root package name */
    jh[] f31454k;

    /* renamed from: l, reason: collision with root package name */
    HashMap<Integer, jh> f31455l;

    /* renamed from: m, reason: collision with root package name */
    protected it f31456m;

    /* renamed from: q, reason: collision with root package name */
    private static ThreadLocal<a> f31443q = new ThreadLocal<>();

    /* renamed from: r, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<jl>> f31444r = new ThreadLocal<ArrayList<jl>>() { // from class: com.tencent.mapsdk.internal.jl.1
        private static ArrayList<jl> a() {
            return new ArrayList<>();
        }

        @Override // java.lang.ThreadLocal
        public final /* synthetic */ ArrayList<jl> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: s, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<jl>> f31445s = new ThreadLocal<ArrayList<jl>>() { // from class: com.tencent.mapsdk.internal.jl.2
        private static ArrayList<jl> a() {
            return new ArrayList<>();
        }

        @Override // java.lang.ThreadLocal
        public final /* synthetic */ ArrayList<jl> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: t, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<jl>> f31446t = new ThreadLocal<ArrayList<jl>>() { // from class: com.tencent.mapsdk.internal.jl.3
        private static ArrayList<jl> a() {
            return new ArrayList<>();
        }

        @Override // java.lang.ThreadLocal
        public final /* synthetic */ ArrayList<jl> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: u, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<jl>> f31447u = new ThreadLocal<ArrayList<jl>>() { // from class: com.tencent.mapsdk.internal.jl.4
        private static ArrayList<jl> a() {
            return new ArrayList<>();
        }

        @Override // java.lang.ThreadLocal
        public final /* synthetic */ ArrayList<jl> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: v, reason: collision with root package name */
    private static final ThreadLocal<ArrayList<jl>> f31448v = new ThreadLocal<ArrayList<jl>>() { // from class: com.tencent.mapsdk.internal.jl.5
        private static ArrayList<jl> a() {
            return new ArrayList<>();
        }

        @Override // java.lang.ThreadLocal
        public final /* synthetic */ ArrayList<jl> initialValue() {
            return new ArrayList<>();
        }
    };

    /* renamed from: w, reason: collision with root package name */
    private static final Interpolator f31449w = new LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    private static final long f31434b = 10;
    private static long G = f31434b;

    /* renamed from: i, reason: collision with root package name */
    long f31452i = -1;

    /* renamed from: x, reason: collision with root package name */
    private boolean f31457x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f31458y = 0;

    /* renamed from: z, reason: collision with root package name */
    private float f31459z = 0.0f;
    private boolean A = false;

    /* renamed from: j, reason: collision with root package name */
    int f31453j = 0;
    private boolean C = false;
    private boolean D = false;
    private long E = 300;
    private long F = 0;
    private int H = 0;
    private int I = 1;

    /* renamed from: J, reason: collision with root package name */
    private Interpolator f31450J = f31449w;
    private ArrayList<b> K = null;

    public static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z16;
            ArrayList arrayList = (ArrayList) jl.f31444r.get();
            ArrayList arrayList2 = (ArrayList) jl.f31446t.get();
            int i16 = message.what;
            if (i16 == 0) {
                ArrayList arrayList3 = (ArrayList) jl.f31445s.get();
                z16 = arrayList.size() <= 0 && arrayList2.size() <= 0;
                while (arrayList3.size() > 0) {
                    ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                    arrayList3.clear();
                    int size = arrayList4.size();
                    for (int i17 = 0; i17 < size; i17++) {
                        jl jlVar = (jl) arrayList4.get(i17);
                        if (jlVar.F == 0) {
                            jlVar.y();
                        } else {
                            arrayList2.add(jlVar);
                        }
                    }
                }
            } else if (i16 != 1) {
                return;
            } else {
                z16 = true;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            ArrayList arrayList5 = (ArrayList) jl.f31448v.get();
            ArrayList arrayList6 = (ArrayList) jl.f31447u.get();
            int size2 = arrayList2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                jl jlVar2 = (jl) arrayList2.get(i18);
                if (jl.a(jlVar2, jUptimeMillis)) {
                    arrayList5.add(jlVar2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i19 = 0; i19 < size3; i19++) {
                    jl jlVar3 = (jl) arrayList5.get(i19);
                    jlVar3.y();
                    jl.c(jlVar3);
                    arrayList2.remove(jlVar3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i26 = 0;
            while (i26 < size4) {
                jl jlVar4 = (jl) arrayList.get(i26);
                if (jlVar4.c(jUptimeMillis)) {
                    arrayList6.add(jlVar4);
                }
                if (arrayList.size() == size4) {
                    i26++;
                } else {
                    size4--;
                    arrayList6.remove(jlVar4);
                }
            }
            if (arrayList6.size() > 0) {
                for (int i27 = 0; i27 < arrayList6.size(); i27++) {
                    ((jl) arrayList6.get(i27)).x();
                }
                arrayList6.clear();
            }
            if (z16) {
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                sendEmptyMessageDelayed(1, Math.max(0L, jl.G - (SystemClock.uptimeMillis() - jUptimeMillis)));
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface b {
        void a();
    }

    public jl(it itVar) {
        this.f31456m = itVar;
    }

    private static int A() {
        return f31444r.get().size();
    }

    private static void B() {
        f31444r.get().clear();
        f31445s.get().clear();
        f31446t.get().clear();
    }

    private static void C() {
    }

    public static /* synthetic */ boolean c(jl jlVar) {
        jlVar.C = true;
        return true;
    }

    private jh[] o() {
        return this.f31454k;
    }

    private long p() {
        if (this.f31453j == 0) {
            return 0L;
        }
        return SystemClock.uptimeMillis() - this.f31451h;
    }

    private static long q() {
        return G;
    }

    private Object r() {
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr == null || jhVarArr.length <= 0) {
            return null;
        }
        return jhVarArr[0].b();
    }

    private int s() {
        return this.H;
    }

    private int t() {
        return this.I;
    }

    private void u() {
        ArrayList<b> arrayList = this.K;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
        this.K = null;
    }

    private Interpolator v() {
        return this.f31450J;
    }

    private void w() {
        this.f31457x = !this.f31457x;
        if (this.f31453j != 1) {
            a(true);
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f31451h = jUptimeMillis - (this.E - (jUptimeMillis - this.f31451h));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        ArrayList<iw.a> arrayList;
        f31444r.get().remove(this);
        f31445s.get().remove(this);
        f31446t.get().remove(this);
        this.f31453j = 0;
        if (this.C && (arrayList = this.f31367a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i16 = 0; i16 < size; i16++) {
                ((iw.a) arrayList2.get(i16)).b(this);
            }
        }
        this.C = false;
        this.D = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        ArrayList<iw.a> arrayList;
        f31444r.get().add(this);
        if (this.F <= 0 || (arrayList = this.f31367a) == null) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((iw.a) arrayList2.get(i16)).a(this);
        }
    }

    private float z() {
        return this.f31459z;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final long e() {
        return this.E;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final boolean f() {
        return this.f31453j == 1 || this.C;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final boolean g() {
        return this.D;
    }

    @Override // com.tencent.mapsdk.internal.iw
    /* renamed from: h */
    public iw clone() {
        jl jlVar = (jl) super.clone();
        ArrayList<b> arrayList = this.K;
        if (arrayList != null) {
            jlVar.K = new ArrayList<>();
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                jlVar.K.add(arrayList.get(i16));
            }
        }
        jlVar.f31452i = -1L;
        jlVar.f31457x = false;
        jlVar.f31458y = 0;
        jlVar.f31453j = 0;
        jlVar.A = false;
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr != null) {
            int length = jhVarArr.length;
            jlVar.f31454k = new jh[length];
            jlVar.f31455l = new HashMap<>(length);
            for (int i17 = 0; i17 < length; i17++) {
                jh jhVarClone = jhVarArr[i17].clone();
                jlVar.f31454k[i17] = jhVarClone;
                jlVar.f31455l.put(Integer.valueOf(jhVarClone.f31423a), jhVarClone);
            }
        }
        return jlVar;
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.f31454k != null) {
            for (int i16 = 0; i16 < this.f31454k.length; i16++) {
                str = str + "\n    " + this.f31454k[i16].toString();
            }
        }
        return str;
    }

    private static jl a(it itVar, int... iArr) {
        jl jlVar = new jl(itVar);
        jlVar.a(iArr);
        return jlVar;
    }

    public static jl b(double... dArr) {
        jl jlVar = new jl(null);
        jlVar.a(dArr);
        return jlVar;
    }

    private void c(int i16) {
        this.I = i16;
    }

    private void e(long j16) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f31453j != 1) {
            this.f31452i = j16;
            this.f31453j = 2;
        }
        this.f31451h = jUptimeMillis - j16;
        c(jUptimeMillis);
    }

    private boolean f(long j16) {
        if (!this.A) {
            this.A = true;
            this.B = j16;
            return false;
        }
        long j17 = j16 - this.B;
        long j18 = this.F;
        if (j17 <= j18) {
            return false;
        }
        this.f31451h = j16 - (j17 - j18);
        this.f31453j = 1;
        return true;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final long d() {
        return this.F;
    }

    public static void d(long j16) {
        G = j16;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void c() {
        if (!f31444r.get().contains(this) && !f31445s.get().contains(this)) {
            this.A = false;
            y();
        }
        int i16 = this.H;
        if (i16 > 0 && (i16 & 1) == 1) {
            a(0.0f);
        } else {
            a(1.0f);
        }
        x();
    }

    private static jl a(it itVar, jh... jhVarArr) {
        jl jlVar = new jl(itVar);
        jlVar.a(jhVarArr);
        return jlVar;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public iw b(long j16) {
        if (j16 >= 0) {
            this.E = j16;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: ".concat(String.valueOf(j16)));
    }

    private static jl a(it itVar, jk<?> jkVar, Object[] objArr) {
        jl jlVar = new jl(itVar);
        jlVar.a(objArr);
        jlVar.a(jkVar);
        return jlVar;
    }

    private void b(int i16) {
        this.H = i16;
    }

    private void b(b bVar) {
        ArrayList<b> arrayList = this.K;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(bVar);
        if (this.K.size() == 0) {
            this.K = null;
        }
    }

    public void a(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr != null && jhVarArr.length != 0) {
            jhVarArr[0].a(iArr);
        } else {
            a(jh.a(0, iArr));
        }
    }

    public boolean c(long j16) {
        boolean z16 = true;
        if (this.f31453j == 0) {
            this.f31453j = 1;
            long j17 = this.f31452i;
            if (j17 < 0) {
                this.f31451h = j16;
            } else {
                this.f31451h = j16 - j17;
                this.f31452i = -1L;
            }
        }
        int i16 = this.f31453j;
        if (i16 != 1 && i16 != 2) {
            return false;
        }
        long j18 = this.E;
        float fMin = j18 > 0 ? (j16 - this.f31451h) / j18 : 1.0f;
        if (fMin >= 1.0f) {
            int i17 = this.f31458y;
            int i18 = this.H;
            if (i17 >= i18 && i18 != -1) {
                fMin = Math.min(fMin, 1.0f);
            } else {
                ArrayList<iw.a> arrayList = this.f31367a;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i19 = 0; i19 < size; i19++) {
                        this.f31367a.get(i19);
                    }
                }
                if (this.I == 2) {
                    this.f31457x = !this.f31457x;
                }
                this.f31458y += (int) fMin;
                fMin %= 1.0f;
                this.f31451h += this.E;
                z16 = false;
            }
        } else {
            z16 = false;
        }
        if (this.f31457x) {
            fMin = 1.0f - fMin;
        }
        a(fMin);
        return z16;
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void b() {
        ArrayList<iw.a> arrayList;
        if (this.f31453j != 0 || f31445s.get().contains(this) || f31446t.get().contains(this)) {
            if (this.C && (arrayList = this.f31367a) != null) {
                Iterator it = ((ArrayList) arrayList.clone()).iterator();
                while (it.hasNext()) {
                    ((iw.a) it.next()).a();
                }
            }
            x();
        }
    }

    public void a(double... dArr) {
        if (dArr == null || dArr.length == 0) {
            return;
        }
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr != null && jhVarArr.length != 0) {
            jhVarArr[0].a(dArr);
        } else {
            a(jh.a(0, dArr));
        }
    }

    public void a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        jh[] jhVarArr = this.f31454k;
        if (jhVarArr != null && jhVarArr.length != 0) {
            jhVarArr[0].a(objArr);
        } else {
            a(jh.a(0, objArr));
        }
    }

    public final void a(jh... jhVarArr) {
        int length = jhVarArr.length;
        this.f31454k = jhVarArr;
        this.f31455l = new HashMap<>(length);
        for (jh jhVar : jhVarArr) {
            this.f31455l.put(Integer.valueOf(jhVar.f31423a), jhVar);
        }
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void a(long j16) {
        this.F = j16;
    }

    private Object a(int i16) {
        jh jhVar = this.f31455l.get(Integer.valueOf(i16));
        if (jhVar != null) {
            return jhVar.b();
        }
        return null;
    }

    private void a(b bVar) {
        if (this.K == null) {
            this.K = new ArrayList<>();
        }
        this.K.add(bVar);
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void a(Interpolator interpolator) {
        if (interpolator != null) {
            this.f31450J = interpolator;
        } else {
            this.f31450J = new LinearInterpolator();
        }
    }

    public final void a(jk<?> jkVar) {
        jh[] jhVarArr;
        if (jkVar == null || (jhVarArr = this.f31454k) == null || jhVarArr.length <= 0) {
            return;
        }
        jhVarArr[0].a(jkVar);
    }

    private void a(boolean z16) {
        this.f31457x = z16;
        this.f31458y = 0;
        this.f31453j = 0;
        this.D = true;
        this.A = false;
        f31445s.get().add(this);
        if (this.F == 0) {
            long jUptimeMillis = this.f31453j != 0 ? SystemClock.uptimeMillis() - this.f31451h : 0L;
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            if (this.f31453j != 1) {
                this.f31452i = jUptimeMillis;
                this.f31453j = 2;
            }
            this.f31451h = jUptimeMillis2 - jUptimeMillis;
            c(jUptimeMillis2);
            this.f31453j = 0;
            this.C = true;
            ArrayList<iw.a> arrayList = this.f31367a;
            if (arrayList != null) {
                ArrayList arrayList2 = (ArrayList) arrayList.clone();
                int size = arrayList2.size();
                for (int i16 = 0; i16 < size; i16++) {
                    ((iw.a) arrayList2.get(i16)).a(this);
                }
            }
        }
        a aVar = f31443q.get();
        if (aVar == null) {
            aVar = new a(Looper.getMainLooper());
            f31443q.set(aVar);
        } else {
            aVar.removeMessages(0);
            aVar.removeMessages(1);
        }
        aVar.sendEmptyMessage(0);
    }

    @Override // com.tencent.mapsdk.internal.iw
    public final void a() {
        a(false);
    }

    public void a(float f16) {
        float interpolation = this.f31450J.getInterpolation(f16);
        this.f31459z = interpolation;
        int length = this.f31454k.length;
        for (int i16 = 0; i16 < length; i16++) {
            this.f31454k[i16].a(interpolation);
            it itVar = this.f31456m;
            if (itVar != null) {
                jh jhVar = this.f31454k[i16];
                itVar.a(jhVar.f31423a, jhVar.b());
            }
        }
        ArrayList<b> arrayList = this.K;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i17 = 0; i17 < size; i17++) {
                this.K.get(i17);
            }
        }
    }

    public static /* synthetic */ boolean a(jl jlVar, long j16) {
        if (!jlVar.A) {
            jlVar.A = true;
            jlVar.B = j16;
            return false;
        }
        long j17 = j16 - jlVar.B;
        long j18 = jlVar.F;
        if (j17 <= j18) {
            return false;
        }
        jlVar.f31451h = j16 - (j17 - j18);
        jlVar.f31453j = 1;
        return true;
    }
}
