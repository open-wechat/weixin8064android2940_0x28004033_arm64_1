package ne;

import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.page.ae;
import com.tencent.mm.plugin.appbrand.page.be;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.s6;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.skyline.IRouteBackCallback;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class y implements IRouteBackCallback {

    /* renamed from: a */
    public final SparseArray f310695a = new SparseArray();

    /* renamed from: b */
    public final /* synthetic */ w f310696b;

    public y(w wVar) {
        this.f310696b = wVar;
    }

    @Override // com.tencent.skyline.IRouteBackCallback
    public void onBack(final int i16, final int i17) throws JSONException {
        boolean z16;
        int i18;
        if (i16 != this.f310696b.M()) {
            return;
        }
        if (!s4.a()) {
            p5 p5Var = (p5) this.f310696b.F();
            if (p5Var == null) {
                m2.e("Luggage.MPPageRendererSkylineImpl", "mSkylineNotifyRouteBackCallback.onBack, windowId:%d, pageId:%d, null == component", Integer.valueOf(i16), Integer.valueOf(i17));
                return;
            } else {
                p5Var.p(new Runnable() { // from class: ne.y$$b
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.f310700d.onBack(i16, i17);
                    }
                });
                return;
            }
        }
        boolean z17 = x8.f182599a;
        int iHash = Objects.hash(2, Long.valueOf(SystemClock.elapsedRealtime()));
        long j16 = iHash;
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) this.f310696b.F();
        nh5.a.g(null, bVar.P1());
        int i19 = 0;
        try {
            synchronized (bVar.f81877s1) {
                be beVar = bVar.f81881w1;
                if (beVar != null) {
                    Iterator it = ((com.tencent.mm.plugin.appbrand.page.m) beVar).f81754e.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z16 = false;
                            break;
                        } else if (((ae) it.next()).f81368c == i17) {
                            z16 = true;
                            break;
                        }
                    }
                    if (z16) {
                        int i26 = 0;
                        while (true) {
                            ae aeVar = (ae) ((com.tencent.mm.plugin.appbrand.page.m) bVar.f81881w1).f81754e.peekLast();
                            if (aeVar == null) {
                                break;
                            }
                            ((com.tencent.mm.plugin.appbrand.page.m) bVar.f81881w1).d();
                            i26++;
                            if (i17 == aeVar.f81368c) {
                                if (((com.tencent.mm.plugin.appbrand.page.m) bVar.f81881w1).f81754e.isEmpty()) {
                                    bVar.f81881w1.v(aeVar);
                                    i18 = i26;
                                    i19 = 1;
                                }
                            }
                        }
                        i18 = i26;
                        i19 = i18;
                    }
                }
                bVar.W.O(bVar.e1(), bVar);
                bVar.W.t(j16, qd.NAVIGATE_BACK, null, null);
            }
            if (i19 <= 0) {
                return;
            }
            z zVar = new z(this, ((com.tencent.luggage.sdk.jsapi.component.b) this.f310696b.F()).W, iHash);
            this.f310695a.put(i17, zVar);
            this.f310696b.Z(zVar);
        } finally {
            if (0 != 0) {
                bVar.W.getContainer().y(bVar.W, "scene_swipe_back");
            } else {
                bVar.W.O(bVar.e1(), bVar);
                bVar.W.t(j16, qd.NAVIGATE_BACK, null, null);
            }
        }
    }

    @Override // com.tencent.skyline.IRouteBackCallback
    public void onBackDone(final int i16, final int i17) {
        w wVar = this.f310696b;
        if (i16 != wVar.M()) {
            return;
        }
        if (!s4.a()) {
            p5 p5Var = (p5) wVar.F();
            if (p5Var == null) {
                m2.e("Luggage.MPPageRendererSkylineImpl", "mSkylineNotifyRouteBackCallback.onBackDone, windowId:%d, pageId:%d, null == component", Integer.valueOf(i16), Integer.valueOf(i17));
                return;
            } else {
                p5Var.p(new Runnable() { // from class: ne.y$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f310697d.onBackDone(i16, i17);
                    }
                });
                return;
            }
        }
        SparseArray sparseArray = this.f310695a;
        int iIndexOfKey = sparseArray.indexOfKey(i17);
        if (iIndexOfKey >= 0) {
            s6 s6Var = (s6) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
            s6Var.run();
        }
    }
}
