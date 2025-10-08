package nk0;

import bv4.n0;
import com.tencent.mm.magicbrush.plugin.scl.reporter.MagicSclBrandReporter$PreloadScene;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pk0.d0;
import pk0.f0;
import pk0.j0;
import pk0.m0;
import tk0.g0;
import tk0.i0;

/* loaded from: classes8.dex */
public final class x {

    /* renamed from: a */
    public final String f312494a;

    /* renamed from: b */
    public final String f312495b;

    /* renamed from: c */
    public final f0 f312496c;

    /* renamed from: d */
    public final String f312497d;

    /* renamed from: e */
    public final CopyOnWriteArraySet f312498e;

    /* renamed from: f */
    public int f312499f;

    /* renamed from: g */
    public int f312500g;

    /* renamed from: h */
    public di5.a f312501h;

    /* renamed from: i */
    public di5.a f312502i;

    /* renamed from: j */
    public boolean f312503j;

    /* renamed from: k */
    public MagicSclBrandReporter$PreloadScene f312504k;

    /* renamed from: l */
    public MagicSclViewContainer f312505l;

    /* renamed from: m */
    public boolean f312506m;

    /* renamed from: n */
    public boolean f312507n;

    /* renamed from: o */
    public boolean f312508o;

    /* renamed from: p */
    public int f312509p;

    public x(String name, String id6, f0 f0Var, String bizName, CopyOnWriteArraySet canvasIds, String processName, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        f0Var = (i18 & 4) != 0 ? null : f0Var;
        canvasIds = (i18 & 16) != 0 ? new CopyOnWriteArraySet() : canvasIds;
        if ((i18 & 32) != 0) {
            processName = com.tencent.mm.app.z.f51272c;
            kotlin.jvm.internal.o.f(processName, "getProcessName(...)");
        }
        i16 = (i18 & 64) != 0 ? 0 : i16;
        i17 = (i18 & 128) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(canvasIds, "canvasIds");
        kotlin.jvm.internal.o.g(processName, "processName");
        this.f312494a = name;
        this.f312495b = id6;
        this.f312496c = f0Var;
        this.f312497d = bizName;
        this.f312498e = canvasIds;
        this.f312499f = i16;
        this.f312500g = i17;
        this.f312503j = true;
        this.f312504k = MagicSclBrandReporter$PreloadScene.NoPreload;
    }

    public final void a() {
        if (this.f312508o) {
            return;
        }
        this.f312508o = true;
        f0 f0Var = this.f312496c;
        if (f0Var != null) {
            j0 j0Var = f0Var.f327880i;
            String strO = j0Var.O();
            StringBuilder sb6 = new StringBuilder("attach frameSet#");
            String str = this.f312495b;
            sb6.append(str);
            m2.j(strO, sb6.toString(), null);
            m0 m0Var = j0Var.f327886f;
            m0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appId", f0Var.f327872a);
            jSONObject.put("frameSetRootId", f0Var.f327876e);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("frameSetId", str);
            jSONObject2.put("viewId", this.f312509p);
            jSONObject2.put("frameSetName", this.f312494a);
            jSONArray.put(jSONObject2);
            jSONObject.put("frameSets", jSONArray);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            m0Var.a("surface:frameSet:attach", string);
        }
    }

    public final void b() throws JSONException {
        f0 f0Var = this.f312496c;
        if (f0Var != null) {
            j0 j0Var = f0Var.f327880i;
            m2.j(j0Var.O(), "FrameSetRoot#" + f0Var.f327876e + " bind: " + this, null);
            i0 i0Var = j0Var.f327898u;
            i0Var.getClass();
            i0Var.a(new g0(i0Var, this));
            x xVarAa = ((z) ((ok0.r) n0.c(ok0.r.class))).aa(this);
            HashMap map = j0Var.f327891n;
            String str = xVarAa.f312495b;
            map.put(str, xVarAa);
            ConcurrentHashMap concurrentHashMap = f0Var.f327877f;
            if (concurrentHashMap.containsKey(str)) {
                m2.j(j0Var.O(), xVarAa + " already bound!", null);
            } else {
                m2.j(j0Var.O(), "onBind " + xVarAa, null);
                concurrentHashMap.put(str, xVarAa);
                j0Var.T(f0Var, xVarAa, "");
                xVarAa.f312506m = true;
            }
            if (xVarAa.f312499f <= 0 || xVarAa.f312500g <= 0) {
                return;
            }
            m2.j(j0Var.O(), "frameSet layout, notify size now: " + xVarAa, null);
            zs4.b.g(new d0(f0Var, xVarAa));
        }
    }

    public final void c() {
        if (this.f312508o) {
            this.f312508o = false;
            f0 f0Var = this.f312496c;
            if (f0Var != null) {
                j0 j0Var = f0Var.f327880i;
                String strO = j0Var.O();
                StringBuilder sb6 = new StringBuilder("detach frameSet#");
                String str = this.f312495b;
                sb6.append(str);
                m2.j(strO, sb6.toString(), null);
                m0 m0Var = j0Var.f327886f;
                m0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", f0Var.f327872a);
                jSONObject.put("frameSetRootId", f0Var.f327876e);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("frameSetId", str);
                jSONObject2.put("viewId", this.f312509p);
                jSONObject2.put("frameSetName", this.f312494a);
                jSONArray.put(jSONObject2);
                jSONObject.put("frameSets", jSONArray);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                m0Var.a("surface:frameSet:detach", string);
            }
        }
    }

    public final void d() throws JSONException {
        f0 f0Var = this.f312496c;
        if (f0Var != null) {
            j0 j0Var = f0Var.f327880i;
            m2.j(j0Var.O(), "FrameSetRoot#" + f0Var.f327876e + " init: " + this.f312495b, null);
            x xVarAa = ((z) ((ok0.r) n0.c(ok0.r.class))).aa(this);
            if (xVarAa.f312507n) {
                return;
            }
            j0Var.f327891n.put(xVarAa.f312495b, xVarAa);
            xVarAa.f312507n = true;
            j0Var.X(f0Var, xVarAa);
        }
    }

    public final boolean e() {
        f0 f0Var = this.f312496c;
        if (f0Var == null) {
            return false;
        }
        return f0Var.f327877f.containsKey(((z) ((ok0.r) n0.c(ok0.r.class))).aa(this).f312495b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(x.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.magicbrush.plugin.scl.MagicSclFrameSet");
        return kotlin.jvm.internal.o.b(this.f312495b, ((x) obj).f312495b);
    }

    public final void f() {
        f0 f0Var;
        if (this.f312506m && (f0Var = this.f312496c) != null) {
            f0Var.g(this);
        }
    }

    public final void g(double d16, double d17) throws JSONException {
        f0 f0Var = this.f312496c;
        if (f0Var != null) {
            j0 j0Var = f0Var.f327880i;
            j0Var.getClass();
            m0 m0Var = j0Var.f327886f;
            m0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("frameSetRootId", f0Var.f327876e);
            jSONObject.put("frameSetId", this.f312495b);
            jSONObject.put("frameSetName", this.f312494a);
            jSONObject.put("offsetHeight", d16);
            jSONObject.put("offsetTop", d17);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            m0Var.a("surface:frameSet:scroll", string);
        }
    }

    public final void h(MagicSclViewContainer magicSclViewContainer) {
        MagicSclViewContainer magicSclViewContainer2 = this.f312505l;
        if (kotlin.jvm.internal.o.b(magicSclViewContainer, magicSclViewContainer2)) {
            f();
            return;
        }
        m2.j("MicroMsg.MagicSclFrameSet.SCL", "setViewContainer " + magicSclViewContainer + " for " + this + ' ', null);
        this.f312505l = magicSclViewContainer;
        if (this.f312506m) {
            if (magicSclViewContainer2 != null) {
                magicSclViewContainer2.c();
            }
            ah0.v.V(new w(this, magicSclViewContainer));
            f();
        }
    }

    public int hashCode() {
        return this.f312495b.hashCode();
    }

    public final void i() {
        if (this.f312506m) {
            f0 f0Var = this.f312496c;
            if (f0Var != null) {
                j0 j0Var = f0Var.f327880i;
                String strO = j0Var.O();
                StringBuilder sb6 = new StringBuilder("FrameSetRoot#");
                String str = f0Var.f327876e;
                sb6.append(str);
                sb6.append(" unbind: ");
                sb6.append(this);
                m2.j(strO, sb6.toString(), null);
                HashMap map = j0Var.f327891n;
                String str2 = this.f312495b;
                map.remove(str2);
                f0Var.f327877f.remove(str2);
                z zVar = (z) ((ok0.r) n0.c(ok0.r.class));
                zVar.getClass();
                zVar.f312512e.remove(str2);
                m0 m0Var = j0Var.f327886f;
                m0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("frameSetRootId", str);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("frameSetId", str2);
                jSONObject2.put("viewId", this.f312509p);
                jSONObject2.put("frameSetName", this.f312494a);
                jSONArray.put(jSONObject2);
                jSONObject.put("frameSets", jSONArray);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                m0Var.a("surface:frameSet:destroyed", string);
                int i16 = this.f312509p;
                m2.j("MBDynamicBizContext", "removeCustomView,viewId:" + i16, null);
                j0Var.f295352d.b(i16);
            }
            MagicSclViewContainer magicSclViewContainer = this.f312505l;
            if (magicSclViewContainer != null) {
                magicSclViewContainer.c();
            }
            this.f312501h = null;
            this.f312502i = null;
            this.f312506m = false;
        }
    }

    public final void j(int i16, int i17) {
        m2.j("MicroMsg.MagicSclFrameSet.SCL", "updateSize name:" + this.f312494a + ' ' + i16 + " x " + i17, null);
        ah0.v.V(new v(this, i16, i17));
    }

    public String toString() {
        return "MagicSclFrameSet(" + super.hashCode() + " name='" + this.f312494a + "', bizName='" + this.f312497d + "', id='" + this.f312495b + "', canvasIds=" + a0.a(this.f312498e) + ", container=" + this.f312505l + ", isClip=" + this.f312503j + ", size=" + this.f312499f + 'x' + this.f312500g + " root=" + this.f312496c + ", pScene=" + this.f312504k + ", init=" + this.f312507n + ", bound=" + this.f312506m + ')';
    }
}
