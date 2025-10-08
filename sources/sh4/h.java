package sh4;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.c6;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.storage.l4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import mh4.e1;
import mh4.g1;
import mh4.l1;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import th4.p;
import ti4.v;
import wq4.be3;
import wq4.t20;
import wq4.wx6;

/* loaded from: classes9.dex */
public final class h extends v {

    /* renamed from: i, reason: collision with root package name */
    public g1 f356485i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p uiComponent) {
        super(uiComponent);
        o.g(uiComponent, "uiComponent");
        j1.d().a(4614, this);
        j1.d().a(4384, this);
    }

    @Override // ti4.v
    public void e() {
        super.e();
        j1.d().s(4614, this);
        j1.d().s(4384, this);
    }

    @Override // ti4.v
    public void h(String paramStr) {
        o.g(paramStr, "paramStr");
        JSONObject jSONObject = new JSONObject(paramStr);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            o.d(next);
            map.put(next, jSONObject.opt(next));
        }
        j1.d().g(new e1(g(map)));
    }

    @Override // ti4.v
    public List i() {
        LinkedList linkedList = new LinkedList();
        t20 t20Var = new t20();
        t20Var.f410410d = "emojiRecPersonalization";
        t20Var.f410411e = ((l4) ((c6) n0.c(c6.class))).da() ? 1L : 0L;
        linkedList.add(t20Var);
        return linkedList;
    }

    public final p k() {
        ti4.o oVar = this.f364784d;
        o.e(oVar, "null cannot be cast to non-null type com.tencent.mm.plugin.websearch.emojisearch.ui.IEmojiSearchUIComponent");
        return (p) oVar;
    }

    @Override // ti4.v, ti4.a, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        be3 be3Var;
        boolean z16;
        super.onSceneEnd(i16, i17, str, n1Var);
        f0 f0Var = null;
        if (!(n1Var instanceof e1)) {
            if (n1Var instanceof g1) {
                g1 g1Var = (g1) n1Var;
                if (g1Var.f305156h == a() && o.b(n1Var, this.f356485i)) {
                    if (i16 == 0 && i17 == 0 && (be3Var = g1Var.f305155g) != null) {
                        k().u5(be3Var, g1Var.f305154f.f394701i);
                    }
                    this.f356485i = null;
                    return;
                }
                return;
            }
            return;
        }
        e1 e1Var = (e1) n1Var;
        if (e1Var.f305123g.f305210q == a()) {
            if (i16 != 0 || i17 != 0) {
                d dVarC = k().c();
                if (dVarC != null) {
                    l1 l1Var = e1Var.f305123g;
                    z16 = l1Var.f305196c == 0;
                    String requestId = l1Var.f305218y;
                    o.f(requestId, "requestId");
                    dVarC.q(z16, "{\"ret\":-1}", requestId);
                    return;
                }
                return;
            }
            wx6 wx6Var = e1Var.f305122f;
            if (wx6Var != null) {
                d dVarC2 = k().c();
                if (dVarC2 != null) {
                    l1 l1Var2 = e1Var.f305123g;
                    boolean z17 = l1Var2.f305196c == 0;
                    String str2 = wx6Var.f413832f;
                    if (str2 == null) {
                        str2 = "{}";
                    }
                    String requestId2 = l1Var2.f305218y;
                    o.f(requestId2, "requestId");
                    dVarC2.q(z17, str2, requestId2);
                    f0Var = f0.f319900a;
                }
                if (f0Var != null) {
                    return;
                }
            }
            d dVarC3 = k().c();
            if (dVarC3 != null) {
                l1 l1Var3 = e1Var.f305123g;
                z16 = l1Var3.f305196c == 0;
                String requestId3 = l1Var3.f305218y;
                o.f(requestId3, "requestId");
                dVarC3.q(z16, "{\"ret\":-1}", requestId3);
            }
        }
    }
}
