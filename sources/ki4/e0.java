package ki4;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class e0 implements fi4.j {

    /* renamed from: a, reason: collision with root package name */
    public final fi4.i f290371a;

    /* renamed from: b, reason: collision with root package name */
    public final y f290372b;

    /* renamed from: c, reason: collision with root package name */
    public final String f290373c;

    /* renamed from: d, reason: collision with root package name */
    public Long f290374d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f290375e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f290376f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f290377g;

    /* renamed from: h, reason: collision with root package name */
    public final Boolean f290378h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f290379i;

    /* renamed from: j, reason: collision with root package name */
    public int f290380j;

    public e0(fi4.i boxData, JSONObject json, y session) {
        Long lC;
        kotlin.jvm.internal.o.g(boxData, "boxData");
        kotlin.jvm.internal.o.g(json, "json");
        kotlin.jvm.internal.o.g(session, "session");
        this.f290371a = boxData;
        this.f290372b = session;
        String strOptString = json.optString("hotword");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f290373c = strOptString;
        Integer numB = ii4.a.b(json, "businessType");
        this.f290375e = numB;
        this.f290376f = ii4.a.b(json, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        this.f290378h = json.has("isSwitchClosed") ? Boolean.valueOf(json.optBoolean("isSwitchClosed")) : null;
        this.f290379i = json.optBoolean("needHideKeyBoard");
        ii4.a.b(json, "optype");
        JSONObject jSONObjectOptJSONObject = session.a().f290468a.optJSONObject("localVerticalSwitchMap");
        jSONObjectOptJSONObject = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        if ((numB != null && numB.intValue() == 0) || (lC = ii4.a.c(jSONObjectOptJSONObject, String.valueOf(numB))) == null) {
            lC = ii4.a.c(jSONObjectOptJSONObject, strOptString);
        }
        this.f290374d = lC;
    }

    public final hi4.c a(hi4.d dVar) {
        JSONObject jSONObject;
        y yVar = this.f290372b;
        ci4.i iVar = yVar.f290471c;
        if (iVar == null || (jSONObject = ((ci4.p) iVar).v()) == null) {
            jSONObject = new JSONObject();
        }
        String str = yVar.f229609a;
        d0 d0Var = (d0) this.f290371a;
        String str2 = d0Var.f290366d;
        int i16 = d0Var.f290368f;
        String title = d0Var.f290364b;
        kotlin.jvm.internal.o.g(title, "title");
        String str3 = i16 + "|55|" + r0.b(title, ProtocolPackage.ServerEncoding);
        String str4 = this.f290380j + '|' + this.f290380j + '|' + r0.b(this.f290373c, ProtocolPackage.ServerEncoding) + "||||||title|";
        Integer num = this.f290375e;
        int iIntValue = num != null ? num.intValue() : 0;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return new hi4.c(str, null, str2, 0L, dVar, str3, str4, 0, 0, null, 0, 3, 0, iIntValue, string, 6026, null);
    }

    public boolean c() {
        Long l16 = this.f290374d;
        if (l16 == null) {
            if (!kotlin.jvm.internal.o.b(this.f290378h, Boolean.TRUE)) {
                return true;
            }
        } else if (l16.longValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // gi4.g
    public String v() {
        return this.f290373c + '-' + this.f290375e;
    }

    @Override // gi4.g
    public void w() {
        hi4.c cVarA = a(hi4.d.f262001f);
        y yVar = this.f290372b;
        if (yVar.f229610b.d("vertical-entry-" + ((d0) this.f290371a).f290366d + '-' + this.f290373c, cVarA)) {
            gi4.k kVar = yVar.f229610b;
            StringBuilder sb6 = new StringBuilder("vertical-22369-");
            sb6.append(yVar.f229609a);
            sb6.append('-');
            Integer num = this.f290375e;
            sb6.append(num != null ? num.intValue() : 0);
            kVar.d(sb6.toString(), new hi4.b(yVar.f229609a, String.valueOf(num != null ? num.intValue() : 0), 2));
        }
    }
}
