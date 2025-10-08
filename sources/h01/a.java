package h01;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.test.MMAccountTestComponentUI;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMAccountTestComponentUI f257218d;

    public a(MMAccountTestComponentUI mMAccountTestComponentUI) {
        this.f257218d = mMAccountTestComponentUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f257218d.finish();
        return true;
    }
}
