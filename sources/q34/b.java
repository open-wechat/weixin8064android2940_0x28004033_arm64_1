package q34;

import android.view.MenuItem;
import com.tencent.mm.plugin.surface.test.TestUI;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f332879d;

    public b(TestUI testUI) {
        this.f332879d = testUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f332879d.finish();
        return true;
    }
}
