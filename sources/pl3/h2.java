package pl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes6.dex */
public final class h2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ l2 f328214d;

    public h2(l2 l2Var) {
        this.f328214d = l2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseMvvmActivity baseMvvmActivityC3 = this.f328214d.C3();
        if (baseMvvmActivityC3 == null) {
            return false;
        }
        baseMvvmActivityC3.finish();
        return false;
    }
}
