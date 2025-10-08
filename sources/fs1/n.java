package fs1;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public abstract class n {
    public static String a(g gVar, String str) {
        ArrayList arrayList = gVar.f233012a;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (str.equals(arrayList.get(i16))) {
                return (String) gVar.f233013b.get(i16);
            }
        }
        return null;
    }
}
