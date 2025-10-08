package u15;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f368972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ArrayList arrayList) {
        super(1);
        this.f368972d = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, NumberFormatException {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String string = it.getString("so");
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = (String) n0.b0(string, new String[]{"/"}, false, 0, 6, null).get(r1.size() - 1);
        String string2 = it.getString("size");
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        long j16 = Long.parseLong(string2);
        Long l16 = (Long) ((LinkedHashMap) j.f368975a).get(str);
        if (j16 > (l16 != null ? l16.longValue() : j.f368976b)) {
            this.f368972d.add(new p(str, j16));
        }
        return f0.f319900a;
    }
}
