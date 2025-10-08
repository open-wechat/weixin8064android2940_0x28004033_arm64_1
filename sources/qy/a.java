package qy;

import gf5.t4;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public final class a implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f340890d;

    public a(LinkedList linkedList) {
        this.f340890d = linkedList;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Iterator it = this.f340890d.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            int i17 = i16 + 1;
            t4 t4Var = (t4) it.next();
            g4Var.f(i16, t4Var.f244521f[1] ? t4Var.f244519d : "");
            i16 = i17;
        }
    }
}
