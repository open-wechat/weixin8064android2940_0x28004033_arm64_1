package qh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;

/* loaded from: classes3.dex */
public final class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewPcDeviceUI f336987d;

    public f(NewPcDeviceUI newPcDeviceUI) {
        this.f336987d = newPcDeviceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f336987d.finish();
        return true;
    }
}
