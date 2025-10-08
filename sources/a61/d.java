package a61;

import android.content.ComponentName;
import android.content.Context;
import android.nfc.cardemulation.CardEmulation;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;

/* loaded from: classes12.dex */
public final class d implements i {

    /* renamed from: a */
    public final /* synthetic */ JSONObject f1381a;

    /* renamed from: b */
    public final /* synthetic */ f f1382b;

    /* renamed from: c */
    public final /* synthetic */ Context f1383c;

    /* renamed from: d */
    public final /* synthetic */ z51.a f1384d;

    public d(JSONObject jSONObject, f fVar, Context context, z51.a aVar) {
        this.f1381a = jSONObject;
        this.f1382b = fVar;
        this.f1383c = context;
        this.f1384d = aVar;
    }

    @Override // a61.i
    public final void onResult(int i16, String str) throws JSONException {
        CardEmulation cardEmulationF;
        new HashMap().put("errCode", Integer.valueOf(i16));
        z51.a aVar = this.f1384d;
        f fVar = this.f1382b;
        if (i16 != 0) {
            aVar.b(fVar.c(i16, str));
            return;
        }
        JSONObject jSONObject = this.f1381a;
        JSONArray jSONArray = jSONObject.getJSONArray("aidList");
        JSONArray jSONArray2 = jSONObject.getJSONArray("removeAidList");
        jSONArray.length();
        fVar.getClass();
        jSONArray.toString();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ys4.c.d(jSONArray, new b(linkedHashSet));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        kotlin.jvm.internal.o.d(jSONArray2);
        ys4.c.d(jSONArray2, new c(linkedHashSet2));
        Context context = this.f1383c;
        kotlin.jvm.internal.o.d(context);
        Set setU0 = n0.U0(fVar.a(context, aVar));
        setU0.toString();
        setU0.removeAll(linkedHashSet2);
        setU0.addAll(linkedHashSet);
        setU0.toString();
        linkedHashSet.toString();
        if (setU0.isEmpty() && (cardEmulationF = fVar.f(context, aVar)) != null) {
            if (cardEmulationF.removeAidsForService(new ComponentName(context, (Class<?>) HCEService.class), "payment")) {
                aVar.b(k.e(fVar, null, 1, null));
            } else {
                aVar.b(fVar.b("fail to removeAidsForService"));
            }
        }
        if (!setU0.isEmpty()) {
            fVar.g(context, setU0, aVar);
        }
    }
}
