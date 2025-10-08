package ar;

import android.app.Fragment;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public class b extends Fragment {

    /* renamed from: d, reason: collision with root package name */
    public final Set f8737d = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: e, reason: collision with root package name */
    public final Object f8738e = new Object();

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        synchronized (this.f8738e) {
            for (c cVar : this.f8737d) {
                if (cVar != null) {
                    cVar.onResume();
                }
            }
        }
    }
}
