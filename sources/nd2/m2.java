package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import qb2.w6;
import wq4.dj1;

/* loaded from: classes.dex */
public final class m2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f310200d;

    public m2(x2 x2Var) {
        this.f310200d = x2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        x2 x2Var = this.f310200d;
        LiveMutableData liveMutableData = ((h62.t) x2Var.f310257b.a(h62.t.class)).f259306n;
        dj1 dj1Var = new dj1();
        x2Var.getClass();
        z52.h hVar = (z52.h) w6.f335066d.get("findercoin_5_14239178507806247143");
        dj1Var.set(0, hVar != null ? hVar.e1() : null);
        dj1Var.set(2, "\u542c\u4e86\u8fd9\u4e48\u4e45\uff0c\u7ed9\u4ed6\u9001\u6735\u82b1\u5427");
        dj1Var.set(3, 5000);
        dj1Var.set(4, 1);
        liveMutableData.postValue(dj1Var);
        return true;
    }
}
