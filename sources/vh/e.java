package vh;

import com.tencent.matrix.openglleak.hook.OpenGLHook;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f381622a;

    /* renamed from: b, reason: collision with root package name */
    public final int f381623b;

    /* renamed from: c, reason: collision with root package name */
    public wh.e f381624c;

    /* renamed from: d, reason: collision with root package name */
    public final long f381625d;

    /* renamed from: e, reason: collision with root package name */
    public final d f381626e;

    /* renamed from: f, reason: collision with root package name */
    public b f381627f;

    /* renamed from: g, reason: collision with root package name */
    public final long f381628g;

    /* renamed from: h, reason: collision with root package name */
    public final long f381629h;

    /* renamed from: i, reason: collision with root package name */
    public final long f381630i;

    /* renamed from: j, reason: collision with root package name */
    public final long f381631j;

    /* renamed from: k, reason: collision with root package name */
    public final wh.a f381632k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f381633l;

    public e(d dVar, int i16, String str, long j16, long j17) {
        this.f381622a = "";
        this.f381625d = 0L;
        this.f381622a = str;
        this.f381623b = i16;
        this.f381628g = j16;
        this.f381629h = j17;
        this.f381626e = dVar;
        this.f381630i = 0L;
        this.f381631j = 0L;
    }

    public String a() {
        wh.e eVar = this.f381624c;
        return eVar == null ? "" : eVar.f391948a;
    }

    public String b() {
        h hVar = h.f381634e;
        synchronized (hVar.f381636b) {
            int iIndexOf = ((LinkedList) hVar.f381636b).indexOf(this);
            if (-1 == iIndexOf) {
                return "res already released, can not get native stack";
            }
            e eVar = (e) ((LinkedList) hVar.f381636b).get(iIndexOf);
            if (eVar == null) {
                return "";
            }
            long j16 = eVar.f381625d;
            return j16 != 0 ? OpenGLHook.dumpNativeStack(j16) : "";
        }
    }

    public boolean c() {
        boolean z16;
        h hVar = h.f381634e;
        synchronized (hVar.f381638d) {
            z16 = !((ArrayList) hVar.f381638d).contains(Long.valueOf(this.f381628g));
        }
        return z16;
    }

    public boolean d() {
        boolean z16;
        h hVar = h.f381634e;
        synchronized (hVar.f381637c) {
            long j16 = this.f381630i;
            long j17 = this.f381631j;
            z16 = true;
            if (j17 != 0 && j16 != 0) {
                Iterator it = hVar.f381637c.iterator();
                boolean z17 = false;
                boolean z18 = false;
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    if (jLongValue == j17) {
                        z17 = true;
                    }
                    if (jLongValue == j16) {
                        z18 = true;
                    }
                }
                if (!z17 || !z18) {
                    if (!z17) {
                        z17 = !OpenGLHook.isEglSurfaceAlive(j17);
                    }
                    if (!z18) {
                        z18 = !OpenGLHook.isEglSurfaceAlive(j16);
                    }
                    if (z17) {
                        ((LinkedList) hVar.f381637c).add(Long.valueOf(j17));
                    }
                    if (z18) {
                        ((LinkedList) hVar.f381637c).add(Long.valueOf(j16));
                    }
                    if (!z17 || !z18) {
                        z16 = false;
                    }
                }
            }
        }
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            boolean r1 = r9 instanceof vh.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            vh.e r9 = (vh.e) r9
            int r1 = r9.f381623b
            int r3 = r8.f381623b
            if (r3 != r1) goto L35
            vh.d r1 = vh.d.EGL_CONTEXT
            vh.d r3 = r8.f381626e
            if (r3 == r1) goto L28
            r4 = 0
            long r6 = r8.f381629h
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 != 0) goto L21
            goto L28
        L21:
            long r4 = r9.f381629h
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 != 0) goto L35
            goto L30
        L28:
            long r4 = r8.f381628g
            long r6 = r9.f381628g
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 != 0) goto L35
        L30:
            vh.d r9 = r9.f381626e
            if (r3 != r9) goto L35
            goto L36
        L35:
            r0 = r2
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vh.e.equals(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int hashCode() {
        /*
            r7 = this;
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int r1 = r7.f381623b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 0
            r0[r2] = r1
            vh.d r1 = vh.d.EGL_CONTEXT
            vh.d r2 = r7.f381626e
            if (r2 == r1) goto L1a
            r3 = 0
            long r5 = r7.f381629h
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L1c
        L1a:
            long r5 = r7.f381628g
        L1c:
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            r3 = 1
            r0[r3] = r1
            r1 = 2
            r0[r1] = r2
            int r0 = java.util.Objects.hash(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vh.e.hashCode():int");
    }

    public String toString() {
        return "OpenGLInfo{id=" + this.f381623b + ", activityName=" + this.f381632k + ", type='" + this.f381626e.toString() + "', threadId='" + this.f381622a + "', eglContextNativeHandle='" + this.f381628g + "', eglContextGroup='" + this.f381629h + "', eglContextReleased='" + c() + "', eglSurfaceReleased='" + d() + "', javaStack='" + a() + "', nativeStack='" + b() + "', nativeStackPtr=" + this.f381625d + ", memoryInfo=" + this.f381627f + '}';
    }

    public e(d dVar, int i16, String str, long j16, long j17, long j18, long j19, wh.e eVar, long j26, wh.a aVar, AtomicInteger atomicInteger) {
        this.f381622a = "";
        this.f381625d = 0L;
        this.f381622a = str;
        this.f381624c = eVar;
        this.f381625d = j26;
        this.f381626e = dVar;
        this.f381632k = aVar;
        this.f381633l = atomicInteger;
        this.f381623b = i16;
        this.f381628g = j16;
        this.f381629h = j17;
        this.f381630i = j18;
        this.f381631j = j19;
    }
}
