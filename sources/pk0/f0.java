package pk0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_magic_brush.MagicBrushResponse;
import com.tencent.wechat.zidl.MagicBrushResponseCaller;
import com.tencent.zidl2.ZidlBrushApiManagerCaller;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p23.r0;
import rd5.t0;

/* loaded from: classes8.dex */
public final class f0 {

    /* renamed from: a */
    public final String f327872a;

    /* renamed from: b */
    public final String f327873b;

    /* renamed from: c */
    public final String f327874c;

    /* renamed from: d */
    public final String f327875d;

    /* renamed from: e */
    public final String f327876e;

    /* renamed from: f */
    public final ConcurrentHashMap f327877f;

    /* renamed from: g */
    public boolean f327878g;

    /* renamed from: h */
    public boolean f327879h;

    /* renamed from: i */
    public final /* synthetic */ j0 f327880i;

    public f0(j0 j0Var, String appId, String appContextId, String path, String query, String id6, WeakReference wkContext, boolean z16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(appContextId, "appContextId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(wkContext, "wkContext");
        this.f327880i = j0Var;
        this.f327872a = appId;
        this.f327873b = appContextId;
        this.f327874c = path;
        this.f327875d = query;
        this.f327876e = id6;
        this.f327877f = new ConcurrentHashMap();
        this.f327879h = z16;
    }

    public static void b(f0 f0Var, String data, String frameSetName, String str, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            str = null;
        }
        f0Var.getClass();
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        lf0.g gVar = new lf0.g();
        gVar.h("frameSetName", frameSetName);
        gVar.h("data", data);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        f0Var.a(string, str);
    }

    public final void a(String data, String str) {
        kotlin.jvm.internal.o.g(data, "data");
        j0 j0Var = this.f327880i;
        j0Var.getClass();
        m0 m0Var = j0Var.f327886f;
        m0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", this.f327872a);
        jSONObject.put("frameSetRootId", this.f327876e);
        jSONObject.put("data", data);
        if (str == null) {
            str = "";
        }
        jSONObject.put("extInfo", str);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSetRoot:dataChange", string);
    }

    public final void c() {
        m2.j(this.f327880i.O(), "FrameSetRoot#" + this.f327876e + " destroy: " + this.f327872a, null);
        LinkedList<nk0.x> linkedList = new LinkedList(this.f327877f.values());
        j0 j0Var = this.f327880i;
        for (nk0.x xVar : linkedList) {
            xVar.i();
            m2.j(j0Var.O(), "frameSetWithRoot unBind " + xVar.f312495b, null);
        }
        LinkedList linkedList2 = new LinkedList(this.f327880i.f327891n.values());
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList2) {
            if (kotlin.jvm.internal.o.b(((nk0.x) obj).f312496c, this)) {
                arrayList.add(obj);
            }
        }
        j0 j0Var2 = this.f327880i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            nk0.x xVar2 = (nk0.x) it.next();
            tk0.l0 l0Var = tk0.l0.f365117a;
            String frameSetId = xVar2.f312495b;
            synchronized (l0Var) {
                kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
                if (((tk0.j0) tk0.l0.f365118b.remove(frameSetId)) != null) {
                    m2.j("MicroMsg.MagicSclBrandReporter", "removeFrameSetInfo ".concat(frameSetId), null);
                }
            }
            nk0.z zVar = (nk0.z) ((ok0.r) bv4.n0.c(ok0.r.class));
            zVar.getClass();
            zVar.f312512e.remove(xVar2.f312495b);
            j0Var2.f327891n.remove(xVar2.f312495b);
        }
        this.f327880i.W(this);
        this.f327877f.clear();
    }

    public final oh5.l d(String frameSetName) {
        String str;
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        String strA = bl0.a.a(this.f327876e, frameSetName);
        nk0.x xVarDa = ((nk0.z) ((ok0.r) bv4.n0.c(ok0.r.class))).da(strA);
        if (xVarDa != null) {
            return new oh5.l(xVarDa, Boolean.FALSE);
        }
        ok0.r rVar = (ok0.r) bv4.n0.c(ok0.r.class);
        j0 j0Var = this.f327880i;
        j23.e0 e0Var = j0Var.f327887g;
        if (e0Var == null || (str = ((r0) e0Var).f323881b) == null) {
            str = "";
        }
        nk0.x xVarAa = ((nk0.z) rVar).aa(new nk0.x(frameSetName, strA, this, str, null, null, 0, 0, 240, null));
        m2.j(j0Var.O(), "create new frameSet: " + xVarAa, null);
        return new oh5.l(xVarAa, Boolean.TRUE);
    }

    public final void e() {
        j0 j0Var = this.f327880i;
        m2.j(j0Var.O(), "FrameSetRoot#" + this.f327876e + " pause: " + this.f327872a, null);
        j0Var.Y(this);
    }

    public final void f() throws JSONException {
        m2.j(this.f327880i.O(), "FrameSetRoot#" + this.f327876e + " reDraw: " + this.f327872a, null);
        Collection<nk0.x> collectionValues = this.f327877f.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (nk0.x xVar : collectionValues) {
            kotlin.jvm.internal.o.d(xVar);
            g(xVar);
        }
    }

    public final void g(nk0.x frameSet) throws JSONException {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        j0 j0Var = this.f327880i;
        m2.j(j0Var.O(), "redraw " + frameSet, null);
        j0Var.getClass();
        m0 m0Var = j0Var.f327886f;
        m0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("frameSetRootId", this.f327876e);
        jSONObject.put("frameSetId", frameSet.f312495b);
        jSONObject.put("viewId", frameSet.f312509p);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSet:redraw", string);
    }

    public final void h(nk0.x frameSet) throws JSONException {
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        m2.j(this.f327880i.O(), "resize " + frameSet, null);
        j0 j0Var = this.f327880i;
        j0Var.getClass();
        m0 m0Var = j0Var.f327886f;
        m0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("frameSetRootId", this.f327876e);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("frameSetId", frameSet.f312495b);
        jSONObject2.put("viewId", frameSet.f312509p);
        jSONObject2.put("frameSetName", frameSet.f312494a);
        jSONObject2.put("width", frameSet.f312499f);
        jSONObject2.put("height", frameSet.f312500g);
        jSONArray.put(jSONObject2);
        jSONObject.put("frameSets", jSONArray);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        m0Var.a("surface:frameSet:resize", string);
        g gVar = this.f327880i.f327894q;
        if (gVar != null) {
            long jB = dk0.b.b(Integer.valueOf(frameSet.f312499f));
            long jB2 = dk0.b.b(Integer.valueOf(frameSet.f312500g));
            lk0.p pVar = ((lk0.a0) gVar).f298527d;
            pVar.getClass();
            String viewGroupId = frameSet.f312495b;
            kotlin.jvm.internal.o.g(viewGroupId, "viewGroupId");
            m2.j("MagicBrushFlutterPlugin.SCL", "onViewGroupResize viewGroupId: " + viewGroupId + ", size = (" + jB + ", " + jB2 + ')', null);
            if (pVar.f298561d) {
                MagicBrushResponseCaller magicBrushResponseCaller = (MagicBrushResponseCaller) ZidlBrushApiManagerCaller.getInstance().getPropMagicBrushResponse();
                if (magicBrushResponseCaller != null) {
                    magicBrushResponseCaller.onViewStyleChanged(viewGroupId, 0, 0, (int) jB, (int) jB2);
                }
            } else {
                MagicBrushResponse magicBrushResponse = pVar.f298563f;
                if (magicBrushResponse != null) {
                    magicBrushResponse.onViewStyleChanged(viewGroupId, 0L, 0L, jB, jB2, lk0.o.f298560d);
                }
            }
        }
        if (this.f327880i.f327895r != null) {
            m2.j("MicroMsg.MagicSclMBFrameBiz", "onFrameSetResize frameSet:" + frameSet, null);
        }
        zk0.e eVar = (zk0.e) bv4.n0.c(zk0.e.class);
        String bizName = frameSet.f312497d;
        String frameSetId = frameSet.f312495b;
        int i16 = frameSet.f312500g;
        ((yk0.f) eVar).getClass();
        kotlin.jvm.internal.o.g(bizName, "bizName");
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        String strC = bl0.b.c(bizName);
        if (kotlin.jvm.internal.o.b(strC, "MagicWxGameDynamicCard") || kotlin.jvm.internal.o.b(strC, "MagicEcsKFDynamicCard")) {
            m2.j("MagicSclPlaceHolderService.SCL", "updateHeight, bizName: " + bizName + ", frameSetId: " + frameSetId + ", dpHeight: " + i16, null);
            ((t0) t0.f344539d).q(new yk0.e(i16, bizName, frameSetId), "MagicSclPlaceHolderService.SCL");
        }
    }

    public final void i() throws JSONException {
        j0 j0Var = this.f327880i;
        m2.j(j0Var.O(), "FrameSetRoot#" + this.f327876e + " resume: " + this.f327872a, null);
        j0Var.Z(this);
    }
}
