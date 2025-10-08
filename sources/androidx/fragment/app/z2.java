package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f7203d;

    /* renamed from: e */
    public final /* synthetic */ Map f7204e;

    public z2(b3 b3Var, ArrayList arrayList, Map map) {
        this.f7203d = arrayList;
        this.f7204e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        ArrayList arrayList = this.f7203d;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view = (View) arrayList.get(i16);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            String strK = g4.d1.k(view);
            if (strK != null) {
                Iterator it = this.f7204e.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (strK.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                g4.d1.v(view, str);
            }
        }
    }
}
