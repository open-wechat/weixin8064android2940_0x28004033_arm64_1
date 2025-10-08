package fg;

import android.os.Handler;
import android.util.SparseLongArray;
import com.tencent.magicbrush.MBRuntime;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes8.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final MBRuntime f228814a;

    /* renamed from: d, reason: collision with root package name */
    public Handler f228817d;

    /* renamed from: f, reason: collision with root package name */
    public int f228819f;

    /* renamed from: g, reason: collision with root package name */
    public int f228820g;

    /* renamed from: h, reason: collision with root package name */
    public float f228821h;

    /* renamed from: j, reason: collision with root package name */
    public float f228823j;

    /* renamed from: l, reason: collision with root package name */
    public int f228825l;

    /* renamed from: m, reason: collision with root package name */
    public int f228826m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f228827n;

    /* renamed from: b, reason: collision with root package name */
    public final SparseLongArray f228815b = new SparseLongArray();

    /* renamed from: c, reason: collision with root package name */
    public final a f228816c = new a();

    /* renamed from: e, reason: collision with root package name */
    public final g f228818e = new g(this, null);

    /* renamed from: i, reason: collision with root package name */
    public final Queue f228822i = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final f f228828o = new f(this);

    /* renamed from: p, reason: collision with root package name */
    public final f f228829p = new f(this);

    /* renamed from: k, reason: collision with root package name */
    public boolean f228824k = false;

    public h(MBRuntime mBRuntime) {
        this.f228814a = mBRuntime;
    }

    public f a() {
        f fVar;
        synchronized (this.f228814a) {
            fVar = this.f228829p;
            f fVar2 = this.f228828o;
            fVar.f228799b = fVar2.f228799b;
            fVar.f228798a = fVar2.f228798a;
            fVar.f228800c = fVar2.f228800c;
            fVar.f228801d = fVar2.f228801d;
            fVar.f228802e = fVar2.f228803f / fVar2.f228804g;
            fVar2.f228799b = 0;
            fVar2.f228798a = 0;
            fVar2.f228800c = 0;
            fVar2.f228801d = 0;
            fVar2.f228803f = 0;
            fVar2.f228804g = 0;
        }
        return fVar;
    }

    public int b() {
        synchronized (this.f228814a) {
            if (this.f228814a.f30017a == 0) {
                return 0;
            }
            MBRuntime mBRuntime = this.f228814a;
            return mBRuntime.nativeGetDrawCalls(mBRuntime.f30017a);
        }
    }

    public int c() {
        synchronized (this.f228814a) {
            if (this.f228814a.f30017a == 0) {
                return -1;
            }
            MBRuntime mBRuntime = this.f228814a;
            return mBRuntime.nativeGetFrameCounter(mBRuntime.f30017a);
        }
    }

    public int d() {
        synchronized (this.f228814a) {
            if (this.f228814a.f30017a == 0) {
                return 0;
            }
            MBRuntime mBRuntime = this.f228814a;
            return mBRuntime.nativeGetTriangles(mBRuntime.f30017a);
        }
    }

    public int e() {
        synchronized (this.f228814a) {
            if (this.f228814a.f30017a == 0) {
                return 0;
            }
            MBRuntime mBRuntime = this.f228814a;
            return mBRuntime.nativeGetVertexes(mBRuntime.f30017a);
        }
    }
}
