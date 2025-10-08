package androidx.recyclerview.widget;

import android.util.SparseArray;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class v2 {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f7939a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public int f7940b = 0;

    public void a() {
        int i16 = 0;
        while (true) {
            SparseArray sparseArray = this.f7939a;
            if (i16 >= sparseArray.size()) {
                return;
            }
            ((u2) sparseArray.valueAt(i16)).f7922a.clear();
            i16++;
        }
    }

    public h3 b(int i16) {
        u2 u2Var = (u2) this.f7939a.get(i16);
        if (u2Var == null) {
            return null;
        }
        ArrayList arrayList = u2Var.f7922a;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (h3) arrayList.remove(arrayList.size() - 1);
    }

    public final u2 c(int i16) {
        SparseArray sparseArray = this.f7939a;
        u2 u2Var = (u2) sparseArray.get(i16);
        if (u2Var != null) {
            return u2Var;
        }
        u2 u2Var2 = new u2();
        sparseArray.put(i16, u2Var2);
        return u2Var2;
    }

    public void d(h3 h3Var) {
        int itemViewType = h3Var.getItemViewType();
        ArrayList arrayList = c(itemViewType).f7922a;
        if (((u2) this.f7939a.get(itemViewType)).f7923b <= arrayList.size()) {
            return;
        }
        h3Var.resetInternal();
        arrayList.add(h3Var);
    }

    public void e(int i16, int i17) {
        u2 u2VarC = c(i16);
        u2VarC.f7923b = i17;
        ArrayList arrayList = u2VarC.f7922a;
        while (arrayList.size() > i17) {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
