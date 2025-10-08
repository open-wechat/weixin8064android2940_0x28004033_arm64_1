package ml3;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import hl.a2;
import java.util.ArrayList;
import java.util.Collections;
import ph5.c0;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f305802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f305803e;

    public m(q qVar, g gVar) {
        this.f305802d = qVar;
        this.f305803e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRecyclerView wxRecyclerViewA = ((a2) ((oh5.n) this.f305802d.f305805d).getValue()).a();
        int iH = c0.h(this.f305803e.f305795b);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iH));
        Collections.reverse(arrayList);
        ie0.a.d(wxRecyclerViewA, arrayList.toArray(), "com/tencent/mm/plugin/repairer/ui/monitor/RepairerMonitorListUIC$observeState$1$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        wxRecyclerViewA.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(wxRecyclerViewA, "com/tencent/mm/plugin/repairer/ui/monitor/RepairerMonitorListUIC$observeState$1$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
