package ko1;

import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingChooseUI;

/* loaded from: classes.dex */
public final class t2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanChattingChooseUI f292459d;

    public t2(CleanChattingChooseUI cleanChattingChooseUI) {
        this.f292459d = cleanChattingChooseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f292459d.finish();
        return false;
    }
}
