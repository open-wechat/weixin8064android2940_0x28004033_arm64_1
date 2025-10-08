package fg2;

import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f229140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(s0 s0Var) {
        super(0);
        this.f229140d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = this.f229140d.f229159e.iterator();
        while (it.hasNext()) {
            NearbyLivePreviewView nearbyLivePreviewView = (NearbyLivePreviewView) ((WeakReference) it.next()).get();
            if (nearbyLivePreviewView != null) {
                m2.j("NearbyLivePlayerViewRecycler", "checkStopAllView stop view:" + nearbyLivePreviewView + " isPlaying:" + nearbyLivePreviewView.isPlaying(), null);
                if (nearbyLivePreviewView.isPlaying()) {
                    if (nearbyLivePreviewView.isPauseToRemovePlayer) {
                        nearbyLivePreviewView.pause();
                    } else {
                        nearbyLivePreviewView.stop();
                        nearbyLivePreviewView.release();
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
