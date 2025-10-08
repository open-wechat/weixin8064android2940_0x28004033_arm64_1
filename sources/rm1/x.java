package rm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;

/* loaded from: classes4.dex */
public final class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347106d;

    public x(CardHomePageNewUI cardHomePageNewUI) {
        this.f347106d = cardHomePageNewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f347106d.finish();
        return false;
    }
}
