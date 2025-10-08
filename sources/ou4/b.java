package ou4;

import java.util.Iterator;
import ji5.p;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import ph5.x0;

/* loaded from: classes8.dex */
public abstract class b {
    public static final double[] a(JSONArray jSONArray) {
        o.g(jSONArray, "<this>");
        double[] dArr = new double[jSONArray.length()];
        Iterator it = p.l(0, jSONArray.length()).iterator();
        while (it.hasNext()) {
            int iB = ((x0) it).b();
            dArr[iB] = jSONArray.getDouble(iB);
        }
        return dArr;
    }

    public static final JSONArray b(double[] dArr) throws JSONException {
        o.g(dArr, "<this>");
        JSONArray jSONArray = new JSONArray();
        for (double d16 : dArr) {
            jSONArray.put(d16);
        }
        return jSONArray;
    }
}
