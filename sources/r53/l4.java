package r53;

import android.util.SparseArray;

/* loaded from: classes7.dex */
public abstract class l4 {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f342407a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public static ma5.d f342408b;

    public static void a(int i16, h4 h4Var) {
        p4 p4Var;
        SparseArray sparseArray = f342407a;
        synchronized (sparseArray) {
            p4Var = (p4) sparseArray.get(i16);
            if (p4Var == null) {
                p4Var = new p4(null);
                sparseArray.put(i16, p4Var);
            }
        }
        p4Var.x(h4Var);
    }

    public static void b(int i16, final com.tencent.mm.protobuf.f fVar) {
        p4 p4Var;
        SparseArray sparseArray = f342407a;
        synchronized (sparseArray) {
            p4Var = (p4) sparseArray.get(i16);
        }
        if (p4Var != null) {
            p4Var.i(fVar);
        }
        zq.g.c(d4.class, Integer.valueOf(i16), new zq.o() { // from class: r53.l4$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((d4) nVar).i(fVar);
                return false;
            }
        });
    }
}
