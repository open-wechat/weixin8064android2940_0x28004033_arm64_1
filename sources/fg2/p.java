package fg2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import sf2.f1;
import wq4.jp1;
import wq4.u52;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f229141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f229142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f229143f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i0 f229144g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f229145h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f229146i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f229147m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.a f229148n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.p f229149o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, f1 f1Var, NearbyLivePreviewView nearbyLivePreviewView, i0 i0Var, kotlin.jvm.internal.h0 h0Var, di5.a aVar, View view, di5.a aVar2, di5.p pVar) {
        super(0);
        this.f229141d = str;
        this.f229142e = f1Var;
        this.f229143f = nearbyLivePreviewView;
        this.f229144g = i0Var;
        this.f229145h = h0Var;
        this.f229146i = aVar;
        this.f229147m = view;
        this.f229148n = aVar2;
        this.f229149o = pVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String liveUrl = this.f229141d;
        kotlin.jvm.internal.o.f(liveUrl, "$liveUrl");
        f1 f1Var = this.f229142e;
        a aVar = new a(liveUrl, f1Var, true);
        NearbyLivePreviewView nearbyLivePreviewView = this.f229143f;
        nearbyLivePreviewView.setMediaSource(aVar);
        di5.a aVar2 = this.f229146i;
        View view = this.f229147m;
        NearbyLivePreviewView nearbyLivePreviewView2 = this.f229143f;
        i0 i0Var = this.f229144g;
        f1 f1Var2 = this.f229142e;
        n nVar = new n(aVar2, view, nearbyLivePreviewView2, i0Var, f1Var2);
        m mVar = new m(this.f229148n, i0Var, f1Var2);
        o oVar = new o(this.f229149o, i0Var, f1Var2);
        y72.h hVarA = y72.m.f432745a.a(f1Var2.getItemId());
        boolean z16 = hVarA.f432732b;
        nearbyLivePreviewView.setIsReuse(z16);
        if (z16) {
            y72.j jVar = hVarA.f432733c;
            xh0.w wVar = jVar != null ? jVar.f432761h : null;
            kotlin.jvm.internal.o.d(wVar);
            ((xh0.t) wVar).D(true);
            nearbyLivePreviewView.t(hVarA, nVar, mVar, oVar);
        } else {
            nearbyLivePreviewView.setMute(true);
            dc5.f.K(this.f229143f, nVar, mVar, oVar, null, 8, null);
        }
        xh0.w player = nearbyLivePreviewView.getPlayer();
        i0 i0Var2 = this.f229144g;
        if (player != null) {
            ((xh0.t) player).G(i0Var2.f229081j, i0Var2.f229082k);
        }
        l62.k kVar = (l62.k) this.f229145h.f292782d;
        if (kVar != null) {
            jp1 liveInfo = f1Var.getFeedObject().getFeedObject().getLiveInfo();
            kVar.c(liveInfo != null ? (u52) liveInfo.getCustom(27) : null);
        }
        m2.j(i0Var2.t(), "checkAutoPlayByOutside: canReusePlayer:" + z16 + " view:" + nearbyLivePreviewView, null);
        return oh5.f0.f319900a;
    }
}
