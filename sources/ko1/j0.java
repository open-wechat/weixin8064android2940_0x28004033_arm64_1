package ko1;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k0 f292070d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f292071e;

    public j0(k0 k0Var, ArrayList arrayList) {
        this.f292070d = k0Var;
        this.f292071e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k0 k0Var = this.f292070d;
        k0Var.f292111d = this.f292071e;
        k0Var.notifyDataSetChanged();
        k0Var.f292113f.invoke();
    }
}
