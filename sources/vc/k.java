package vc;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import zc.h0;
import zc.i0;
import zc.l0;

/* loaded from: classes6.dex */
public class k {

    /* renamed from: a */
    public final l f380916a;

    /* renamed from: b */
    public q3 f380917b;

    public k(l lVar) {
        this.f380916a = lVar;
        this.f380917b = new q3("Js2JavaAsyncHandler_" + lVar.hashCode());
    }

    public String a(String str, boolean z16) {
        if (z16) {
            return b(str, true);
        }
        this.f380917b.post(new j(this, str));
        return "";
    }

    public final String b(String str, boolean z16) throws JSONException {
        i iVar;
        c cVar = null;
        try {
            iVar = new i(new JSONObject(str));
        } catch (Exception e16) {
            m2.e("Js2JavaMessageQueue", "Message parse failed, ex = %s", e16.getMessage());
            iVar = null;
        }
        if (iVar == null) {
            return "";
        }
        m2.j("Js2JavaMessageQueue", "processImpl, jsMsg.type = %s", iVar.f380898a.name());
        int iOrdinal = iVar.f380898a.ordinal();
        if (iOrdinal == 1) {
            f fVar = this.f380916a.f380920c;
            synchronized (fVar) {
                m2.j("Java2JsMessageQueue", "ready", null);
                fVar.f380905c = true;
                LinkedList linkedList = fVar.f380904b;
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    fVar.b((e) it.next());
                }
                linkedList.clear();
            }
        } else if (iOrdinal == 2) {
            l lVar = this.f380916a;
            lVar.getClass();
            try {
                g gVar = new g(lVar.f380920c, iVar, z16);
                String str2 = gVar.f380907b;
                h hVar = (h) lVar.f380922e.get(str2);
                if (hVar != null) {
                    h0 h0Var = (h0) hVar;
                    l0 l0Var = h0Var.f443400b;
                    l0Var.getClass();
                    zc.c cVar2 = h0Var.f443399a;
                    i0 i0Var = new i0(l0Var, cVar2, gVar);
                    ad.c cVar3 = l0Var.f443415e;
                    if (cVar3 == null) {
                        cVar3 = ad.c.f2452a;
                    }
                    cVar3.b(cVar2.b(), i0Var);
                } else {
                    m2.e("LuggageBridge", "Invoke Listener Not Found: %s", str2);
                    gVar.a("system:function_not_exist", null);
                }
                if (gVar.f380909d) {
                    cVar = new c(gVar.f380911f, gVar.f380910e, gVar.f380912g, gVar.f380913h, false);
                }
            } catch (JSONException e17) {
                m2.e("LuggageBridge", "inflate Js2JavaInvokeContext failed: %s", e17);
            }
        } else if (iOrdinal == 3) {
            l lVar2 = this.f380916a;
            lVar2.getClass();
            try {
                JSONObject jSONObject = iVar.f380899b;
                jSONObject.getString(oa.b.METHOD);
                if (jSONObject.optJSONObject("data") == null) {
                    new JSONObject();
                }
                int iOptInt = jSONObject.optInt("callbackId", 0);
                jSONObject.optBoolean("keepCallback", false);
                s.e.a(lVar2.f380924g.get(Integer.valueOf(iOptInt)));
                m2.e("LuggageBridge", "no listener for callback: %d", Integer.valueOf(iOptInt));
            } catch (JSONException e18) {
                m2.e("LuggageBridge", "inflate Js2JavaEventContext failed: %s", e18);
            }
        } else if (iOrdinal == 4) {
            l lVar3 = this.f380916a;
            lVar3.getClass();
            try {
                JSONObject jSONObject2 = iVar.f380899b;
                String string = jSONObject2.getString("event");
                if (jSONObject2.optJSONObject("data") == null) {
                    new JSONObject();
                }
                m2.j("LuggageBridge", "processEventFromJs, EventName = %s", string);
                s.e.a(lVar3.f380923f.get(string));
                m2.e("LuggageBridge", "no listener for event: %s", string);
            } catch (JSONException e19) {
                m2.e("LuggageBridge", "inflate Js2JavaEventContext failed: %s", e19);
            }
        }
        if (cVar != null) {
            cVar.f380898a.name();
        }
        return cVar == null ? "" : cVar.toString();
    }
}
