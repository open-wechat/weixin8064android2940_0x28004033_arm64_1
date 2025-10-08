package qh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.device.AddNewDeviceListUI;

/* loaded from: classes7.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddNewDeviceListUI f336982d;

    public a(AddNewDeviceListUI addNewDeviceListUI) {
        this.f336982d = addNewDeviceListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f336982d.onBackPressed();
        return true;
    }
}
