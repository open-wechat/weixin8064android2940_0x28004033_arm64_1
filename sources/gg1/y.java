package gg1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class y implements o4 {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246873d;

    /* renamed from: e */
    public final /* synthetic */ int f246874e;

    public y(BackupMigratePCUI backupMigratePCUI, int i16) {
        this.f246873d = backupMigratePCUI;
        this.f246874e = i16;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        BackupMigratePCUI backupMigratePCUI = this.f246873d;
        g4Var.d(1, backupMigratePCUI.getResources().getColor(R.color.a31), backupMigratePCUI.getString(this.f246874e));
    }
}
