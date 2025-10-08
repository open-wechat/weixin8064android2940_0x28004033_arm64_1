package pl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class o implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f328269d;

    public o(r rVar) {
        this.f328269d = rVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseMvvmActivity baseMvvmActivityC3 = this.f328269d.C3();
        if (baseMvvmActivityC3 == null) {
            return false;
        }
        baseMvvmActivityC3.finish();
        return false;
    }
}
