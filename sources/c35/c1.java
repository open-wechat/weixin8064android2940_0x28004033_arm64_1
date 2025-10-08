package c35;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class c1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseMvvmActivity f19381d;

    public c1(BaseMvvmActivity baseMvvmActivity) {
        this.f19381d = baseMvvmActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.Mvvm.SelectLabelActionBarUIC", "BackBtnListener: ", null);
        this.f19381d.finish();
        return true;
    }
}
