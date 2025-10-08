package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerMsgResendUI;

/* loaded from: classes.dex */
public final class b3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMsgResendUI f24765d;

    public b3(RepairerMsgResendUI repairerMsgResendUI) {
        this.f24765d = repairerMsgResendUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24765d.finish();
        return true;
    }
}
