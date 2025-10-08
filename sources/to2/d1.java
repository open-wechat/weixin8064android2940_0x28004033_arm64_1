package to2;

import android.util.SparseArray;
import androidx.recyclerview.widget.u2;
import androidx.recyclerview.widget.v2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d1 extends androidx.lifecycle.c1 {

    /* renamed from: d, reason: collision with root package name */
    public final v2 f366187d;

    /* renamed from: e, reason: collision with root package name */
    public final v2 f366188e;

    /* renamed from: f, reason: collision with root package name */
    public final v2 f366189f;

    /* renamed from: g, reason: collision with root package name */
    public final v2 f366190g;

    /* renamed from: h, reason: collision with root package name */
    public final v2 f366191h;

    /* renamed from: i, reason: collision with root package name */
    public final v2 f366192i;

    /* renamed from: m, reason: collision with root package name */
    public final v2 f366193m;

    /* renamed from: n, reason: collision with root package name */
    public final v2 f366194n;

    public d1() {
        c1 c1Var = new c1();
        c1Var.e(4, 18);
        c1Var.e(2, 6);
        c1Var.e(2003, 0);
        b1 b1Var = new b1();
        b1Var.e(4, 18);
        b1Var.e(2, 6);
        this.f366187d = b1Var;
        v2 v2Var = new v2();
        v2Var.e(2, 16);
        v2Var.e(4, 12);
        this.f366188e = v2Var;
        v2 v2Var2 = new v2();
        v2Var2.e(4, 20);
        v2Var2.e(2, 20);
        v2Var2.e(-3, 2);
        v2Var2.e(2003, 0);
        this.f366189f = v2Var2;
        v2 v2Var3 = new v2();
        v2Var3.e(4, 20);
        v2Var3.e(2, 20);
        v2Var3.e(-3, 2);
        v2Var3.e(2003, 0);
        this.f366190g = v2Var3;
        v2 v2Var4 = new v2();
        v2Var4.e(4, 20);
        v2Var4.e(2, 20);
        v2Var4.e(-3, 2);
        this.f366191h = v2Var4;
        v2 v2Var5 = new v2();
        v2Var5.e(5, 10);
        v2Var5.e(1, 10);
        v2Var5.e(2, 10);
        this.f366192i = v2Var5;
        v2 v2Var6 = new v2();
        v2Var6.e(5, 10);
        v2Var6.e(1, 10);
        v2Var6.e(2, 10);
        this.f366193m = v2Var6;
        v2 v2Var7 = new v2();
        v2Var7.e(4, 10);
        v2Var7.e(2, 10);
        SparseArray sparseArray = new SparseArray();
        u2 u2Var = (u2) sparseArray.get(4);
        if (u2Var == null) {
            u2Var = new u2();
            sparseArray.put(4, u2Var);
        }
        u2Var.f7923b = 10;
        ArrayList arrayList = u2Var.f7922a;
        while (arrayList.size() > 10) {
            arrayList.remove(arrayList.size() - 1);
        }
        v2 v2Var8 = new v2();
        v2Var8.e(2, 15);
        v2Var8.e(4, 15);
        v2Var8.e(1, 15);
        this.f366194n = v2Var8;
    }
}
