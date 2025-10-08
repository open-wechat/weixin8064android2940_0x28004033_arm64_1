package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class a3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f6931d;

    /* renamed from: e */
    public final /* synthetic */ Map f6932e;

    public a3(b3 b3Var, ArrayList arrayList, Map map) {
        this.f6931d = arrayList;
        this.f6932e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f6931d;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view = (View) arrayList.get(i16);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            g4.d1.v(view, (String) this.f6932e.get(g4.d1.k(view)));
        }
    }
}
