package jc2;

import com.tencent.mm.plugin.finder.live.multistream.panel.preview.MultiStreamPreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import ph5.d0;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f279095d;

    public b(c cVar) {
        this.f279095d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("onFinish createdViews ");
        c cVar = this.f279095d;
        ConcurrentLinkedQueue concurrentLinkedQueue = cVar.f279097b;
        ArrayList arrayList = new ArrayList(d0.q(concurrentLinkedQueue, 10));
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((WeakReference) it.next()).hashCode()));
        }
        sb6.append(arrayList);
        m2.j("FinderLivePlayerViewRecycler", sb6.toString(), null);
        Iterator it5 = cVar.f279097b.iterator();
        while (it5.hasNext()) {
            MultiStreamPreviewView multiStreamPreviewView = (MultiStreamPreviewView) ((WeakReference) it5.next()).get();
            if (multiStreamPreviewView != null) {
                multiStreamPreviewView.d();
            }
        }
        cVar.f279097b.clear();
        cVar.f279096a.clear();
        cVar.f279098c.removeCallbacksAndMessages(null);
    }
}
