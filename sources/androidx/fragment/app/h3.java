package androidx.fragment.app;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public class h3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i3 f7012d;

    /* renamed from: e */
    public final /* synthetic */ n3 f7013e;

    public h3(n3 n3Var, i3 i3Var) {
        this.f7013e = n3Var;
        this.f7012d = i3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n3 n3Var = this.f7013e;
        ArrayList arrayList = n3Var.f7096b;
        i3 i3Var = this.f7012d;
        arrayList.remove(i3Var);
        n3Var.f7097c.remove(i3Var);
    }
}
