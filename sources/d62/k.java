package d62;

import android.view.ViewGroup;
import androidx.lifecycle.k0;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.live.plugin.gi0;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class k implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f208371d;

    public k(q qVar) {
        this.f208371d = qVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        q qVar = this.f208371d;
        boolean zV0 = qVar.v0();
        m2.j("FinderLiveViewPagerComm", "onCardVisibleLiveData, visible = " + bool + ", isLandscape = " + zV0, null);
        if (zV0 || qVar.f208381t.getChildCount() < 2) {
            return;
        }
        kotlin.jvm.internal.o.d(bool);
        int i16 = bool.booleanValue() ? qVar.A : 0;
        xb xbVar = (xb) qVar.W0(xb.class);
        if (xbVar != null) {
            ViewGroup.LayoutParams layoutParams = xbVar.s1().getLayoutParams();
            layoutParams.width = nk.b(a3.f181960a).x - i16;
            xbVar.s1().setLayoutParams(layoutParams);
            c2 adapter = xbVar.s1().getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
        gi0 gi0Var = (gi0) qVar.W0(gi0.class);
        if (gi0Var != null) {
            ViewGroup.LayoutParams layoutParams2 = gi0Var.t1().getLayoutParams();
            layoutParams2.width = nk.b(a3.f181960a).x - i16;
            gi0Var.t1().setLayoutParams(layoutParams2);
            c2 adapter2 = gi0Var.t1().getAdapter();
            if (adapter2 != null) {
                adapter2.notifyDataSetChanged();
            }
        }
    }
}
