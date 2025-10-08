package nz4;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes3.dex */
public final class w0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f315773d;

    public w0(j1 j1Var) {
        this.f315773d = j1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseMvvmActivity baseMvvmActivityC3 = this.f315773d.C3();
        if (baseMvvmActivityC3 == null) {
            return true;
        }
        baseMvvmActivityC3.finish();
        return true;
    }
}
