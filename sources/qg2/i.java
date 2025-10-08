package qg2;

import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import kotlin.jvm.internal.q;
import oh5.f0;
import sf2.f1;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f336907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336908e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(boolean z16, NearbyLivePreviewView nearbyLivePreviewView) {
        super(0);
        this.f336907d = z16;
        this.f336908e = nearbyLivePreviewView;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var;
        float f16 = this.f336907d ? 1.0f : 0.0f;
        NearbyLivePreviewView nearbyLivePreviewView = this.f336908e;
        if (!(nearbyLivePreviewView.getAlpha() == f16)) {
            StringBuilder sb6 = new StringBuilder("set alpha:");
            sb6.append(f16);
            sb6.append(" feedId: ");
            fg2.a aVar = nearbyLivePreviewView.f114615m;
            sb6.append((aVar == null || (f1Var = aVar.f229043c) == null) ? null : Long.valueOf(f1Var.getItemId()));
            nearbyLivePreviewView.r(sb6.toString());
            nearbyLivePreviewView.setAlpha(f16);
        }
        return f0.f319900a;
    }
}
