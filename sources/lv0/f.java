package lv0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.LinkedList;
import rg0.j1;
import s53.i0;

/* loaded from: classes7.dex */
public class f implements s53.x {

    /* renamed from: d */
    public final SparseArray f300831d = new SparseArray();

    /* renamed from: e */
    public final SparseArray f300832e = new SparseArray();

    public void a(int i16, s53.v vVar, boolean z16) {
        SparseArray sparseArray = this.f300831d;
        if (sparseArray.indexOfKey(i16) < 0) {
            sparseArray.put(i16, new LinkedList());
        }
        if (z16) {
            ((LinkedList) sparseArray.get(i16)).add(vVar);
        } else {
            if (((LinkedList) sparseArray.get(i16)).contains(vVar)) {
                return;
            }
            ((LinkedList) sparseArray.get(i16)).add(vVar);
        }
    }

    public void b(i0 i0Var) {
        if (j1.n().f345592b == null || j1.n().f345592b.f66669d == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(i0Var);
        if (arrayList.isEmpty()) {
            return;
        }
        j jVar = new j(arrayList);
        j1.i();
        jVar.doScene(j1.n().f345592b.f66669d, new e(this, arrayList));
    }
}
