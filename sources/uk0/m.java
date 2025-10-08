package uk0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import ok0.t;
import pk0.c0;
import pk0.s;
import v33.q;

@cv4.b(dependencies = {j4.class})
/* loaded from: classes8.dex */
public final class m extends w implements t {

    /* renamed from: d, reason: collision with root package name */
    public final Map f373558d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Map f373559e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final Handler f373560f = new Handler(Looper.getMainLooper());

    /* renamed from: g, reason: collision with root package name */
    public final Map f373561g = new LinkedHashMap();

    public synchronized qk0.c aa(di5.a bizCreator, String instanceKey) {
        qk0.c cVarA;
        kotlin.jvm.internal.o.g(bizCreator, "bizCreator");
        kotlin.jvm.internal.o.g(instanceKey, "instanceKey");
        cVarA = qk0.c.f337753b.a(((qk0.a) bizCreator.invoke()).f337747a, instanceKey);
        ma(cVarA, bizCreator);
        m2.j("MicroMsg.MagicCardStarterFeatureService", "aquireBiz:" + cVarA, null);
        return cVarA;
    }

    public void da(qk0.c handle, qk0.d dVar, ViewGroup containerView, String frameSetName, String frameSetData, int i16, di5.l lVar) {
        kotlin.jvm.internal.o.g(handle, "handle");
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(frameSetData, "frameSetData");
        c0 c0VarMa = ma(handle, null);
        if (c0VarMa != null) {
            qk0.d dVar2 = dVar == null ? c0VarMa.f327862x.f337748b : dVar;
            String str = c0VarMa.f327863y;
            if (dVar2 == null) {
                m2.e(str, "bindFrameSetView rootConfig nil", null);
                return;
            }
            m2.j(str, "bindFrameSetView rootPath:" + dVar2.f337756a + " frameSetName:" + frameSetName, null);
            zs4.b.g(new s(c0VarMa, dVar2, frameSetName, containerView, false, lVar, i16, frameSetData));
        }
    }

    public void fa(qk0.c handle) {
        kotlin.jvm.internal.o.g(handle, "handle");
        m2.j("MicroMsg.MagicCardStarterFeatureService", "deactiveBiz", null);
        c0 c0VarMa = ma(handle, null);
        if (c0VarMa != null) {
            synchronized (c0VarMa) {
                m2.j(c0VarMa.f327863y, "deactiveBiz", null);
                c0VarMa.e0(false);
            }
        }
        di5.a aVar = (di5.a) ((LinkedHashMap) this.f373559e).get(handle);
        if (aVar != null) {
            double d16 = ((qk0.a) aVar.invoke()).f337752f;
            m2.j("MicroMsg.MagicCardStarterFeatureService", "releaseBiz " + d16 + " later", null);
            if (d16 == 0.0d) {
                sa(handle);
                return;
            }
            if (d16 > 0.0d) {
                Runnable runnable = (Runnable) ((LinkedHashMap) this.f373561g).get(handle);
                if (runnable != null) {
                    this.f373560f.removeCallbacks(runnable);
                }
                l lVar = new l(this, handle);
                this.f373561g.put(handle, lVar);
                this.f373560f.postDelayed(lVar, (long) (1000 * d16));
                m2.j("MicroMsg.MagicCardStarterFeatureService", "releaseBiz " + d16 + " later", null);
            }
        }
    }

    public String ga(qk0.c handle) {
        String strE;
        kotlin.jvm.internal.o.g(handle, "handle");
        c0 c0VarMa = ma(handle, null);
        if (c0VarMa == null) {
            return "";
        }
        j23.t tVarB0 = c0VarMa.b0();
        return (tVarB0 == null || (strE = tVarB0.e()) == null) ? ((w33.e) ((x33.i) n0.c(x33.i.class))).Ba(c0VarMa.f327862x.f337747a) : strE;
    }

    public final synchronized c0 ma(qk0.c cVar, di5.a aVar) {
        c0 c0Var;
        if (cVar == null) {
            m2.e("MicroMsg.MagicCardStarterFeatureService", "getOrCreateBiz, bizHandle nil", null);
            return null;
        }
        Object c0Var2 = ((LinkedHashMap) this.f373558d).get(cVar);
        if (c0Var2 == null) {
            if (aVar != null) {
                i iVar = new i();
                qk0.a bizConfig = (qk0.a) aVar.invoke();
                synchronized (iVar) {
                    kotlin.jvm.internal.o.g(bizConfig, "bizConfig");
                    m2.j("MicroMsg.MagicCardBizFactoryFeatureService", "createBiz", null);
                    c0Var = new c0(bizConfig);
                }
                this.f373558d.put(cVar, c0Var);
                this.f373559e.put(cVar, aVar);
                m2.j("MicroMsg.MagicCardStarterFeatureService", "getOrCreateBiz, create New Biz bizHandle: " + cVar, null);
                c0Var2 = c0Var;
            } else {
                di5.a aVar2 = (di5.a) ((LinkedHashMap) this.f373559e).get(cVar);
                if (aVar2 != null) {
                    i iVar2 = new i();
                    qk0.a bizConfig2 = (qk0.a) aVar2.invoke();
                    synchronized (iVar2) {
                        kotlin.jvm.internal.o.g(bizConfig2, "bizConfig");
                        m2.j("MicroMsg.MagicCardBizFactoryFeatureService", "createBiz", null);
                        c0Var2 = new c0(bizConfig2);
                    }
                    this.f373558d.put(cVar, c0Var2);
                    m2.j("MicroMsg.MagicCardStarterFeatureService", "getOrCreateBiz, create New Biz by bizConfig, bizHandle: " + cVar, null);
                }
            }
        }
        return (c0) c0Var2;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        Map map = q.f378041a;
        for (String str : q.f378041a.keySet()) {
            ((t6) ((j4) n0.c(j4.class))).Ia(str, new k(str));
        }
    }

    public final synchronized void sa(qk0.c cVar) {
        m2.j("MicroMsg.MagicCardStarterFeatureService", "releaseBiz", null);
        c0 c0VarMa = ma(cVar, null);
        if (c0VarMa != null) {
            c0VarMa.I();
        }
        synchronized (qk0.c.f337753b) {
            if (cVar != null) {
                if (((qk0.c) qk0.c.f337754c.remove(cVar.f337755a)) == null) {
                }
            }
            m2.j("MicroMsg.MagicCardStarterHandle", "destroyHandle", null);
        }
        this.f373558d.remove(cVar);
        this.f373559e.remove(cVar);
    }
}
