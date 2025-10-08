package o25;

import android.view.MenuItem;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MvvmContactListUI f316093d;

    public b(MvvmContactListUI mvvmContactListUI) {
        this.f316093d = mvvmContactListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f316093d.onBackPressed();
        return false;
    }
}
