package gg1;

import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;

/* loaded from: classes7.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupMigratePCUI f246848d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BackupMigratePCUI backupMigratePCUI) {
        super(0);
        this.f246848d = backupMigratePCUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f246848d.V6();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(400L, 26L, 1L, false);
        return oh5.f0.f319900a;
    }
}
