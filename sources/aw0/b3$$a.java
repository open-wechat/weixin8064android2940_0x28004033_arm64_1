package aw0;

import java.util.Comparator;

/* loaded from: classes4.dex */
public final /* synthetic */ class b3$$a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        t2 t2Var = (t2) obj2;
        String str = ((t2) obj).B;
        if (str == null) {
            str = "";
        }
        String str2 = t2Var.B;
        return str.compareTo(str2 != null ? str2 : "");
    }
}
