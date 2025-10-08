package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;

/* loaded from: classes.dex */
public final class o implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f24905d;

    public o(RepairerBlockDetectUI repairerBlockDetectUI) {
        this.f24905d = repairerBlockDetectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24905d.finish();
        return false;
    }
}
