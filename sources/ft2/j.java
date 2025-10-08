package ft2;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes10.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f233440a = new o0();

    /* renamed from: b, reason: collision with root package name */
    public int f233441b = x0.f233546k;

    /* renamed from: c, reason: collision with root package name */
    public final e1 f233442c = new e1();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f233443d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public int f233444e = x0.f233546k / 2;

    /* renamed from: f, reason: collision with root package name */
    public final e1 f233445f = new e1();

    /* renamed from: g, reason: collision with root package name */
    public final e1 f233446g = new e1();

    public void a(n0 n0Var) {
        o0 o0Var = this.f233440a;
        CopyOnWriteArrayList copyOnWriteArrayList = o0Var.f233466d;
        int size = copyOnWriteArrayList.size();
        ConcurrentHashMap concurrentHashMap = o0Var.f233467e;
        if (size > 256) {
            copyOnWriteArrayList.size();
            for (int i16 = 0; i16 < 128; i16++) {
                String str = (String) copyOnWriteArrayList.get(i16);
                if (!x8.K0(str)) {
                    concurrentHashMap.remove(str);
                }
            }
            copyOnWriteArrayList.subList(0, 128).clear();
            copyOnWriteArrayList.size();
        }
        if (x8.K0(n0Var.a())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GalleryCache", "error! fileKey is invalid!!!", null);
            return;
        }
        if (!concurrentHashMap.containsKey(n0Var.a())) {
            copyOnWriteArrayList.add(n0Var.a());
            concurrentHashMap.put(n0Var.a(), n0Var);
        } else {
            copyOnWriteArrayList.remove(n0Var.a());
            copyOnWriteArrayList.add(n0Var.a());
            concurrentHashMap.put(n0Var.a(), n0Var);
        }
    }

    public void b() {
        Iterator<E> it = this.f233446g.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            if (hVar != null) {
                hVar.f233415h = true;
            }
        }
        this.f233446g.clear();
        this.f233445f.clear();
    }

    public void c() {
        HashMap map = this.f233443d;
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator it = this.f233443d.entrySet().iterator();
        while (it.hasNext()) {
            i iVar = (i) ((Map.Entry) it.next()).getValue();
            if (iVar != null) {
                iVar.f233431o = true;
            }
        }
        e1 e1Var = this.f233442c;
        if (e1Var != null) {
            e1Var.clear();
        }
        HashMap map2 = this.f233443d;
        if (map2 != null && !map2.isEmpty()) {
            map2.clear();
        }
        o0 o0Var = this.f233440a;
        o0Var.f233466d.clear();
        o0Var.f233467e.clear();
    }

    public void d(List list) {
        boolean zContains;
        HashMap map = this.f233443d;
        if (map == null || map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f233443d.entrySet()) {
            if (!list.contains(entry.getKey())) {
                i iVar = (i) entry.getValue();
                if (iVar != null) {
                    iVar.f233431o = true;
                }
                entry.getKey();
                arrayList.add((String) entry.getKey());
            }
        }
        arrayList.size();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            e1 e1Var = this.f233442c;
            synchronized (e1Var.f233389d) {
                synchronized (e1Var.f233389d) {
                    zContains = e1Var.contains(str);
                }
                if (zContains) {
                    e1Var.remove(str);
                }
            }
            this.f233443d.remove(str);
        }
    }

    public Bitmap e(String str, int i16, String str2, long j16, i2 i2Var, int i17, long j17) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CacheService", "file path is invalid.", null);
            return null;
        }
        String strD = st2.a0.d(str, i2Var, i17);
        Bitmap bitmapA = this.f233440a.a(st2.a0.c(str, i2Var, j17));
        if (bitmapA != null) {
            return bitmapA;
        }
        HashMap map = this.f233443d;
        map.size();
        if (map.containsKey(strD)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CacheService", "%s has already getting bitmap from file, %s.", strD, str);
            return null;
        }
        e1 e1Var = this.f233442c;
        e1Var.add(strD);
        map.put(strD, new i(this, str, i16, str2, j16, i2Var, i17, j17));
        e1Var.size();
        map.size();
        h();
        return null;
    }

    public Bitmap f(String str, String str2, long j16, i2 i2Var, long j17) {
        if (x8.K0(str)) {
            str = str2;
        }
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CacheService", "file path is null or nil.", null);
            return null;
        }
        Bitmap bitmapA = this.f233440a.a(st2.a0.c(str, i2Var, j17));
        if (bitmapA != null) {
            return bitmapA;
        }
        return null;
    }

    public void g(n0 n0Var) {
        o0 o0Var = this.f233440a;
        if (n0Var == null) {
            o0Var.f233466d.clear();
            o0Var.f233467e.clear();
            ht4.t0 t0Var = o0Var.f233465c;
            synchronized (t0Var) {
                t0Var.f264840b.clear();
            }
            return;
        }
        o0Var.getClass();
        String strA = n0Var.a();
        ConcurrentHashMap concurrentHashMap = o0Var.f233467e;
        if (concurrentHashMap.containsKey(n0Var.a())) {
            concurrentHashMap.remove(strA);
            o0Var.f233466d.remove(strA);
        }
    }

    public final void h() throws Throwable {
        i iVar;
        x0 x0VarM = p0.m();
        e1 e1Var = this.f233442c;
        HashMap map = this.f233443d;
        x0VarM.getClass();
        if (e1Var == null || map == null || x0VarM.f233553g == null) {
            return;
        }
        while (true) {
            if (!(p0.g().f233441b > 0) || e1Var.isEmpty()) {
                return;
            }
            String str = (String) e1Var.d();
            if (map.containsKey(str) && (iVar = (i) map.get(str)) != null && !iVar.f233431o) {
                j jVarG = p0.g();
                jVarG.f233441b--;
                ((rd5.f) x0VarM.f233553g).execute(new u0(x0VarM, iVar, str));
            }
        }
    }

    public void i() throws Throwable {
        this.f233445f.size();
        this.f233446g.size();
        x0 x0VarM = p0.m();
        e1 e1Var = this.f233445f;
        e1 e1Var2 = this.f233446g;
        x0VarM.getClass();
        if (e1Var == null || e1Var2 == null || x0VarM.f233554h == null) {
            return;
        }
        while (true) {
            if (!(p0.g().f233444e > 0) || e1Var.isEmpty()) {
                return;
            }
            h hVar = (h) e1Var.d();
            if (hVar != null && !hVar.f233415h) {
                e1Var2.add(hVar);
                j jVarG = p0.g();
                jVarG.f233444e--;
                ((rd5.f) x0VarM.f233554h).execute(new w0(x0VarM, hVar));
            }
        }
    }
}
