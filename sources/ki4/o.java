package ki4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f290434d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f290435e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f290436f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f290437g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f290438h;

    public o(List list, int i16, q qVar, JSONObject jSONObject, di5.a aVar) {
        this.f290434d = list;
        this.f290435e = i16;
        this.f290436f = qVar;
        this.f290437g = jSONObject;
        this.f290438h = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f290435e;
        di5.a aVar = this.f290438h;
        List<k0> list = this.f290434d;
        q qVar = this.f290436f;
        try {
            m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] CGI response received: " + list.size() + " items, actionType: " + i16, null);
            qVar.getClass();
            qVar.f290444c = list;
            if (!list.isEmpty()) {
                qVar.g(hi4.f.f262026g, qVar.f290458q);
            }
            for (k0 k0Var : list) {
                k0Var.f290428d = qVar;
                k0Var.f290427c = qVar.f290442a;
            }
            JSONObject jSONObject = this.f290437g;
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("searchID", "");
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                qVar.f290446e = strOptString;
                String strOptString2 = jSONObject.optString("requestId", "");
                kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                qVar.f290445d = strOptString2;
                qVar.f290447f = jSONObject.optBoolean("refreshCanShow", false);
                String strOptString3 = jSONObject.optString("refreshTitle", "");
                kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
                qVar.f290448g = strOptString3;
                String strOptString4 = jSONObject.optString("refreshDocInfo", "");
                kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
                qVar.f290449h = strOptString4;
                kotlin.jvm.internal.o.f(jSONObject.optString("guessTitle", ""), "optString(...)");
                jSONObject.optInt("showCount", 4);
                kotlin.jvm.internal.o.f(jSONObject.optString("ctx", ""), "optString(...)");
                m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] Config updated: searchId=" + qVar.f290446e + ", refreshCanShow=" + qVar.f290447f + ", refreshTitle=" + qVar.f290448g, null);
            }
            qVar.f290456o = false;
            if (i16 == 1) {
                qVar.f290453l = 1;
            }
            qVar.f290454m = false;
            aVar.invoke();
            m2.j("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] UI updated successfully with " + qVar.f290444c.size() + " items, searchId: " + qVar.f290446e, null);
        } catch (Exception e16) {
            m2.e("MicroMsg.FTSGlobalTeachHotSearchData", "[ftshotsearch] Error updating UI on main thread", e16);
            qVar.f290456o = false;
            aVar.invoke();
        }
    }
}
