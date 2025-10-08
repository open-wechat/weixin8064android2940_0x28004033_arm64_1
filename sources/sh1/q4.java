package sh1;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;

/* loaded from: classes7.dex */
public final class q4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356367d;

    public q4(SelectPackageUI selectPackageUI) {
        this.f356367d = selectPackageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.E, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 7L;
        roamBackupRecoverReport28098Struct.f57143e = 2L;
        roamBackupRecoverReport28098Struct.k();
        SelectPackageUI selectPackageUI = this.f356367d;
        selectPackageUI.startActivityForResult(new Intent(selectPackageUI.getContext(), (Class<?>) CreatePackageUI.class), 122);
        return true;
    }
}
