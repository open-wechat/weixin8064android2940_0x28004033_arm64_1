package androidx.recyclerview.widget;

import java.util.concurrent.Executors;

/* loaded from: classes14.dex */
public abstract class n1 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final k f7856d;

    public n1(d0 d0Var) {
        d dVar = new d(this);
        e eVar = new e(d0Var);
        if (eVar.f7693a == null) {
            synchronized (e.f7691b) {
                if (e.f7692c == null) {
                    e.f7692c = Executors.newFixedThreadPool(2);
                }
            }
            eVar.f7693a = e.f7692c;
        }
        this.f7856d = new k(dVar, new f(null, eVar.f7693a, d0Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f7856d.f7804e.size();
    }
}
