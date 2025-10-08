package f73;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import sf2.j5;

/* loaded from: classes7.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226402d;

    public g0(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226402d = finderStreamMonitorView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iMax;
        FinderStreamMonitorView finderStreamMonitorView = this.f226402d;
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
        if (i16 >= 0) {
            boolean z16 = finderStreamMonitorView.f140665n <= i16;
            finderStreamMonitorView.f140665n = i16;
            RecyclerView recyclerView = finderStreamMonitorView.getRecyclerView();
            if (z16) {
                int i17 = i16 + 3;
                DataBuffer dataBuffer2 = finderStreamMonitorView.f140662h;
                if (dataBuffer2 == null) {
                    kotlin.jvm.internal.o.o("data");
                    throw null;
                }
                iMax = Math.min(i17, dataBuffer2.size());
            } else {
                iMax = Math.max(i16 - 3, 0);
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMax));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$observer$1$onEventHappen$2$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/monitor/FinderStreamMonitorView$observer$1$onEventHappen$2$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
