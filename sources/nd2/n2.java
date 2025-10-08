package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import qb2.w6;
import wq4.dj1;

/* loaded from: classes.dex */
public final class n2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f310204d;

    public n2(x2 x2Var) {
        this.f310204d = x2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        x2 x2Var = this.f310204d;
        LiveMutableData liveMutableData = ((h62.t) x2Var.f310257b.a(h62.t.class)).f259306n;
        dj1 dj1Var = new dj1();
        x2Var.getClass();
        z52.h hVar = (z52.h) w6.f335066d.get("MMFinderLiveGift100001");
        dj1Var.set(0, hVar != null ? hVar.e1() : null);
        liveMutableData.postValue(dj1Var);
        return true;
    }
}
