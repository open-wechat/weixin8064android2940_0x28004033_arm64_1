package androidx.fragment.app;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public class g3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i3 f6996d;

    /* renamed from: e */
    public final /* synthetic */ n3 f6997e;

    public g3(n3 n3Var, i3 i3Var) {
        this.f6997e = n3Var;
        this.f6996d = i3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = this.f6997e.f7096b;
        i3 i3Var = this.f6996d;
        if (arrayList.contains(i3Var)) {
            i3Var.f7075a.a(i3Var.f7077c.mView);
        }
    }
}
