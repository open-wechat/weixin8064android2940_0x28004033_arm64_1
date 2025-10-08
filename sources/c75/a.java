package c75;

import android.util.SparseArray;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.v2;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class a extends v2 {

    /* renamed from: c, reason: collision with root package name */
    public final int f20311c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f20312d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f20313e = new LinkedList();

    public a(int i16) {
        this.f20311c = i16;
    }

    @Override // androidx.recyclerview.widget.v2
    public void a() {
        super.a();
        SparseArray sparseArray = this.f20312d;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            sparseArray.keyAt(i16);
            ((b) sparseArray.valueAt(i16)).f20320a.clear();
        }
        this.f20313e.clear();
    }

    @Override // androidx.recyclerview.widget.v2
    public h3 b(int i16) {
        b bVar = (b) this.f20312d.get(i16);
        if (bVar == null) {
            return null;
        }
        LinkedList linkedList = bVar.f20320a;
        if (!(!linkedList.isEmpty())) {
            return null;
        }
        h3 h3Var = (h3) linkedList.removeLast();
        this.f20313e.remove(h3Var);
        return h3Var;
    }

    @Override // androidx.recyclerview.widget.v2
    public void d(h3 scrap) {
        kotlin.jvm.internal.o.g(scrap, "scrap");
        int itemViewType = scrap.getItemViewType();
        SparseArray sparseArray = this.f20312d;
        b bVar = (b) sparseArray.get(itemViewType);
        if (bVar == null) {
            bVar = new b();
            sparseArray.put(itemViewType, bVar);
        }
        bVar.f20320a.add(scrap);
        LinkedList linkedList = this.f20313e;
        linkedList.add(scrap);
        if (linkedList.size() > this.f20311c) {
            h3 h3Var = (h3) linkedList.removeFirst();
            ((b) sparseArray.get(h3Var.getItemViewType())).f20320a.remove(h3Var);
        }
    }
}
