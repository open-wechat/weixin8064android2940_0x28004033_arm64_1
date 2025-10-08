package wd2;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class o implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f390985d;

    public o(MMActivity mMActivity) {
        this.f390985d = mMActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f390985d.finish();
        return true;
    }
}
