package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerConversationDemoUI;

/* loaded from: classes.dex */
public final class h0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerConversationDemoUI f231374d;

    public h0(RepairerConversationDemoUI repairerConversationDemoUI) {
        this.f231374d = repairerConversationDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231374d.finish();
        return true;
    }
}
