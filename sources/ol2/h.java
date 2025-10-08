package ol2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;
import ph5.d0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f320483d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        List dataStream = (List) obj;
        kotlin.jvm.internal.o.g(dataStream, "dataStream");
        JSONObject jSONObject = new JSONObject();
        Object[] objArr = new Object[1];
        Iterator it = dataStream.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            float f16 = ((g) next).f320482a;
            do {
                Object next2 = it.next();
                float f17 = ((g) next2).f320482a;
                if (Float.compare(f16, f17) < 0) {
                    next = next2;
                    f16 = f17;
                }
            } while (it.hasNext());
        }
        objArr[0] = Float.valueOf(((g) next).f320482a);
        String str = String.format("%.0f", Arrays.copyOf(objArr, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        jSONObject.put("pssMax", str);
        Object[] objArr2 = new Object[1];
        ArrayList arrayList = new ArrayList(d0.q(dataStream, 10));
        Iterator it5 = dataStream.iterator();
        while (it5.hasNext()) {
            arrayList.add(Float.valueOf(((g) it5.next()).f320482a));
        }
        objArr2[0] = Double.valueOf(n0.I(arrayList));
        String str2 = String.format("%.0f", Arrays.copyOf(objArr2, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        jSONObject.put("pssAverage", str2);
        Object[] objArr3 = new Object[1];
        ArrayList arrayList2 = new ArrayList(d0.q(dataStream, 10));
        Iterator it6 = dataStream.iterator();
        while (it6.hasNext()) {
            arrayList2.add(Float.valueOf(((g) it6.next()).f320482a));
        }
        List listB0 = n0.B0(arrayList2);
        int size = dataStream.size() / 2;
        objArr3[0] = (size < 0 || size > c0.h(listB0)) ? Double.valueOf(0.0d) : listB0.get(size);
        String str3 = String.format("%.0f", Arrays.copyOf(objArr3, 1));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        jSONObject.put("pssMedian", str3);
        return jSONObject;
    }
}
