package m42;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class l1 {
    public static final List a(List clickSeq, List exposeSeq) {
        kotlin.jvm.internal.o.g(clickSeq, "clickSeq");
        kotlin.jvm.internal.o.g(exposeSeq, "exposeSeq");
        int size = clickSeq.size();
        int size2 = exposeSeq.size();
        if (size > size2) {
            size = size2;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < size; i16++) {
            int iIntValue = ((Number) exposeSeq.get(i16)).intValue();
            if (iIntValue > 0) {
                linkedList.add(Float.valueOf(new BigDecimal(String.valueOf(((Number) clickSeq.get(i16)).intValue() / iIntValue)).setScale(4, RoundingMode.HALF_UP).floatValue()));
            } else {
                linkedList.add(Float.valueOf(0.0f));
            }
        }
        return linkedList;
    }

    public static final float b(boolean z16) {
        return z16 ? 1.0f : 0.0f;
    }

    public static final String c(List list, char c16) {
        int i16 = 0;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int size = list.size();
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append((Number) obj);
            if (i16 != size - 1) {
                sb6.append(c16);
            }
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final String d(JSONArray jSONArray) {
        kotlin.jvm.internal.o.g(jSONArray, "<this>");
        String string = jSONArray.toString();
        return string != null ? wk5.i0.r(string, ",", ";", false) : "";
    }

    public static final String e(JSONObject jSONObject) {
        String string;
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        return (jSONObject.length() > 0 && (string = jSONObject.toString()) != null) ? wk5.i0.r(string, ",", ";", false) : "";
    }

    public static /* synthetic */ String f(List list, char c16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            c16 = ';';
        }
        return c(list, c16);
    }
}
