package uv1;

import android.util.SparseArray;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public SparseArray f376231a;

    public void a(String str, d dVar) {
        nh5.a.g(null, dVar != null);
        if (this.f376231a == null) {
            return;
        }
        for (int i16 = 0; i16 < this.f376231a.size(); i16++) {
            e eVar = (e) ((WeakReference) this.f376231a.get(this.f376231a.keyAt(i16))).get();
            if (eVar != null) {
                eVar.a1(str, dVar);
            }
        }
    }

    public void b(e eVar) {
        nh5.a.g(null, eVar != null);
        if (this.f376231a == null) {
            this.f376231a = new SparseArray();
        }
        this.f376231a.put(eVar.hashCode(), new WeakReference(eVar));
    }
}
