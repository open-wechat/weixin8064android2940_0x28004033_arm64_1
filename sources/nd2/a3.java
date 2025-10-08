package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import qb2.nc;
import wq4.a52;

/* loaded from: classes.dex */
public final class a3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f310113d;

    public a3(g3 g3Var) {
        this.f310113d = g3Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        LiveMutableData liveMutableData;
        kotlin.jvm.internal.o.g(it, "it");
        h62.w wVar = (h62.w) nc.f334681a.i(h62.w.class);
        if (wVar != null && (liveMutableData = wVar.f259317h) != null) {
            a52 a52Var = new a52();
            a52Var.set(1, g3.a(this.f310113d));
            a52Var.set(2, "test\u4e00\u952e\u9001\u793c");
            liveMutableData.postValue(a52Var);
        }
        return true;
    }
}
