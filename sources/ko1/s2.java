package ko1;

import android.view.MenuItem;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingChooseConvUI;

/* loaded from: classes3.dex */
public final class s2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanChattingChooseConvUI f292443d;

    public s2(CleanChattingChooseConvUI cleanChattingChooseConvUI) {
        this.f292443d = cleanChattingChooseConvUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f292443d.finish();
        return true;
    }
}
