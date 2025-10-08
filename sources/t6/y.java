package t6;

import android.graphics.Bitmap;
import coil.memory.MemoryCache$Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import ph5.n0;

/* loaded from: classes12.dex */
public final class y implements d0 {

    /* renamed from: a */
    public final HashMap f361743a = new HashMap();

    /* renamed from: b */
    public int f361744b;

    public y(z6.k kVar) {
    }

    @Override // t6.d0
    public synchronized void a(int i16) {
        if (i16 >= 10 && i16 != 20) {
            e();
        }
    }

    @Override // t6.d0
    public synchronized r b(MemoryCache$Key key) {
        kotlin.jvm.internal.o.g(key, "key");
        ArrayList arrayList = (ArrayList) this.f361743a.get(key);
        w wVar = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size() - 1;
        if (size >= 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                x xVar = (x) arrayList.get(i16);
                Bitmap bitmap = (Bitmap) xVar.f361740b.get();
                w wVar2 = bitmap == null ? null : new w(bitmap, xVar.f361741c);
                if (wVar2 != null) {
                    wVar = wVar2;
                    break;
                }
                if (i17 > size) {
                    break;
                }
                i16 = i17;
            }
        }
        int i18 = this.f361744b;
        this.f361744b = i18 + 1;
        if (i18 >= 10) {
            e();
        }
        return wVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x006b A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {, blocks: (B:36:0x0001, B:38:0x0013, B:39:0x001b, B:42:0x0034, B:44:0x0045, B:46:0x0049, B:48:0x0051, B:54:0x0061, B:56:0x006b, B:49:0x0055, B:53:0x005e), top: B:62:0x0001 }] */
    @Override // t6.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void c(coil.memory.MemoryCache$Key r7, android.graphics.Bitmap r8, boolean r9, int r10) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.o.g(r7, r0)     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.o.g(r8, r0)     // Catch: java.lang.Throwable -> L70
            java.util.HashMap r0 = r6.f361743a     // Catch: java.lang.Throwable -> L70
            java.lang.Object r1 = r0.get(r7)     // Catch: java.lang.Throwable -> L70
            if (r1 != 0) goto L1b
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L70
            r1.<init>()     // Catch: java.lang.Throwable -> L70
            r0.put(r7, r1)     // Catch: java.lang.Throwable -> L70
        L1b:
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L70
            int r7 = java.lang.System.identityHashCode(r8)     // Catch: java.lang.Throwable -> L70
            t6.x r0 = new t6.x     // Catch: java.lang.Throwable -> L70
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L70
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L70
            r0.<init>(r7, r2, r9, r10)     // Catch: java.lang.Throwable -> L70
            int r9 = r1.size()     // Catch: java.lang.Throwable -> L70
            int r9 = r9 + (-1)
            if (r9 < 0) goto L5e
            r2 = 0
        L34:
            int r3 = r2 + 1
            java.lang.Object r4 = r1.get(r2)     // Catch: java.lang.Throwable -> L70
            java.lang.String r5 = "values[index]"
            kotlin.jvm.internal.o.f(r4, r5)     // Catch: java.lang.Throwable -> L70
            t6.x r4 = (t6.x) r4     // Catch: java.lang.Throwable -> L70
            int r5 = r4.f361742d     // Catch: java.lang.Throwable -> L70
            if (r10 < r5) goto L59
            int r9 = r4.f361739a     // Catch: java.lang.Throwable -> L70
            if (r9 != r7) goto L55
            java.lang.ref.WeakReference r7 = r4.f361740b     // Catch: java.lang.Throwable -> L70
            java.lang.Object r7 = r7.get()     // Catch: java.lang.Throwable -> L70
            if (r7 != r8) goto L55
            r1.set(r2, r0)     // Catch: java.lang.Throwable -> L70
            goto L61
        L55:
            r1.add(r2, r0)     // Catch: java.lang.Throwable -> L70
            goto L61
        L59:
            if (r3 <= r9) goto L5c
            goto L5e
        L5c:
            r2 = r3
            goto L34
        L5e:
            r1.add(r0)     // Catch: java.lang.Throwable -> L70
        L61:
            int r7 = r6.f361744b     // Catch: java.lang.Throwable -> L70
            int r8 = r7 + 1
            r6.f361744b = r8     // Catch: java.lang.Throwable -> L70
            r8 = 10
            if (r7 < r8) goto L6e
            r6.e()     // Catch: java.lang.Throwable -> L70
        L6e:
            monitor-exit(r6)
            return
        L70:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.y.c(coil.memory.MemoryCache$Key, android.graphics.Bitmap, boolean, int):void");
    }

    @Override // t6.d0
    public synchronized boolean d(Bitmap bitmap) {
        boolean z16;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        int iIdentityHashCode = System.identityHashCode(bitmap);
        Collection collectionValues = this.f361743a.values();
        kotlin.jvm.internal.o.f(collectionValues, "cache.values");
        Iterator it = collectionValues.iterator();
        loop0: while (true) {
            z16 = false;
            int i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            ArrayList arrayList = (ArrayList) it.next();
            int size = arrayList.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i17 = i16 + 1;
                    if (((x) arrayList.get(i16)).f361739a == iIdentityHashCode) {
                        arrayList.remove(i16);
                        z16 = true;
                        break loop0;
                    }
                    if (i17 > size) {
                        break;
                    }
                    i16 = i17;
                }
            }
        }
        int i18 = this.f361744b;
        this.f361744b = i18 + 1;
        if (i18 >= 10) {
            e();
        }
        return z16;
    }

    public final void e() {
        this.f361744b = 0;
        Iterator it = this.f361743a.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "iterator.next()");
            ArrayList arrayList = (ArrayList) next;
            if (arrayList.size() <= 1) {
                x xVar = (x) n0.X(arrayList);
                if ((xVar == null ? null : (Bitmap) xVar.f361740b.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        int i18 = i16 + 1;
                        int i19 = i16 - i17;
                        if (((x) arrayList.get(i19)).f361740b.get() == null) {
                            arrayList.remove(i19);
                            i17++;
                        }
                        if (i18 > size) {
                            break;
                        } else {
                            i16 = i18;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }
}
