package q3;

import android.view.View;
import g4.d1;
import g4.o1;
import java.util.Comparator;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class d implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        WeakHashMap weakHashMap = o1.f235921a;
        float fM = d1.m((View) obj);
        float fM2 = d1.m((View) obj2);
        if (fM > fM2) {
            return -1;
        }
        return fM < fM2 ? 1 : 0;
    }
}
