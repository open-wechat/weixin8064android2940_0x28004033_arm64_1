package gv;

import android.app.Activity;
import android.content.Context;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class v0 extends pk0.j0 {
    public final HashMap A;
    public di5.a B;
    public boolean C;
    public final p0 D;

    /* renamed from: x */
    public final ev.t f256342x;

    /* renamed from: y */
    public final CopyOnWriteArrayList f256343y;

    /* renamed from: z */
    public WeakReference f256344z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(ev.t flutterPlugin) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(flutterPlugin, "flutterPlugin");
        this.f256342x = flutterPlugin;
        this.f256343y = new CopyOnWriteArrayList();
        this.A = new HashMap(2);
        flutterPlugin.f224086q = new WeakReference(this);
        ((rd5.t0) rd5.t0.f344539d).p(new h0(this));
        this.D = new p0(this);
    }

    @Override // l23.e
    public Activity B() {
        WeakReference weakReference = this.f256344z;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    @Override // l23.s
    public j23.i E(String containerTag) {
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        return new o0(this);
    }

    @Override // pk0.j0
    public void I() {
        String str;
        m2.o("MicroMsg.MagicBrandBaseBiz", "destroy", new Object[0]);
        ev.t tVar = this.f256342x;
        tVar.getClass();
        zs4.b.g(new lk0.v(tVar));
        HashMap map = this.A;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            pk0.f0 f0Var = (pk0.f0) ((Map.Entry) it.next()).getValue();
            if (f0Var != null && (str = f0Var.f327876e) != null) {
                tVar.c(str);
            }
        }
        map.clear();
        super.I();
        if (vs4.c.a()) {
            this.f256343y.clear();
        }
    }

    @Override // pk0.j0
    public void P() {
        super.P();
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        pk0.f0 f0VarG = G(this, context, L(), "frames", "", true);
        ev.t tVar = this.f256342x;
        tVar.getClass();
        tVar.f298528e.put(f0VarG.f327876e, f0VarG);
        this.A.put("frames", f0VarG);
    }

    @Override // pk0.j0
    public boolean R() {
        WeakReference weakReference = this.f256344z;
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
        m2.j("MicroMsg.MagicBrandBaseBiz", "onConnException foreground: " + zIsForeground + ", bizName:" + L(), null);
        super.S7();
        if (vs4.c.a() && (weakReference = this.f256344z) != null && (activity = (Activity) weakReference.get()) != null) {
            ah0.v.V(new t0(activity));
        }
        if (!zIsForeground) {
            p0 p0Var = this.D;
            processUIResumedStateOwner.removeLifecycleCallback(p0Var);
            processUIResumedStateOwner.addLifecycleCallback(p0Var);
        } else {
            ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicBrandDisconnectWhenAttach", 1, L(), 1.0f);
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
        CopyOnWriteArrayList<pk0.g0> copyOnWriteArrayList = this.f327888h;
        if (!copyOnWriteArrayList.isEmpty()) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(copyOnWriteArrayList, 10));
            for (pk0.g0 g0Var : copyOnWriteArrayList) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(g0Var.f327881a);
                sb6.append('|');
                String str = g0Var.f327882b;
                int length = str.length();
                if (length > 50) {
                    length = 50;
                }
                String strSubstring = str.substring(0, length);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                sb6.append(strSubstring);
                arrayList.add(sb6.toString());
            }
            List listQ0 = ph5.n0.Q0(arrayList);
            tk0.l0 l0Var = tk0.l0.f365117a;
            String bizName = L();
            kotlin.jvm.internal.o.g(bizName, "bizName");
            lf0.e eVar = new lf0.e();
            Iterator it = listQ0.iterator();
            while (it.hasNext()) {
                eVar.q((String) it.next());
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bizName", bizName);
            jSONObject.put("event", listQ0);
            bv4.m mVarC = bv4.n0.c(y33.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            y33.i.J7((y33.i) mVarC, "MagicBrandNotSendPendingEvents", 0, wk5.i0.s(string, ',', ';', false, 4, null), 0.0f, 8, null);
        }
    }

    @Override // pk0.j0, j23.q
    public void b() {
        j23.e0 e0Var;
        if (vs4.c.a() && (e0Var = this.f327887g) != null) {
            kotlin.jvm.internal.o.d(e0Var);
            synchronized (e0Var) {
                for (j0 j0Var : this.f256343y) {
                    j23.e0 e0Var2 = this.f327887g;
                    kotlin.jvm.internal.o.d(e0Var2);
                    ((p23.r0) e0Var2).q(j0Var.f256294a, j0Var.f256295b);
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
        buildConfig.a(ph5.p1.b(new ak0.g(), new ak0.e(), new ak0.f()));
        super.f0(buildConfig);
    }

    public void h0(String testJs, di5.l lVar) {
        kotlin.jvm.internal.o.g(testJs, "testJs");
        if (!vs4.c.a()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.e("MicroMsg.MagicBrandBaseBiz", "hy: not permitted env to eval test js!!!", null);
            if (lVar != null) {
                lVar.invoke(StateEvent.ProcessResult.FAILED);
                return;
            }
            return;
        }
        j23.e0 e0Var = this.f327887g;
        kotlin.jvm.internal.o.d(e0Var);
        synchronized (e0Var) {
            if (this.f327889i) {
                j23.e0 e0Var2 = this.f327887g;
                if (e0Var2 != null) {
                    ((p23.r0) e0Var2).q(testJs, lVar);
                }
            } else {
                this.f256343y.add(new j0(testJs, lVar));
            }
        }
    }

    @Override // pk0.j0, j23.q
    public void onCreated() {
        super.onCreated();
    }
}
