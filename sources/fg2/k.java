package fg2;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import sf2.f1;
import sf2.j5;
import wq4.dy3;
import wq4.jp1;
import wq4.u52;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f229104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j5 f229105e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f229106f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f229107g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f229108h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f229109i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ dy3 f229110m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f229111n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, j5 j5Var, i0 i0Var, int i16, NearbyLivePreviewView nearbyLivePreviewView, View view, dy3 dy3Var, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f229104d = str;
        this.f229105e = j5Var;
        this.f229106f = i0Var;
        this.f229107g = i16;
        this.f229108h = nearbyLivePreviewView;
        this.f229109i = view;
        this.f229110m = dy3Var;
        this.f229111n = h0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Object next;
        xh0.w wVar;
        xh0.w wVar2;
        String liveUrl = this.f229104d;
        kotlin.jvm.internal.o.f(liveUrl, "$liveUrl");
        f1 f1Var = (f1) this.f229105e;
        i0 i0Var = this.f229106f;
        int i16 = this.f229107g;
        a aVar = new a(liveUrl, f1Var, i0Var.A(i16));
        NearbyLivePreviewView nearbyLivePreviewView = this.f229108h;
        nearbyLivePreviewView.setMediaSource(aVar);
        View view = this.f229109i;
        FrameLayout frameLayout = view != null ? (FrameLayout) view.findViewById(R.id.icp) : null;
        int iHashCode = frameLayout != null ? frameLayout.hashCode() : 0;
        Iterator it = i0Var.f229097z.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            g gVar = (g) next;
            if (gVar.f229060a == i16 && gVar.f229061b == iHashCode) {
                break;
            }
        }
        g gVar2 = (g) next;
        boolean z16 = gVar2 != null ? gVar2.f229062c : true;
        i0 i0Var2 = this.f229106f;
        View view2 = this.f229109i;
        j5 j5Var = this.f229105e;
        j jVar = new j(i0Var2, view2, j5Var, this.f229107g, this.f229108h);
        y72.h hVarA = y72.m.f432745a.a(((f1) j5Var).getItemId());
        boolean z17 = hVarA.f432732b;
        nearbyLivePreviewView.setIsReuse(z17);
        y72.j jVar2 = hVarA.f432733c;
        if (z17) {
            if (jVar2 != null && (wVar2 = jVar2.f432761h) != null) {
                ((xh0.t) wVar2).D(z16);
            }
            nearbyLivePreviewView.t(hVarA, jVar, null, null);
        } else {
            if (((f82.j0) ((y00.n0) bv4.n0.c(y00.n0.class))).q9() && jVar2 != null && (wVar = jVar2.f432761h) != null) {
                xh0.w.s(wVar, false, false, false, 6, null);
            }
            nearbyLivePreviewView.setMute(z16);
            dc5.f.K(this.f229108h, jVar, null, null, null, 14, null);
        }
        xh0.w player = nearbyLivePreviewView.getPlayer();
        if (player != null) {
            ((xh0.t) player).G(i0Var.f229081j, i0Var.f229082k);
        }
        m2.j(i0Var.t(), "checkAutoPlay canReusePlayer:" + z17 + " view:" + nearbyLivePreviewView + ",previewTimeLimit:" + this.f229110m.getInteger(2), null);
        l62.k kVar = (l62.k) this.f229111n.f292782d;
        if (kVar != null) {
            jp1 liveInfo = f1Var.getFeedObject().getFeedObject().getLiveInfo();
            kVar.c(liveInfo != null ? (u52) liveInfo.getCustom(27) : null);
        }
        m2.j(i0Var.t(), "checkAutoPlay pos:" + i16 + " startCountDown!", null);
        return oh5.f0.f319900a;
    }
}
