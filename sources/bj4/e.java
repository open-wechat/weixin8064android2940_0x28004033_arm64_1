package bj4;

import android.view.MenuItem;
import com.tencent.mm.plugin.webview.emojistore.ui.SosSimilarUI;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SosSimilarUI f16538d;

    public e(SosSimilarUI sosSimilarUI) {
        this.f16538d = sosSimilarUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f16538d.finish();
        return false;
    }
}
