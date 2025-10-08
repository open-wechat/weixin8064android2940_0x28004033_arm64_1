package gg1;

import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246825d;

    /* renamed from: e */
    public final /* synthetic */ long f246826e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f246827f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BackupMigratePCUI backupMigratePCUI, long j16, di5.a aVar) {
        super(0);
        this.f246825d = backupMigratePCUI;
        this.f246826e = j16;
        this.f246827f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        BackupMigratePCUI backupMigratePCUI = this.f246825d;
        Boolean boolValueOf = Boolean.valueOf(backupMigratePCUI.f87042h);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.BackupMigratePCUI", "isInitData:%b, initChooseConv scan done time:%d", boolValueOf, Long.valueOf(System.currentTimeMillis() - this.f246826e));
        boolean z17 = backupMigratePCUI.f87042h;
        di5.a aVar = this.f246827f;
        if (z17) {
            aVar.invoke();
        } else {
            backupMigratePCUI.f87042h = true;
            backupMigratePCUI.Q6().f();
            backupMigratePCUI.Q6().d(true);
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
