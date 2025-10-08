package a60;

import com.tencent.mm.sdk.platformtools.r4;
import iv0.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes7.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f1364d;

    /* renamed from: e */
    public final /* synthetic */ r f1365e;

    public g(h hVar, r rVar) {
        this.f1364d = hVar;
        this.f1365e = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f1364d;
        r rVar = this.f1365e;
        synchronized (hVar) {
            if (rVar != null) {
                String str = rVar.f272620t;
                if (str != null && o.b(str, hVar.f1373n)) {
                    String strJ = j1.b().j();
                    ArrayList arrayList = new ArrayList();
                    try {
                        JSONArray jSONArray = new JSONObject(r4.H(hVar.f1368f + strJ).getString(hVar.f1369g, "")).getJSONArray(hVar.f1370h);
                        int length = jSONArray.length();
                        for (int i16 = 0; i16 < length; i16++) {
                            JSONObject jSONObject = new JSONObject(jSONArray.getString(i16));
                            e eVar = new e(hVar);
                            try {
                                eVar.f1359a = jSONObject.getString(hVar.f1371i);
                                eVar.f1360b = jSONObject.getString(hVar.f1372m);
                                arrayList.add(eVar);
                            } catch (JSONException unused) {
                            }
                        }
                    } catch (JSONException unused2) {
                    }
                    e eVar2 = new e(hVar);
                    eVar2.f1359a = rVar.f272610g;
                    eVar2.f1360b = rVar.f272611h;
                    if (arrayList.contains(eVar2)) {
                        arrayList.remove(eVar2);
                    }
                    arrayList.add(0, eVar2);
                    int size = arrayList.size();
                    List listSubList = arrayList;
                    if (size > 10) {
                        listSubList = arrayList.subList(0, 10);
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    JSONObject jSONObject2 = new JSONObject();
                    int size2 = listSubList.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        JSONObject jSONObject3 = new JSONObject();
                        e eVar3 = (e) listSubList.get(i17);
                        jSONObject3.put(hVar.f1371i, eVar3.f1359a);
                        jSONObject3.put(hVar.f1372m, eVar3.f1360b);
                        jSONArray2.put(i17, jSONObject3);
                    }
                    jSONObject2.put(hVar.f1370h, jSONArray2);
                    r4.H(hVar.f1368f + strJ).putString(hVar.f1369g, jSONObject2.toString());
                }
            }
        }
    }
}
