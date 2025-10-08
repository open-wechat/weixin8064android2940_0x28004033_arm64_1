package kb4;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.mm.xeffect.effect.VLogEffectJNI;
import eo.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.h0;
import l65.h;
import l65.j;
import l65.m;
import ph5.b0;
import ra5.k;
import ra5.o;
import ra5.p;
import ra5.y;
import wm4.a3;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: e */
    public static a f288276e;

    /* renamed from: f */
    public static EffectManager f288277f;

    /* renamed from: i */
    public static final List f288280i;

    /* renamed from: a */
    public static final g f288272a = new g();

    /* renamed from: b */
    public static final String f288273b = vj0.b.e() + "image_enhancement_result";

    /* renamed from: c */
    public static final LinkedList f288274c = new LinkedList();

    /* renamed from: d */
    public static final LinkedList f288275d = new LinkedList();

    /* renamed from: g */
    public static final HashMap f288278g = new HashMap();

    /* renamed from: h */
    public static final HashMap f288279h = new HashMap();

    static {
        o[] oVarArrValues = o.values();
        ArrayList arrayList = new ArrayList(oVarArrValues.length);
        for (o oVar : oVarArrValues) {
            arrayList.add(Integer.valueOf(oVar.ordinal()));
        }
        f288280i = arrayList;
    }

    public final int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        Pair pair = (Pair) f288279h.get(str);
        Integer num = pair != null ? (Integer) pair.first : null;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final EffectManager b() {
        return f288277f;
    }

    public final synchronized void c(EffectManager effectManager) {
        m2.j("MicroMsg.LocalEffectManager", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        if (f288277f == null && q.b("xlab")) {
            if (effectManager == null) {
                effectManager = new EffectManager();
            }
            f288277f = effectManager;
        }
        f288276e = new a(null, 0, 3, null);
        StringBuilder sb6 = new StringBuilder("initVideoEnhancementEffect effectId:");
        a aVar = f288276e;
        sb6.append(aVar != null ? Long.valueOf(aVar.a()) : null);
        m2.j("MicroMsg.LocalEffectManager", sb6.toString(), null);
    }

    public final synchronized void d() {
        m2.j("MicroMsg.LocalEffectManager", "reset", null);
        EffectManager effectManager = f288277f;
        if (effectManager != null) {
            effectManager.f();
        }
        f288278g.clear();
    }

    public final void e(List pathList) throws IOException {
        Bitmap bitmap;
        kotlin.jvm.internal.o.g(pathList, "pathList");
        f288278g.clear();
        m mVar = m.f296207a;
        int i16 = m.f296208b;
        m.f296208b = 2000;
        mVar.a();
        Iterator it = pathList.iterator();
        while (it.hasNext()) {
            String path = (String) it.next();
            g gVar = f288272a;
            kotlin.jvm.internal.o.g(path, "path");
            Object obj = new Object();
            m2.j("MicroMsg.LocalEffectManager", "getImageEnhancementBitmap path:".concat(path), null);
            try {
                i1 i1Var = new i1(path, 1, 0);
                h1 h1Var = new h1(b0.c(i1Var));
                gVar.g(h1Var, true);
                int iA = gVar.a(path);
                if (((ArrayList) f288280i).contains(Integer.valueOf(iA))) {
                    gVar.h(iA);
                }
                h0 h0Var = new h0();
                h1Var.q(f288277f);
                h hVarB = h.f296176h.b(h1Var.e());
                j jVar = i1Var.f165556l;
                hVarB.setSize(jVar.f296196k, jVar.f296197l);
                hVarB.a(b0.c(100L), new c(i1Var, h0Var, obj));
                synchronized (obj) {
                    try {
                        obj.wait();
                    } catch (Exception e16) {
                        m2.n("MicroMsg.LocalEffectManager", e16, "", new Object[0]);
                    }
                }
                gVar.g(h1Var, false);
                bitmap = (Bitmap) h0Var.f292782d;
            } catch (Exception e17) {
                m2.e("MicroMsg.LocalEffectManager", "getImageEnhancementBitmap parse track fail path:" + path + ", error:" + e17.getLocalizedMessage(), null);
                bitmap = null;
            }
            if (bitmap != null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(f288273b);
                sb6.append('/');
                boolean z16 = x8.f182599a;
                sb6.append(SystemClock.elapsedRealtime());
                String string = sb6.toString();
                x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, string, false);
                HashMap map = f288278g;
                map.put(path, string);
                m2.j("MicroMsg.LocalEffectManager", "save enhancement image result in " + string + ", origin:" + path, null);
                if (map.size() == pathList.size()) {
                    m2.j("MicroMsg.LocalEffectManager", "save enhancement image result finish", null);
                }
            }
        }
        m mVar2 = m.f296207a;
        m.f296208b = i16;
        m2.j("MicroMsg.LocalEffectManager", "save enhancement image result finish return", null);
    }

    public final void f(i1 track, int i16) {
        kotlin.jvm.internal.o.g(track, "track");
        Iterator it = f288274c.iterator();
        if (it.hasNext()) {
            s.e.a(it.next());
            throw null;
        }
        s.e.a(null);
        EffectManager effectManager = f288277f;
        j jVar = track.f165556l;
        if (effectManager != null) {
            y yVar = jVar.f296202q.f296217b;
            effectManager.n(yVar != null ? yVar.f343884a : 0L);
        }
        l65.o oVar = jVar.f296202q;
        oVar.f296217b = null;
        track.f165554j = -1;
        oVar.f296216a = "";
        oVar.f296218c = 0L;
    }

    public final void g(h1 h1Var, boolean z16) {
        p pVar;
        a aVar = f288276e;
        if (aVar != null) {
            if (z16 && aVar.f288262a == null) {
                EffectManager effectManager = f288277f;
                y yVarG = effectManager != null ? effectManager.g(k.ImageEnhanceEffect) : null;
                EffectManager effectManager2 = f288277f;
                if (effectManager2 != null) {
                    effectManager2.c(yVarG);
                }
                aVar.f288262a = yVarG instanceof p ? (p) yVarG : null;
            } else if (!z16 && (pVar = aVar.f288262a) != null) {
                EffectManager effectManager3 = f288277f;
                if (effectManager3 != null) {
                    effectManager3.n(pVar.f343884a);
                }
                aVar.f288262a = null;
            }
            if (h1Var != null) {
                h1Var.f165532i = z16;
            }
            if (z16) {
                vb4.b.f380871a.a();
                if (h1Var != null) {
                    h1Var.f165524a.a(new e(h1Var));
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("setVideoEnhancement enable:");
        sb6.append(z16);
        sb6.append(", effectId:");
        a aVar2 = f288276e;
        sb6.append(aVar2 != null ? Long.valueOf(aVar2.a()) : null);
        sb6.append(", rangeId:");
        a aVar3 = f288276e;
        sb6.append(aVar3 != null ? aVar3.f288262a : null);
        m2.j("MicroMsg.LocalEffectManager", sb6.toString(), null);
    }

    public final void h(int i16) {
        if (i16 < 0) {
            m2.e("MicroMsg.LocalEffectManager", "setVideoEnhancementScene error:" + i16, null);
            return;
        }
        a aVar = f288276e;
        if (aVar != null) {
            if (aVar.a() > 0) {
                m2.j("MicroMsg.LocalEffectManager", "setVideoEnhancementScene, effectId:" + aVar.a() + ", scene:" + i16, null);
                p pVar = aVar.f288262a;
                if (pVar != null) {
                    VLogEffectJNI.INSTANCE.setScene$renderlib_release(pVar.f343886c, i16);
                }
                aVar.f288263b = i16;
            }
            boolean z16 = r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_SHOW_IMAGE_ENHANCEMENT_FACE_LANDMARKS_INT_SYNC", 0) == 1;
            a aVar2 = f288276e;
            if (aVar2 == null || aVar2.a() <= 0) {
                return;
            }
            m2.j("MicroMsg.LocalEffectManager", "setVideoEnhancementShowFaceLandmarks, show:" + z16, null);
            p pVar2 = aVar2.f288262a;
            if (pVar2 != null) {
                VLogEffectJNI.INSTANCE.setShowLandmarks$renderlib_release(pVar2.f343886c, z16);
            }
        }
    }

    public final void i() {
        StringBuilder sb6 = new StringBuilder();
        a3 a3Var = a3.f393682a;
        sb6.append(a3.f393686e);
        sb6.append('/');
        sb6.append(a3.f393692k);
        if (!w6.k(sb6.toString())) {
            m2.e("MicroMsg.LocalEffectManager", "tryCreateX3DGlobalContext model not exist!", null);
        } else {
            m2.j("MicroMsg.LocalEffectManager", "start tryCreateX3DGlobalContext", null);
            m2.j("MicroMsg.LocalEffectManager", "tryCreateX3DGlobalContext finish", null);
        }
    }

    public final synchronized void j() {
        f288274c.clear();
        m2.j("MicroMsg.LocalEffectManager", "clear", null);
        f288279h.clear();
        EffectManager effectManager = f288277f;
        if (effectManager != null) {
            effectManager.k();
        }
        f288277f = null;
        f288276e = null;
        w6.f(f288273b);
        f288278g.clear();
    }
}
