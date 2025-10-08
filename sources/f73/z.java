package f73;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import sf2.j5;

/* loaded from: classes7.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226581d;

    public z(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226581d = finderStreamMonitorView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderStreamMonitorView finderStreamMonitorView = this.f226581d;
        DataBuffer dataBuffer = finderStreamMonitorView.f140662h;
        if (dataBuffer == null) {
            kotlin.jvm.internal.o.o("data");
            throw null;
        }
        Iterator<T> it = dataBuffer.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((j5) it.next()).getItemId() == finderStreamMonitorView.f140664m) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        RecyclerView.LayoutManager layoutManager = finderStreamMonitorView.getRecyclerView().getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iMax = Math.max(0, i16);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        arrayList.add(Integer.valueOf(iMax));
        Collections.reverse(arrayList);
        ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$clickListener$1$3", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$clickListener$1$3", "run", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }
}
