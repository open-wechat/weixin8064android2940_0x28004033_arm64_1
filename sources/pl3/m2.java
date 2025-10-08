package pl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class m2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ s2 f328259d;

    public m2(s2 s2Var) {
        this.f328259d = s2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseMvvmActivity baseMvvmActivityC3 = this.f328259d.C3();
        if (baseMvvmActivityC3 == null) {
            return false;
        }
        baseMvvmActivityC3.finish();
        return false;
    }
}
