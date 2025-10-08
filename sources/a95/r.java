package a95;

import android.util.SparseArray;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.view.TextureRegistry;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public i f1922a;

    /* renamed from: b, reason: collision with root package name */
    public a1 f1923b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1925d;

    /* renamed from: f, reason: collision with root package name */
    public b95.g0 f1927f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f1928g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1929h;

    /* renamed from: i, reason: collision with root package name */
    public int f1930i;

    /* renamed from: k, reason: collision with root package name */
    public int f1932k;

    /* renamed from: n, reason: collision with root package name */
    public TextureRegistry f1935n;

    /* renamed from: o, reason: collision with root package name */
    public o95.a f1936o;

    /* renamed from: p, reason: collision with root package name */
    public final SparseArray f1937p;

    /* renamed from: q, reason: collision with root package name */
    public final ConcurrentSkipListSet f1938q;

    /* renamed from: r, reason: collision with root package name */
    public int f1939r;

    /* renamed from: c, reason: collision with root package name */
    public de4.t f1924c = de4.t.MP_ROOM_TYPE_VIDEO;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f1926e = new WeakReference(null);

    /* renamed from: j, reason: collision with root package name */
    public int f1931j = 8;

    /* renamed from: l, reason: collision with root package name */
    public int f1933l = 32;

    /* renamed from: m, reason: collision with root package name */
    public final b95.w f1934m = new k(this);

    public r() {
        b();
        this.f1937p = new SparseArray();
        this.f1938q = new ConcurrentSkipListSet();
    }

    public final de4.z a(long j16) {
        m2.j("MicroMsg.VoIPMPRenderController", "blackscreen: " + this.f1922a + " for mid " + j16, null);
        if (this.f1922a == null) {
            TextureRegistry textureRegistry = this.f1935n;
            if (textureRegistry == null) {
                this.f1938q.add(Long.valueOf(j16));
            } else {
                d(textureRegistry);
            }
        }
        i iVar = this.f1922a;
        b bVarA = iVar != null ? iVar.a((int) j16) : null;
        de4.z zVar = new de4.z();
        zVar.f210794f = bVarA != null ? bVarA.f1836b : 1.0d;
        boolean[] zArr = zVar.f210797i;
        zArr[3] = true;
        zVar.f210793e = bVarA != null ? bVarA.f1837c : 0L;
        zArr[2] = true;
        zVar.f210792d = bVarA != null ? bVarA.f1835a : 0L;
        zArr[1] = true;
        zVar.f210795g = bVarA != null ? bVarA.f1838d : 0.0d;
        zArr[4] = true;
        zVar.f210796h = bVarA != null ? bVarA.f1839e : 0.0d;
        zArr[5] = true;
        return zVar;
    }

    public final synchronized void b() {
        if (this.f1923b == null) {
            a1 a1Var = new a1(c.f1841a, this.f1934m, b95.h0.f13595a.a());
            a1Var.f1818h = new l(this);
            di5.a aVar = i95.d.f268583a;
            i95.d.f268583a = new m(this);
            if (this.f1927f == null) {
                this.f1927f = new b95.g0();
            }
            b95.g0 g0Var = this.f1927f;
            if (g0Var != null) {
                g0Var.f13584i = new n(this, null);
            }
            b95.g0 g0Var2 = this.f1927f;
            if (g0Var2 != null) {
                g0Var2.f13585m = new o(this, null);
            }
            b95.g0 g0Var3 = this.f1927f;
            if (g0Var3 != null) {
                g0Var3.a(this.f1939r);
            }
            i iVar = this.f1922a;
            if (iVar != null) {
                iVar.f1871e = this.f1939r;
            }
            this.f1923b = a1Var;
        }
    }

    public final boolean c() {
        b95.g0 g0Var = this.f1927f;
        boolean z16 = g0Var != null ? g0Var.f13580e : true;
        m2.j("MicroMsg.VoIPMPRenderController", "isCameraPause " + z16, null);
        return z16;
    }

    public final void d(TextureRegistry flutterTextureRegisterHelper) {
        kotlin.jvm.internal.o.g(flutterTextureRegisterHelper, "flutterTextureRegisterHelper");
        this.f1935n = flutterTextureRegisterHelper;
        if (this.f1922a == null) {
            m2.j("MicroMsg.VoIPMPRenderController", "registerFlutterTextureRegister ", null);
            i iVar = new i(flutterTextureRegisterHelper);
            this.f1922a = iVar;
            SparseArray sparseArray = this.f1937p;
            int size = sparseArray.size();
            for (int i16 = 0; i16 < size; i16++) {
                int iKeyAt = sparseArray.keyAt(i16);
                d dVar = (d) sparseArray.valueAt(i16);
                a(iKeyAt);
                iVar.b(iKeyAt, dVar.f1845b, dVar.f1846c, dVar.f1847d);
            }
            sparseArray.clear();
            ConcurrentSkipListSet concurrentSkipListSet = this.f1938q;
            Iterator it = concurrentSkipListSet.iterator();
            while (it.hasNext()) {
                Long l16 = (Long) it.next();
                kotlin.jvm.internal.o.d(l16);
                a(l16.longValue());
            }
            concurrentSkipListSet.clear();
            SparseArray sparseArray2 = iVar.f1869c;
            int size2 = sparseArray2.size();
            for (int i17 = 0; i17 < size2; i17++) {
                int iKeyAt2 = sparseArray2.keyAt(i17);
                m2.j("MicroMsg.ILinkVoIP.FlutterTextureManager", "refresh render texture" + iKeyAt2, null);
                iVar.a(iKeyAt2);
                de4.z zVar = new de4.z();
                zVar.f210792d = ((a) iVar.f1868b.get(iKeyAt2)).f1804d.id();
                boolean[] zArr = zVar.f210797i;
                zArr[1] = true;
                zVar.f210793e = ((d) sparseArray2.get(iKeyAt2)) != null ? r8.f1847d : 0L;
                zArr[2] = true;
                d dVar2 = (d) sparseArray2.get(iKeyAt2);
                if (dVar2 != null) {
                    int i18 = dVar2.f1846c;
                    dDoubleValue = Double.valueOf(i18 != 0 ? dVar2.f1845b / i18 : 1.0d).doubleValue();
                }
                zVar.f210794f = dDoubleValue;
                zArr[3] = true;
                double d16 = 0.0d;
                zVar.f210795g = ((d) sparseArray2.get(iKeyAt2)) != null ? r8.f1845b : 0.0d;
                zArr[4] = true;
                d dVar3 = (d) sparseArray2.get(iKeyAt2);
                if (dVar3 != null) {
                    d16 = dVar3.f1846c;
                }
                zVar.f210796h = d16;
                zArr[5] = true;
                iVar.f1870d.put(Integer.valueOf(iKeyAt2), Boolean.TRUE);
                com.tencent.mm.plugin.voipmp.platform.f0.f167272b.E(iKeyAt2, zVar, g.f1858a);
            }
            iVar.f1872f = new p(this);
        }
    }

    public final void e() {
        m2.j("MicroMsg.VoIPMPRenderController", "releaseVideoResource", null);
        b95.g0 g0Var = this.f1927f;
        if (g0Var != null) {
            m2.j("MicroMsg.ILinkVoIPCameraHelper", "stopCamera: ", null);
            g0Var.f13587o = false;
            rd4.a aVar = g0Var.f13581f;
            if (aVar != null) {
                aVar.e();
            }
        }
        this.f1927f = null;
        f(false);
        a1 a1Var = this.f1923b;
        if (a1Var != null) {
            m2.j("MicroMsg.MVR.VoIPMPRenderLogic", "release released " + a1Var.f1820j, null);
            if (!a1Var.f1820j) {
                a1Var.f1820j = true;
                kotlinx.coroutines.y0.e(a1Var.f1816f, null, 1, null);
                boolean z16 = a1Var.f1821k;
                ConcurrentHashMap concurrentHashMap = a1Var.f1822l;
                n95.d dVar = a1Var.f1819i;
                kotlinx.coroutines.l.d(dVar.f309461a, null, null, new n95.c(dVar, concurrentHashMap, z16, null), 3, null);
                SparseArray sparseArray = a1Var.f1833w;
                sparseArray.clear();
                int size = sparseArray.size();
                for (int i16 = 0; i16 < size; i16++) {
                    sparseArray.keyAt(i16);
                    ((u) sparseArray.valueAt(i16)).f1950a.release();
                }
                sparseArray.clear();
                a1Var.f1831u.close();
                ((b95.j) a1Var.f1832v.getValue()).close();
                g95.n nVar = a1Var.f1814d;
                kotlinx.coroutines.l.d((kotlinx.coroutines.x0) nVar.f236927m.getValue(), null, null, new s0(a1Var, null), 3, null);
                kotlinx.coroutines.l.d((kotlinx.coroutines.x0) nVar.f236925h.getValue(), null, null, new t0(a1Var, null), 3, null);
                kotlinx.coroutines.l.d(nVar.f236923f, null, null, new u0(a1Var, null), 3, null);
                nVar.close();
                StringBuilder sb6 = new StringBuilder("ILinkVoIPRenderLogic release: close hander: ");
                int i17 = a1Var.f1813c;
                sb6.append(i17);
                m2.j("MicroMsg.MVR.VoIPMPRenderLogic", sb6.toString(), null);
                if (i17 == 1) {
                    a1Var.f1830t.close();
                }
            }
        }
        this.f1923b = null;
        i iVar = this.f1922a;
        if (iVar == null) {
            this.f1932k = 16;
        }
        if (iVar != null) {
            m2.j("MicroMsg.ILinkVoIP.FlutterTextureManager", "release All", null);
            SparseArray sparseArray2 = iVar.f1868b;
            int size2 = sparseArray2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                int iKeyAt = sparseArray2.keyAt(i18);
                a target = (a) sparseArray2.valueAt(i18);
                e eVar = iVar.f1872f;
                if (eVar != null) {
                    kotlin.jvm.internal.o.g(target, "target");
                    a1 a1Var2 = ((p) eVar).f1911a.f1923b;
                    if (a1Var2 != null) {
                        a1Var2.g(iKeyAt, target);
                    }
                }
                target.f1804d.release();
            }
            sparseArray2.clear();
            SparseArray sparseArray3 = iVar.f1869c;
            int size3 = sparseArray3.size();
            int i19 = 0;
            for (int i26 = 0; i26 < size3; i26++) {
                int iKeyAt2 = sparseArray3.keyAt(i26);
                if (iVar.f1870d.get(Integer.valueOf(iKeyAt2)) == null) {
                    if (iKeyAt2 == iVar.f1871e) {
                        ((s95.o) bv4.n0.c(s95.o.class)).u2(2093L, 27L, 1L);
                        iVar.f1873g |= 1;
                    } else {
                        i19++;
                    }
                }
            }
            if (i19 > 0) {
                ((s95.o) bv4.n0.c(s95.o.class)).u2(2093L, 28L, i19);
                iVar.f1873g |= 2;
            }
            sparseArray2.clear();
            iVar.f1871e = 0;
        }
        this.f1922a = null;
        this.f1928g = false;
    }

    public final void f(boolean z16) {
        m2.j("MicroMsg.VoIPMPRenderController", "setVirtualBackground() called with: vbon = " + z16, null);
        this.f1925d = z16;
        b95.i0 i0Var = (b95.i0) this.f1926e.get();
        if (i0Var != null) {
            i0Var.d(this.f1925d);
        }
    }

    public final void g(int i16) {
        b95.g0 g0Var = this.f1927f;
        if (g0Var == null || i16 == 0 || !g0Var.b()) {
            return;
        }
        if (ProcessUIResumedStateOwner.INSTANCE.isForeground()) {
            m2.s("MicroMsg.ILinkVoIPCameraHelper", "current camera on and exchange resolution", null);
            kotlinx.coroutines.l.d(g0Var.f13579d, null, null, new b95.e0(i16, g0Var, null), 3, null);
        } else {
            m2.j("MicroMsg.ILinkVoIPCameraHelper", "startCamera: not in foreground, delay open cam", null);
            g0Var.f13587o = true;
        }
    }

    public final void h(de4.n mainUiScene) {
        kotlin.jvm.internal.o.g(mainUiScene, "mainUiScene");
        this.f1928g = mainUiScene != de4.n.MAIN_UI_CALL_END;
        this.f1929h = mainUiScene == de4.n.MAIN_UI_TALKING;
    }
}
