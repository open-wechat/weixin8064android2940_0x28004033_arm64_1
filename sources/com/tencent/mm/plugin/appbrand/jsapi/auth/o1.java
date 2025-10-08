package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ds3;
import wq4.xi5;

/* loaded from: classes8.dex */
public class o1 extends n0 implements w {

    @Deprecated
    public static final int CTRL_INDEX = 54;

    @Deprecated
    public static final String NAME = "authorize";

    public static final Object J(o1 o1Var, com.tencent.mm.plugin.appbrand.y yVar, ds3 ds3Var, Continuation continuation) {
        o1Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        yVar.p(new n1(ds3Var, yVar, rVar, o1Var));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0
    public final void C(oe invokeContext, o oVar) throws JSONException {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) invokeContext.f77595b;
        int i16 = invokeContext.f77598e;
        JSONObject jSONObject = invokeContext.f77596c;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scope");
        if (jSONArrayOptJSONArray != null) {
            h1 h1Var = h1.f75103d;
            LinkedList linkedList2 = new LinkedList();
            je.e.b(jSONArrayOptJSONArray, new je.d(h1Var, linkedList2));
            linkedList = linkedList2;
        } else {
            linkedList = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("showedModal", 0);
        if (linkedList == null || linkedList.isEmpty()) {
            E(yVar, i16, "", f51.f.f225952g, jSONObject2);
            return;
        }
        kotlinx.coroutines.x0 x0VarA = com.tencent.mm.plugin.appbrand.utils.y.a(yVar);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0VarA, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new g1(yVar, i16, this, jSONObject2, oVar, linkedList, jSONObject, null), 2, null);
    }

    public Object K(com.tencent.mm.plugin.appbrand.y yVar, List list, Continuation continuation) {
        return oh5.f0.f319900a;
    }

    public Object L(com.tencent.mm.plugin.appbrand.y yVar, xi5 xi5Var, Continuation continuation) {
        return oh5.f0.f319900a;
    }
}
