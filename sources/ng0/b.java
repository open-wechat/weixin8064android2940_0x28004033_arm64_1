package ng0;

import com.tencent.mm.kara.localfewshotlearning.xgb.XGBoost;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yf0.e;

/* loaded from: classes6.dex */
public class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final Map f311042d;

    /* renamed from: e, reason: collision with root package name */
    public int f311043e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f311044f;

    public b(kg0.a aVar) {
        super(aVar);
        this.f311042d = new HashMap();
        this.f311043e = 0;
    }

    @Override // mg0.c
    public boolean a() throws JSONException, IOException {
        synchronized (this) {
            if (w6.k(hg0.b.f261303b) && hg0.b.a()) {
                jg0.b bVar = new jg0.b(this.f311040b.c());
                this.f311041c = bVar;
                bVar.a();
            }
        }
        String strC = this.f311040b.c();
        int i16 = XGBoost.f64478a;
        ArrayList arrayList = new ArrayList();
        File file = new File(strC);
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                StringBuilder sb6 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb6.append(line);
                }
                bufferedReader.close();
                JSONArray jSONArray = new JSONObject(sb6.toString()).getJSONArray("wechat_feature_names");
                int length = jSONArray.length();
                for (int i17 = 0; i17 < length; i17++) {
                    arrayList.add(jSONArray.get(i17).toString());
                }
            } catch (Exception unused) {
            }
        }
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            ((HashMap) this.f311042d).put((String) arrayList.get(i18), Integer.valueOf(i18));
        }
        this.f311043e = XGBoost.a(this.f311040b.c());
        this.f311044f = true;
        return true;
    }

    @Override // mg0.c
    public boolean b() {
        return this.f311044f;
    }

    @Override // mg0.c
    public mg0.a c(of0.b bVar) throws JSONException {
        float[] fArr;
        Map map = this.f311042d;
        if (map == null || ((HashMap) map).size() == 0) {
            m2.e("Kara.FewShotBinaryClassifyPredict", "features null", null);
            return null;
        }
        e eVar = (e) bVar;
        eVar.getClass();
        try {
            HashMap map2 = (HashMap) map;
            fArr = new float[map2.size()];
            String name = eVar.getName();
            JSONObject jSONObject = new JSONObject();
            eVar.a(name, jSONObject);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objValueOf = jSONObject.get(next);
                if (objValueOf instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objValueOf;
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        fArr[((Integer) map2.get(next + ":arr:" + i16)).intValue()] = Float.valueOf(String.valueOf(jSONArray.get(i16))).floatValue();
                    }
                } else {
                    if (objValueOf instanceof String) {
                        objValueOf = Float.valueOf(qg0.a.a((String) objValueOf));
                    }
                    fArr[((Integer) map2.get(next)).intValue()] = Float.valueOf(String.valueOf(objValueOf)).floatValue();
                }
            }
        } catch (Exception unused) {
            fArr = null;
        }
        if (this.f311043e != fArr.length) {
            m2.e("Kara.FewShotBinaryClassifyPredict", "args check error", null);
            return null;
        }
        jg0.a aVar = this.f311041c;
        if (aVar == null) {
            m2.e("Kara.FewShotBinaryClassifyPredict", "predictor null", null);
            return null;
        }
        jg0.b bVar2 = (jg0.b) aVar;
        long j16 = bVar2.f279783b;
        boolean z16 = j16 > 0 && ((double) XGBoost.predictPositive(j16, fArr)) > bVar2.f279784c;
        mg0.a aVar2 = new mg0.a(this);
        aVar2.b(0, z16 ? 0.0f : 1.0f);
        aVar2.b(1, z16 ? 1.0f : 0.0f);
        return aVar2;
    }
}
