package gg1;

import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupMigratePCUI f246841d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BackupMigratePCUI backupMigratePCUI) {
        super(0);
        this.f246841d = backupMigratePCUI;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar = BackupMigratePCUI.f87039p;
        BackupMigratePCUI backupMigratePCUI = this.f246841d;
        if (backupMigratePCUI.R6().f228978g == 101) {
            backupMigratePCUI.i7();
        } else {
            backupMigratePCUI.h7();
        }
        return oh5.f0.f319900a;
    }
}
