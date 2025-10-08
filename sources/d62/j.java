package d62;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.lifecycle.k0;
import com.tencent.mm.plugin.finder.live.plugin.vb;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import wq4.kg1;

/* loaded from: classes3.dex */
public final class j implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f208370d;

    public j(q qVar) {
        this.f208370d = qVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        kg1 kg1Var = (kg1) obj;
        q qVar = this.f208370d;
        if (kg1Var != null) {
            boolean z16 = false;
            if (kg1Var.getInteger(0) != 0) {
                if (kg1Var.getInteger(0) == 1) {
                    m2.j("FinderLiveViewPagerComm", "liveDataLog ".concat("curBoxObserver switchToBox"), null);
                    ea.i iVarK = qVar.f208380s.k(1);
                    Object obj2 = iVarK != null ? iVarK.f219935a : null;
                    f62.e eVar = obj2 instanceof f62.e ? (f62.e) obj2 : null;
                    if (eVar != null) {
                        ImageView imageView = eVar.f226089d;
                        if (imageView != null && imageView.getVisibility() == 0) {
                            z16 = true;
                        }
                    }
                    qVar.D1(1);
                    xb xbVar = (xb) qVar.W0(xb.class);
                    if (xbVar == null) {
                        return;
                    }
                    String str = "status FINDER_LIVE_SWITCH_BOX true, hasReddot:" + z16;
                    kotlin.jvm.internal.o.g(str, "str");
                    m2.j("FinderLiveViewPagerComm", "mainFlowLog ".concat(str), null);
                    aj0.b bVar = aj0.b.V4;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isShow", true);
                    qVar.f208378q.statusChange(bVar, bundle);
                    m2.j("FinderLiveBoxCommentPlugin", "resumeBoxComment " + xbVar.hashCode() + " id:" + xbVar.f108971q, null);
                    ViewTreeObserver viewTreeObserver = xbVar.s1().getViewTreeObserver();
                    oh5.g gVar = xbVar.f108974t;
                    if (viewTreeObserver != null) {
                        viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ((oh5.n) gVar).getValue());
                    }
                    ViewTreeObserver viewTreeObserver2 = xbVar.s1().getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        viewTreeObserver2.addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ((oh5.n) gVar).getValue());
                    }
                    WxRecyclerView wxRecyclerViewS1 = xbVar.s1();
                    oh5.g gVar2 = xbVar.f108975u;
                    wxRecyclerViewS1.U0((vb) ((oh5.n) gVar2).getValue());
                    xbVar.s1().f((vb) ((oh5.n) gVar2).getValue());
                    xbVar.y1(true);
                    return;
                }
                return;
            }
        }
        m2.j("FinderLiveViewPagerComm", "liveDataLog ".concat("curBoxObserver switchToPublic"), null);
        qVar.E1();
    }
}
