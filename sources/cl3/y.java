package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerChatroomDebugUI;

/* loaded from: classes.dex */
public final class y implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerChatroomDebugUI f25012d;

    public y(RepairerChatroomDebugUI repairerChatroomDebugUI) {
        this.f25012d = repairerChatroomDebugUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f25012d.finish();
        return true;
    }
}
