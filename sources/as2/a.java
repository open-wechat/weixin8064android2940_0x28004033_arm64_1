package as2;

import android.view.MenuItem;
import com.tencent.mm.plugin.forcenotify.ui.BaseForceNotifyShowUI;

/* loaded from: classes7.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseForceNotifyShowUI f8911d;

    public a(BaseForceNotifyShowUI baseForceNotifyShowUI) {
        this.f8911d = baseForceNotifyShowUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f8911d.onBackPressed();
        return true;
    }
}
