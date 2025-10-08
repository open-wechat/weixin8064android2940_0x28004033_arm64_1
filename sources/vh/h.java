package vh;

import com.tencent.matrix.openglleak.hook.OpenGLHook;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import vi.j;

/* loaded from: classes11.dex */
public class h {

    /* renamed from: e */
    public static final h f381634e = new h();

    /* renamed from: a */
    public final List f381635a = new LinkedList();

    /* renamed from: b */
    public final List f381636b = new LinkedList();

    /* renamed from: c */
    public final List f381637c = new LinkedList();

    /* renamed from: d */
    public final List f381638d = new ArrayList();

    public void a(e eVar) {
        if (eVar == null) {
            return;
        }
        synchronized (this.f381636b) {
            int iIndexOf = ((LinkedList) this.f381636b).indexOf(eVar);
            if (-1 == iIndexOf) {
                j.a("Matrix.ResRecordManager", "del info not found: %s", eVar.toString());
                return;
            }
            e eVar2 = (e) ((LinkedList) this.f381636b).get(iIndexOf);
            if (eVar2 == null) {
                return;
            }
            AtomicInteger atomicInteger = eVar2.f381633l;
            atomicInteger.set(atomicInteger.get() - 1);
            if (atomicInteger.get() == 0) {
                OpenGLHook.releaseNative(eVar2.f381625d);
                wh.e eVar3 = eVar2.f381624c;
                if (eVar3 != null) {
                    eVar3.a();
                    eVar2.f381624c = null;
                }
            }
            b bVar = eVar2.f381627f;
            if (bVar != null) {
                long j16 = bVar.f381607i;
                if (j16 != 0) {
                    OpenGLHook.releaseNative(j16);
                    bVar.f381607i = 0L;
                    wh.e eVar4 = bVar.f381606h;
                    if (eVar4 != null) {
                        eVar4.a();
                        bVar.f381606h = null;
                    }
                }
            }
            ((LinkedList) this.f381636b).remove(eVar2);
            synchronized (this.f381635a) {
                for (g gVar : this.f381635a) {
                    if (gVar != null) {
                        i iVar = (i) gVar;
                        synchronized (iVar.f381639a) {
                            ((LinkedList) iVar.f381639a).remove(eVar2);
                        }
                    }
                }
            }
        }
    }

    public String b() {
        int iHashCode;
        int i16;
        HashMap map = new HashMap();
        int i17 = 0;
        while (true) {
            LinkedList linkedList = (LinkedList) this.f381636b;
            if (i17 >= linkedList.size()) {
                break;
            }
            e eVar = (e) linkedList.get(i17);
            int iHashCode2 = eVar.a().hashCode();
            int iHashCode3 = eVar.b().hashCode();
            b bVar = eVar.f381627f;
            if (bVar == null) {
                iHashCode = 0;
            } else {
                wh.e eVar2 = bVar.f381606h;
                iHashCode = (eVar2 == null ? "" : eVar2.f391948a).hashCode();
            }
            int iHashCode4 = bVar == null ? 0 : bVar.a().hashCode();
            boolean zC = eVar.c();
            long j16 = iHashCode2 + iHashCode3 + iHashCode4 + iHashCode;
            long j17 = eVar.f381628g;
            wh.a aVar = eVar.f381632k;
            String str = eVar.f381622a;
            long jHashCode = j16 + j17 + aVar.hashCode() + str.hashCode() + (zC ? 1L : 0L);
            c cVar = (c) map.get(Long.valueOf(jHashCode));
            if (cVar == null) {
                map.put(Long.valueOf(jHashCode), new c(eVar));
                i16 = i17;
            } else {
                e eVar3 = cVar.f381611a;
                boolean z16 = eVar.f381626e == eVar3.f381626e;
                boolean zEquals = str.equals(eVar3.f381622a);
                i16 = i17;
                boolean z17 = j17 == eVar3.f381628g;
                boolean zEquals2 = aVar.equals(eVar3.f381632k);
                boolean z18 = eVar.c() == eVar3.c();
                if (z16 && zEquals && z17 && zEquals2 && z18) {
                    cVar.f381615e++;
                    ((ArrayList) cVar.f381612b).add(Integer.valueOf(eVar.f381623b));
                    if (eVar3.f381627f != null) {
                        cVar.a(eVar.f381627f);
                        cVar.f381614d += eVar.f381627f.b();
                    }
                    map.put(Long.valueOf(jHashCode), cVar);
                }
            }
            i17 = i16 + 1;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (c cVar2 : map.values()) {
            if (cVar2.f381611a.f381626e == d.TEXTURE) {
                arrayList.add(cVar2);
            }
            e eVar4 = cVar2.f381611a;
            if (eVar4.f381626e == d.BUFFER) {
                arrayList2.add(cVar2);
            }
            d dVar = d.FRAME_BUFFERS;
            d dVar2 = eVar4.f381626e;
            if (dVar2 == dVar) {
                arrayList3.add(cVar2);
            }
            if (dVar2 == d.RENDER_BUFFERS) {
                arrayList4.add(cVar2);
            }
            if (dVar2 == d.EGL_CONTEXT) {
                arrayList5.add(cVar2);
            }
        }
        f fVar = new f(this);
        Collections.sort(arrayList, fVar);
        Collections.sort(arrayList2, fVar);
        Collections.sort(arrayList3, fVar);
        Collections.sort(arrayList4, fVar);
        Collections.sort(arrayList5, fVar);
        wh.c cVar3 = new wh.c();
        StringBuilder sb6 = cVar3.f391946a;
        sb6.append("-------------------------------------------------------------------------");
        sb6.append("\n");
        cVar3.c(String.format("textures Count = %d", Integer.valueOf(arrayList.size())), 3);
        cVar3.c(String.format("buffer Count = %d", Integer.valueOf(arrayList2.size())), 3);
        cVar3.c(String.format("framebuffer Count = %d", Integer.valueOf(arrayList3.size())), 3);
        cVar3.c(String.format("renderbuffer Count = %d", Integer.valueOf(arrayList4.size())), 3);
        cVar3.c(String.format("egl context Count = %d", Integer.valueOf(arrayList5.size())), 3);
        sb6.append("-------------------------------------------------------------------------");
        sb6.append("\n");
        cVar3.b();
        cVar3.c("texture part :", 3);
        cVar3.b();
        cVar3.a(e(arrayList));
        cVar3.b();
        cVar3.c("buffers part :", 3);
        cVar3.b();
        cVar3.a(e(arrayList2));
        cVar3.b();
        cVar3.c("renderbuffer part :", 3);
        cVar3.b();
        cVar3.a(e(arrayList4));
        cVar3.b();
        cVar3.c("egl context part :", 3);
        cVar3.b();
        cVar3.a(e(arrayList5));
        sb6.append("\n");
        return cVar3.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0009 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public vh.e c(vh.d r6, long r7, long r9, int r11) {
        /*
            r5 = this;
            java.util.List r0 = r5.f381636b
            monitor-enter(r0)
            java.util.List r1 = r5.f381636b     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L3d
        L9:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L3d
            vh.e r2 = (vh.e) r2     // Catch: java.lang.Throwable -> L3d
            if (r2 != 0) goto L18
            goto L3a
        L18:
            vh.d r3 = r2.f381626e     // Catch: java.lang.Throwable -> L3d
            if (r6 != r3) goto L9
            vh.d r3 = vh.d.EGL_CONTEXT     // Catch: java.lang.Throwable -> L3d
            if (r6 == r3) goto L2e
            r3 = 0
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 != 0) goto L27
            goto L2e
        L27:
            long r3 = r2.f381629h     // Catch: java.lang.Throwable -> L3d
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 != 0) goto L9
            goto L34
        L2e:
            long r3 = r2.f381628g     // Catch: java.lang.Throwable -> L3d
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 != 0) goto L9
        L34:
            int r3 = r2.f381623b     // Catch: java.lang.Throwable -> L3d
            if (r3 != r11) goto L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3d
            return r2
        L3a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3d
            r6 = 0
            return r6
        L3d:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3d
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vh.h.c(vh.d, long, long, int):vh.e");
    }

    public void d(e eVar) {
        if (eVar == null) {
            return;
        }
        synchronized (this.f381636b) {
            ((LinkedList) this.f381636b).add(eVar);
        }
        synchronized (this.f381635a) {
            for (g gVar : this.f381635a) {
                if (gVar != null) {
                    i iVar = (i) gVar;
                    synchronized (iVar.f381639a) {
                        ((LinkedList) iVar.f381639a).add(eVar);
                    }
                }
            }
        }
    }

    public final String e(List list) {
        String string;
        wh.c cVar = new wh.c();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar2 = (c) it.next();
            cVar.a(String.format(" alloc count = %d", Integer.valueOf(cVar2.f381615e)));
            e eVar = cVar2.f381611a;
            cVar.a(String.format(" egl context is release = %s", Boolean.valueOf(eVar.c())));
            cVar.a(String.format(" egl surface is release = %s", Boolean.valueOf(eVar.d())));
            cVar.a(String.format(" total size = %s", Long.valueOf(cVar2.f381614d)));
            cVar.a(String.format(" id = %s", cVar2.f381612b.toString()));
            cVar.a(String.format(" activity = %s", eVar.f381632k.f391943b));
            cVar.a(String.format(" type = %s", eVar.f381626e));
            cVar.a(String.format(" eglContext = %s", Long.valueOf(eVar.f381628g)));
            cVar.a(String.format(" java stack = %s", eVar.a()));
            cVar.a(String.format(" native stack = %s", eVar.b()));
            string = "";
            if (eVar.f381627f != null) {
                StringBuilder sb6 = new StringBuilder();
                StringBuilder sb7 = new StringBuilder();
                int i16 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) cVar2.f381613c;
                    if (i16 >= arrayList.size()) {
                        break;
                    }
                    sb7.append(" ");
                    sb7.append((String) arrayList.get(i16));
                    sb7.append("\n");
                    i16++;
                }
                sb6.append(sb7.toString());
                sb6.append("\n");
                wh.e eVar2 = eVar.f381627f.f381606h;
                sb6.append(String.format(" memory java stack = %s", eVar2 != null ? eVar2.f391948a : ""));
                sb6.append("\n");
                sb6.append(String.format(" memory native stack = %s", eVar.f381627f.a()));
                string = sb6.toString();
            }
            cVar.a(string);
            cVar.f391946a.append("\n");
        }
        return cVar.toString();
    }
}
