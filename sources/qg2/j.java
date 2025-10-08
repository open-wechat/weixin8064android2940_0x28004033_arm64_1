package qg2;

import ah0.v;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(NearbyLivePreviewView nearbyLivePreviewView) {
        super(1);
        this.f336909d = nearbyLivePreviewView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v.V(new i(((Boolean) obj).booleanValue(), this.f336909d));
        return f0.f319900a;
    }
}
