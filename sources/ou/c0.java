package ou;

import android.app.Activity;
import android.content.Context;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.plugin.appbrand.jsapi.o8;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.plugin.magicbrush.w3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import ph5.p1;

/* loaded from: classes8.dex */
public abstract class c0 extends pk0.j0 {
    public final HashMap A;
    public di5.a B;
    public boolean C;
    public final HashSet D;
    public final HashSet E;
    public final x F;

    /* renamed from: x */
    public final mu.v f322371x;

    /* renamed from: y */
    public final CopyOnWriteArrayList f322372y;

    /* renamed from: z */
    public WeakReference f322373z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(mu.v flutterPlugin) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(flutterPlugin, "flutterPlugin");
        this.f322371x = flutterPlugin;
        this.f322372y = new CopyOnWriteArrayList();
        this.A = new HashMap(2);
        String bizName = L();
        kotlin.jvm.internal.o.g(bizName, "bizName");
        Set setC = p1.c(new r33.a(bizName), new r33.d(bizName), new m33.f(), new m33.d(), new d33.l(), new i33.j(), new i33.k(), new j33.c(), new j33.b(), new d33.c(), new m33.c(), new d33.i(), new d33.m(), new d33.e(), new tu.b(), new tu.a(), new su.a(), new qu.b(), new ru.b(), new pu.a());
        ph5.n0.M0(((k5) ((w3) bv4.n0.c(w3.class))).ma(bizName), setC);
        HashSet hashSetB = p1.b(((h4) bv4.n0.c(h4.class)).Ab(763).getClass().getName());
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarAb = ((h4) bv4.n0.c(h4.class)).Ab(508);
        kotlin.jvm.internal.o.e(j0VarAb, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        String strL = L();
        r4 r4Var = (r4) ((r3) bv4.n0.c(r3.class));
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarAb2 = ((h4) bv4.n0.c(h4.class)).Ab(408);
        kotlin.jvm.internal.o.e(j0VarAb2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        String strL2 = L();
        r4 r4Var2 = (r4) ((r3) bv4.n0.c(r3.class));
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarAb3 = ((h4) bv4.n0.c(h4.class)).Ab(764);
        kotlin.jvm.internal.o.e(j0VarAb3, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        HashSet hashSetB2 = p1.b(r4Var.fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb, strL), r4Var2.fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb2, strL2), ((r4) ((r3) bv4.n0.c(r3.class))).fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb3, L()));
        hashSetB2.addAll(setC);
        this.D = hashSetB2;
        String name = ((h4) bv4.n0.c(h4.class)).Ab(o8.CTRL_INDEX).getClass().getName();
        String name2 = ((h4) bv4.n0.c(h4.class)).Ab(66505).getClass().getName();
        String name3 = ((h4) bv4.n0.c(h4.class)).Ab(66506).getClass().getName();
        String name4 = ((h4) bv4.n0.c(h4.class)).Ab(66648).getClass().getName();
        new x61.a1();
        HashSet hashSetB3 = p1.b(name, name2, name3, name4, x61.a1.class.getName());
        hashSetB3.addAll(hashSetB);
        this.E = hashSetB3;
        flutterPlugin.f306918q = new WeakReference(this);
        ((rd5.t0) rd5.t0.f344539d).p(new q(this));
        this.F = new x(this);
    }

    @Override // l23.e
    public Activity B() {
        WeakReference weakReference = this.f322373z;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    @Override // l23.s
    public j23.i E(String containerTag) {
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        return new w(this);
    }

    @Override // pk0.j0
    public void I() {
        String str;
        m2.o("MicroMsg.MagicEcsTLBaseBiz", "destroy", new Object[0]);
        mu.v vVar = this.f322371x;
        vVar.getClass();
        zs4.b.g(new lk0.v(vVar));
        HashMap map = this.A;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            pk0.f0 f0Var = (pk0.f0) ((Map.Entry) it.next()).getValue();
            if (f0Var != null && (str = f0Var.f327876e) != null) {
                vVar.c(str);
            }
        }
        map.clear();
        super.I();
        if (vs4.c.a()) {
            this.f322372y.clear();
        }
    }

    @Override // pk0.j0
    public void P() {
        super.P();
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pk0.f0 f0VarG = G(this, context, L(), "frames", "", true);
        mu.v vVar = this.f322371x;
        vVar.getClass();
        vVar.f298528e.put(f0VarG.f327876e, f0VarG);
        this.A.put("frames", f0VarG);
    }

    @Override // pk0.j0
    public boolean R() {
        WeakReference weakReference = this.f322373z;
        if (weakReference != null) {
            kotlin.jvm.internal.o.d(weakReference);
            if (weakReference.get() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // pk0.j0, j23.q
    public void S7() {
        WeakReference weakReference;
        Activity activity;
        this.f327890m.f327920a.clear();
        ProcessUIResumedStateOwner processUIResumedStateOwner = ProcessUIResumedStateOwner.INSTANCE;
        boolean zIsForeground = processUIResumedStateOwner.isForeground();
        m2.j("MicroMsg.MagicEcsTLBaseBiz", "onConnException foreground: " + zIsForeground + ", bizName:" + L(), null);
        super.S7();
        if (vs4.c.a() && (weakReference = this.f322373z) != null && (activity = (Activity) weakReference.get()) != null) {
            ah0.v.V(new b0(activity));
        }
        if (!zIsForeground) {
            x xVar = this.F;
            processUIResumedStateOwner.removeLifecycleCallback(xVar);
            processUIResumedStateOwner.addLifecycleCallback(xVar);
        } else {
            di5.a aVar = this.B;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    @Override // pk0.j0
    public void W(pk0.f0 root) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        super.W(root);
    }

    @Override // pk0.j0, j23.q
    public void b() {
        j23.e0 e0Var;
        if (vs4.c.a() && (e0Var = this.f327887g) != null) {
            kotlin.jvm.internal.o.d(e0Var);
            synchronized (e0Var) {
                Iterator it = this.f322372y.iterator();
                if (it.hasNext()) {
                    s.e.a(it.next());
                    kotlin.jvm.internal.o.d(this.f327887g);
                    throw null;
                }
            }
        }
        super.b();
    }

    @Override // pk0.j0
    public void d0(String key, String value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        super.d0(key, value);
    }

    @Override // pk0.j0
    public void f0(MBBuildConfig buildConfig) {
        kotlin.jvm.internal.o.g(buildConfig, "buildConfig");
        buildConfig.f139140t = ((y33.i) bv4.n0.c(y33.i.class)).ah(1.0E-5f);
        buildConfig.a(p1.b(new ak0.g(), new ak0.e(), new ak0.f()));
        buildConfig.a(this.D);
        n4.a(buildConfig, this.E);
        super.f0(buildConfig);
    }

    @Override // pk0.j0, j23.q
    public void onCreated() {
        super.onCreated();
    }
}
