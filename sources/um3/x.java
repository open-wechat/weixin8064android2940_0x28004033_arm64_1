package um3;

import android.view.MenuItem;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;

/* loaded from: classes8.dex */
public final class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374387d;

    public x(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374387d = rtosWatchLoginUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = RtosWatchLoginUI.f149253J;
        this.f374387d.M6();
        return true;
    }
}
