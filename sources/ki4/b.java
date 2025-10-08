package ki4;

import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;

/* loaded from: classes9.dex */
public final class b implements fi4.b {

    /* renamed from: a */
    public final fi4.a f290348a;

    /* renamed from: b */
    public final y f290349b;

    /* renamed from: c */
    public int f290350c;

    /* renamed from: d */
    public final String f290351d;

    /* renamed from: e */
    public final int f290352e;

    /* renamed from: f */
    public final int f290353f;

    public b(fi4.a boxData, i0 config, y session) {
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(boxData, "boxData");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(session, "session");
        this.f290348a = boxData;
        this.f290349b = session;
        this.f290351d = config.f290400b;
        this.f290352e = config.f290404f;
        this.f290353f = config.f290403e;
        try {
            new JSONObject(config.f290401c);
        } catch (JSONException unused) {
            new JSONObject();
        }
        try {
            jSONObject = new JSONObject(config.f290402d);
        } catch (JSONException unused2) {
            jSONObject = new JSONObject();
        }
        jSONObject.optBoolean("hideSearchBar", true);
        jSONObject.optBoolean("hideNavBar", false);
    }

    public final hi4.c a(hi4.d dVar) {
        JSONObject jSONObject;
        String str;
        y yVar = this.f290349b;
        ci4.i iVar = yVar.f290471c;
        if (iVar == null || (jSONObject = ((ci4.p) iVar).v()) == null) {
            jSONObject = new JSONObject();
        }
        String str2 = yVar.f229609a;
        a aVar = (a) this.f290348a;
        String str3 = aVar.f290346b;
        int i16 = aVar.f290347c;
        fi4.b bVar = (fi4.b) n0.X(aVar.f290345a);
        if (bVar == null || (str = ((b) bVar).f290351d) == null) {
            str = "";
        }
        String str4 = i16 + "|63|" + r0.b(str, ProtocolPackage.ServerEncoding);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f290350c);
        sb6.append('|');
        sb6.append(this.f290350c);
        sb6.append('|');
        String str5 = this.f290351d;
        sb6.append(r0.b(str5, ProtocolPackage.ServerEncoding));
        sb6.append("|||");
        sb6.append(r0.b(str5, ProtocolPackage.ServerEncoding));
        sb6.append("||||");
        String string = sb6.toString();
        int iIntValue = Integer.valueOf(this.f290353f).intValue();
        int iIntValue2 = Integer.valueOf(this.f290352e).intValue();
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return new hi4.c(str2, null, str3, 0L, dVar, str4, string, 0, 0, null, 0, iIntValue, 0, iIntValue2, string2, 6026, null);
    }

    @Override // gi4.g
    public void w() {
        hi4.c cVarA = a(hi4.d.f262001f);
        this.f290349b.f229610b.d("ai-search-" + ((a) this.f290348a).f290346b + '-' + this.f290351d, cVarA);
    }
}
