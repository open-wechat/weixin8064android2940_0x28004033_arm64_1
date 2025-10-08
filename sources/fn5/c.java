package fn5;

import android.app.Fragment;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public class c extends Fragment {

    /* renamed from: d, reason: collision with root package name */
    public final Set f232247d = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: e, reason: collision with root package name */
    public final Object f232248e = new Object();

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        synchronized (this.f232248e) {
            for (d dVar : this.f232247d) {
                if (dVar != null) {
                    dVar.onResume();
                }
            }
        }
    }
}
