package uj5;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class q extends p implements i0 {

    /* renamed from: e */
    public n f373508e = n.f373493d;

    /* renamed from: f */
    public boolean f373509f;

    public final void c(s sVar) {
        w0 w0Var;
        if (!this.f373509f) {
            this.f373508e = this.f373508e.clone();
            this.f373509f = true;
        }
        n nVar = this.f373508e;
        n nVar2 = sVar.f373513d;
        nVar.getClass();
        int i16 = 0;
        while (true) {
            int size = nVar2.f373494a.f373535e.size();
            w0Var = nVar2.f373494a;
            if (i16 >= size) {
                break;
            }
            nVar.h((Map.Entry) w0Var.f373535e.get(i16));
            i16++;
        }
        Iterator it = w0Var.c().iterator();
        while (it.hasNext()) {
            nVar.h((Map.Entry) it.next());
        }
    }
}
