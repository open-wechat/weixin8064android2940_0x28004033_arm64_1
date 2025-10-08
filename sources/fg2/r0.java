package fg2;

import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes9.dex */
public final class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s0 f229154d;

    public r0(s0 s0Var) {
        this.f229154d = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("onFinish createdViews ");
        s0 s0Var = this.f229154d;
        ConcurrentLinkedQueue concurrentLinkedQueue = s0Var.f229159e;
        ArrayList arrayList = new ArrayList(ph5.d0.q(concurrentLinkedQueue, 10));
        Iterator it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((WeakReference) it.next()).hashCode()));
        }
        sb6.append(arrayList);
        m2.j("NearbyLivePlayerViewRecycler", sb6.toString(), null);
        ConcurrentLinkedQueue concurrentLinkedQueue2 = s0Var.f229159e;
        Iterator it5 = concurrentLinkedQueue2.iterator();
        while (it5.hasNext()) {
            NearbyLivePreviewView nearbyLivePreviewView = (NearbyLivePreviewView) ((WeakReference) it5.next()).get();
            if (nearbyLivePreviewView != null) {
                nearbyLivePreviewView.stop();
                nearbyLivePreviewView.release();
                nearbyLivePreviewView.r("completelyQuit");
                xh0.w wVar = nearbyLivePreviewView.player;
                if (wVar != null) {
                    ((xh0.t) wVar).x();
                }
            }
        }
        concurrentLinkedQueue2.clear();
        s0Var.f229158d.clear();
        s0Var.f229160f.removeCallbacksAndMessages(null);
    }
}
