package v52;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class q4 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f378619e;

    public q4(FinderLiveViewCallback finderLiveViewCallback, boolean z16) {
        this.f378618d = finderLiveViewCallback;
        this.f378619e = z16;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        List list;
        xd2.m mVarY;
        this.f378618d.f105652q.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        androidx.recyclerview.widget.c2 adapter = this.f378618d.f105652q.getAdapter();
        Object obj = null;
        s1 s1Var = adapter instanceof s1 ? (s1) adapter : null;
        tb2.e eVar = (s1Var == null || (mVarY = s1Var.y(this.f378618d.f105655t.f378680f)) == null) ? null : mVarY.f422691e;
        zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
        boolean z16 = false;
        boolean zY = ah0.v.y(v0Var != null ? v0Var.W1 : 0, 8);
        if (eVar != null && (list = ((zd2.d4) eVar.a(zd2.d4.class)).f443714w) != null) {
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (x8.D0(((xd2.p) next).f422719a, v0Var != null ? v0Var.k5() : null)) {
                        obj = next;
                        break;
                    }
                }
            }
            obj = (xd2.p) obj;
        }
        boolean z17 = obj != null;
        if (v0Var != null && v0Var.W4()) {
            z16 = true;
        }
        if (!z16 || zY || z17) {
            return;
        }
        ah0.v.T(800L, new p4(this.f378618d, this.f378619e));
    }
}
