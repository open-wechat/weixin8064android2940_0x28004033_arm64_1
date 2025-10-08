package fg2;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import sf2.f1;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f229121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f229122e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f229123f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i0 f229124g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f1 f229125h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(di5.a aVar, View view, NearbyLivePreviewView nearbyLivePreviewView, i0 i0Var, f1 f1Var) {
        super(0);
        this.f229121d = aVar;
        this.f229122e = view;
        this.f229123f = nearbyLivePreviewView;
        this.f229124g = i0Var;
        this.f229125h = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        di5.a aVar = this.f229121d;
        if (aVar != null) {
            aVar.invoke();
        }
        Boolean boolValueOf = Boolean.valueOf(!this.f229123f.f114619q);
        View view = this.f229122e;
        view.setTag(R.id.k67, boolValueOf);
        view.setTag(R.id.f42452k62, Long.valueOf(SystemClock.elapsedRealtime()));
        boolean z16 = i0.L;
        i0 i0Var = this.f229124g;
        m2.j(i0Var.t(), "checkAutoPlayByOutside: onFirstFrameRendStartCallback feed=" + this.f229125h + " tabId:" + i0Var.f229076e, null);
        return oh5.f0.f319900a;
    }
}
