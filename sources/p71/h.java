package p71;

import android.content.Context;
import c71.q1;
import c71.v1;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import h9.j;
import h9.r;
import h9.w;
import i9.i;
import i9.k;
import i9.p;
import java.io.File;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import m71.e0;
import o71.z;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public class h implements q1, wg0.b {

    /* renamed from: h, reason: collision with root package name */
    public static h f325578h;

    /* renamed from: d, reason: collision with root package name */
    public i9.c f325579d;

    /* renamed from: e, reason: collision with root package name */
    public i f325580e;

    /* renamed from: f, reason: collision with root package name */
    public f f325581f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f325582g = false;

    public h() {
        x1 x1VarM;
        boolean z16 = false;
        String strP = p();
        String strD = vj0.b.D();
        try {
            w6.f((strD.endsWith("/") ? strD : strD.concat("/")) + "wxavideocache/");
        } catch (Throwable th6) {
            m2.e("MicroMsg.SameLayer.ExoVideoCacheHandler", "cleanOldVideoCacheFolder exception:%s", th6);
        }
        String strD2 = vj0.b.D();
        String str = (strD2.endsWith("/") ? strD2 : strD2.concat("/")) + "videocache/" + strP + "/";
        try {
            if (!w6.v(str)) {
                m2.s("MicroMsg.SameLayer.ExoVideoCacheHandler", "mkdirs fail 1, maybe file exist", null);
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null && x1VarM.f199922f) {
                    z16 = true;
                }
                if (!z16) {
                    m2.s("MicroMsg.SameLayer.ExoVideoCacheHandler", "mkdirs fail, not dir", null);
                    w6.h(str);
                    if (!w6.v(str)) {
                        m2.s("MicroMsg.SameLayer.ExoVideoCacheHandler", "mkdirs fail 2, no space?", null);
                        return;
                    }
                }
            }
            r6 r6Var = new r6(str);
            this.f325579d = l(new File(w6.i(r6Var.o(), true)), new p(536870912L));
            m2.j("MicroMsg.SameLayer.ExoVideoCacheHandler", "initVideoCacheDataSource, cacheFolder:%s", r6Var.o());
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            q71.a aVar = z.f317062a;
            r rVar = new r(context, aVar, new o71.b(e0.a(context), aVar, 8000, 8000, true));
            i9.c cVar = this.f325579d;
            this.f325580e = new i(cVar, rVar, new w(), new i9.f(cVar, 10485760L), 2, new g(this));
            m2.j("MicroMsg.SameLayer.ExoVideoCacheHandler", "initVideoCacheDataSource, cache:%s", cVar);
        } catch (Throwable th7) {
            m2.e("MicroMsg.SameLayer.ExoVideoCacheHandler", "mkdirs exception:%s", th7);
        }
    }

    public static h o() {
        if (f325578h == null) {
            synchronized (h.class) {
                if (f325578h == null) {
                    f325578h = new h();
                }
            }
        }
        return f325578h;
    }

    @Override // c71.q1
    public void K4(String str) {
        m2.j("MicroMsg.SameLayer.ExoVideoCacheHandler", "removeCache, url: %s", str);
        if (str == null) {
            return;
        }
        if (this.f325579d == null) {
            m2.s("MicroMsg.SameLayer.ExoVideoCacheHandler", "removeCache, cache is null", null);
            return;
        }
        String strL = v1.n().l(str);
        i9.c cVar = this.f325579d;
        NavigableSet navigableSetK = cVar.k(strL);
        if (navigableSetK == null) {
            return;
        }
        Iterator it = navigableSetK.iterator();
        while (it.hasNext()) {
            try {
                cVar.g((k) it.next());
            } catch (i9.a unused) {
            }
        }
    }

    @Override // c71.q1
    public String Q6(String str) {
        return str;
    }

    @Override // c71.q1
    public j W3() {
        return this.f325580e;
    }

    @Override // wg0.b
    public void b() {
        m2.j("MicroMsg.SameLayer.ExoVideoCacheHandler", "unregister VideoCacheService#ExoVideoCacheHandler", null);
    }

    @Override // wg0.b
    public void f() {
        m2.j("MicroMsg.SameLayer.ExoVideoCacheHandler", "register VideoCacheService#ExoVideoCacheHandler", null);
    }

    @Override // c71.q1
    public long i0(String str, long j16, long j17) {
        if (this.f325579d == null) {
            m2.s("MicroMsg.SameLayer.ExoVideoCacheHandler", "getCachedBytes, cache is null", null);
            return 0L;
        }
        long jI0 = this.f325579d.i0(v1.n().l(str), j16, j17);
        m2.j("MicroMsg.SameLayer.ExoVideoCacheHandler", "getCachedBytes, cachedSize:%s, position:%s, length:%s, url:%s", Long.valueOf(jI0), Long.valueOf(j16), Long.valueOf(j17), str);
        return jI0;
    }

    public i9.c l(File file, i9.j jVar) {
        return new i9.r(file, jVar);
    }

    public void n(String url, long j16, long j17) {
        i iVar;
        synchronized (this) {
            if (!this.f325582g) {
                i9.c cVar = this.f325579d;
                if (cVar != null && (iVar = this.f325580e) != null) {
                    this.f325581f = new f(cVar, iVar);
                }
                this.f325582g = true;
            }
        }
        f fVar = this.f325581f;
        if (fVar == null) {
            return;
        }
        o.g(url, "url");
        ConcurrentHashMap concurrentHashMap = fVar.f325576c;
        u0 u0Var = t0.f344539d;
        c cVar2 = new c(url, j16, j17, fVar);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        de5.c cVarJ = t0Var.j(cVar2, 0L);
        o.f(cVarJ, "execute(...)");
        concurrentHashMap.put(url, cVarJ);
    }

    public String p() {
        int iIndexOf;
        int i16;
        String str = com.tencent.mm.app.z.f51272c;
        return (x8.K0(str) || (iIndexOf = str.indexOf(":")) < 0 || str.length() < (i16 = iIndexOf + 1)) ? FlattProperty.PROC_MM : str.substring(i16);
    }
}
