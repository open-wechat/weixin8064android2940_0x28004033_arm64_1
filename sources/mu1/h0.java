package mu1;

import java.util.List;

/* loaded from: classes10.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f307020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f307021e;

    public h0(j0 j0Var, List list) {
        this.f307020d = j0Var;
        this.f307021e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j0 j0Var = this.f307020d;
        j0Var.f307033o.f307008e.clear();
        j0Var.f307033o.f307008e.addAll(this.f307021e);
        j0Var.f307033o.notifyDataSetChanged();
    }
}
