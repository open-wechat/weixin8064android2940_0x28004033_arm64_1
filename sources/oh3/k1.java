package oh3;

import android.util.SparseArray;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public abstract class k1 implements mh3.r {

    /* renamed from: b, reason: collision with root package name */
    public final int f319728b;

    /* renamed from: c, reason: collision with root package name */
    public final int f319729c;

    /* renamed from: a, reason: collision with root package name */
    public boolean f319727a = false;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f319730d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f319731e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public long f319732f = 0;

    public k1(int i16, int i17) {
        this.f319728b = i16 <= 0 ? 3 : i16;
        this.f319729c = i17 <= 0 ? 300000 : i17;
    }

    public void a() {
        this.f319727a = false;
        b();
    }

    public void b() {
        rg0.j1.e().j(new i1(this));
    }
}
