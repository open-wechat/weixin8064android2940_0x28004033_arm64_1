package ck1;

import android.content.Context;
import android.util.SparseArray;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.b95;
import wq4.oh5;
import wq4.rk5;
import wq4.un;

/* loaded from: classes12.dex */
public class d2 extends m {

    /* renamed from: t, reason: collision with root package name */
    public List f24449t;

    /* renamed from: u, reason: collision with root package name */
    public final SparseArray f24450u;

    /* renamed from: v, reason: collision with root package name */
    public int f24451v;

    public d2(Context context) {
        super(context);
        this.f24449t = null;
        this.f24450u = new SparseArray();
        this.f24512s = new c2(this);
    }

    @Override // ck1.m, vw4.e
    public Object[] a(int i16) {
        k kVarL = l(i16);
        un unVarJ = j(i16);
        if (kVarL == null) {
            return super.a(i16);
        }
        Object[] objArr = new Object[4];
        objArr[0] = this;
        objArr[1] = kVarL.f24493d;
        objArr[2] = Integer.valueOf(i16 < this.f24451v ? 39 : 56);
        objArr[3] = unVarJ != null ? unVarJ.f411791m : "";
        return objArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vw4.e, android.widget.Adapter
    /* renamed from: c */
    public vw4.c getItem(int i16) {
        Object obj;
        String str;
        rk5 rk5Var;
        int size = this.f24504h;
        if (size != 0) {
            return super.getItem(i16);
        }
        SparseArray sparseArray = this.f24450u;
        dk1.a aVar = (dk1.a) sparseArray.get(i16);
        if (aVar != null || this.f24449t.size() <= 0) {
            return aVar;
        }
        Iterator it = this.f24449t.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = 0;
                break;
            }
            b95 b95Var = (b95) it.next();
            if (size == i16) {
                oh5 oh5Var = b95Var.f395376d;
                obj = oh5Var != null ? oh5Var.f406577d : null;
                rk5Var = (rk5) b95Var.f395378f.get(0);
            } else {
                int size2 = b95Var.f395378f.size() + size;
                LinkedList linkedList = b95Var.f395378f;
                if (i16 < size2) {
                    rk5Var = (rk5) linkedList.get(i16 - size);
                    break;
                }
                size += linkedList.size();
            }
        }
        Object obj2 = obj;
        obj = rk5Var;
        str = obj2;
        f fVar = new f(obj, str);
        fVar.f212075f = i16;
        fVar.f212074e = i16;
        sparseArray.put(i16, fVar);
        return fVar;
    }

    @Override // ck1.m
    public void f(un unVar, boolean z16) {
        super.f(unVar, z16);
        if (this.f24451v == 0) {
            this.f24451v = this.f24504h;
        }
    }

    @Override // ck1.m
    public void g() {
        super.g();
    }

    @Override // ck1.m, vw4.e, android.widget.Adapter
    public int getCount() {
        List<b95> list;
        LinkedList linkedList;
        int size = this.f24504h;
        if (size == 0 && (list = this.f24449t) != null) {
            for (b95 b95Var : list) {
                if (b95Var != null && (linkedList = b95Var.f395378f) != null) {
                    size += linkedList.size();
                }
            }
        }
        return size;
    }

    @Override // ck1.m
    public void n(String str, List list) {
        super.n(str, list);
        this.f24451v = this.f24504h;
    }
}
