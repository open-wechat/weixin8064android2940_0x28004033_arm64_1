package fp0;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import ph5.n0;

/* loaded from: classes6.dex */
public final class r implements ea.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f232548d;

    public r(u uVar) {
        this.f232548d = uVar;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
    }

    @Override // ea.c
    public void j1(ea.i tab) {
        gp0.j jVar;
        kotlin.jvm.internal.o.g(tab, "tab");
        u uVar = this.f232548d;
        RecyclerView recyclerView = uVar.R;
        if (!(recyclerView != null && recyclerView.getScrollState() == 0) || (jVar = (gp0.j) n0.Y(uVar.W, tab.f219939e)) == null) {
            return;
        }
        Iterator it = uVar.getAdapter().f347609d.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((gp0.k) it.next()).f255116d == jVar.f255110b) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (i16 < 0) {
            return;
        }
        u.N(uVar, i16);
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
    }
}
