package qg2;

import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import y72.r;

/* loaded from: classes13.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336912d;

    public m(NearbyLivePreviewView nearbyLivePreviewView) {
        this.f336912d = nearbyLivePreviewView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y72.m mVar = y72.m.f432745a;
        NearbyLivePreviewView nearbyLivePreviewView = this.f336912d;
        r rVarF = mVar.f(nearbyLivePreviewView.F);
        if (rVarF instanceof y72.i) {
            ((y72.i) rVarF).c();
        }
        nearbyLivePreviewView.q();
    }
}
