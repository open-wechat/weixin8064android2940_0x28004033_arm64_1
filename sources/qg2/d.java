package qg2;

import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336901d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(NearbyLivePreviewView nearbyLivePreviewView) {
        super(0);
        this.f336901d = nearbyLivePreviewView;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("NearbyLivePreviewView, live url=");
        fg2.a aVar = this.f336901d.f114615m;
        sb6.append(aVar != null ? aVar.f229046a : null);
        return sb6.toString();
    }
}
