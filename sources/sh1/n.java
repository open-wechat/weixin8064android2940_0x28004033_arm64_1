package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ BackupRangeManagerUI f356312d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(BackupRangeManagerUI backupRangeManagerUI) {
        super(1);
        this.f356312d = backupRangeManagerUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        BackupRangeManagerUI backupRangeManagerUI = this.f356312d;
        Intent intent = backupRangeManagerUI.getIntent();
        BackupRangeInfo backupRangeInfo = backupRangeManagerUI.f87369g;
        if (backupRangeInfo == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        intent.putExtra("convParcelRange", backupRangeInfo);
        backupRangeManagerUI.setResult(-1, backupRangeManagerUI.getIntent());
        com.tencent.mm.plugin.backup.roambackup.x1 x1Var = zBooleanValue ? com.tencent.mm.plugin.backup.roambackup.x1.f87518s : com.tencent.mm.plugin.backup.roambackup.x1.f87516r;
        com.tencent.mm.plugin.backup.roambackup.z1 z1Var = com.tencent.mm.plugin.backup.roambackup.z1.f87555a;
        BackupRangeInfo backupRangeInfo2 = backupRangeManagerUI.f87369g;
        if (backupRangeInfo2 == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        com.tencent.mm.plugin.backup.roambackup.z1.a(z1Var, x1Var, null, null, null, backupRangeInfo2, null, 46, null);
        backupRangeManagerUI.N6();
        return oh5.f0.f319900a;
    }
}
