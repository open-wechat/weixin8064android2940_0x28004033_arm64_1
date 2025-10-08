package pl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class k4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ n4 f328250d;

    public k4(n4 n4Var) {
        this.f328250d = n4Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseMvvmActivity baseMvvmActivityC3 = this.f328250d.C3();
        if (baseMvvmActivityC3 == null) {
            return false;
        }
        baseMvvmActivityC3.finish();
        return false;
    }
}
