package gg1;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;

/* loaded from: classes14.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246834d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(BackupMigratePCUI backupMigratePCUI) {
        super(0);
        this.f246834d = backupMigratePCUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        a aVar = BackupMigratePCUI.f87039p;
        BackupMigratePCUI backupMigratePCUI = this.f246834d;
        backupMigratePCUI.Y6(R.raw.icons_outlined_move_to_computer, 192, 80, 0);
        String strW = zf1.l.w(backupMigratePCUI.Q6().g());
        kotlin.jvm.internal.o.f(strW, "getLengthStr(...)");
        backupMigratePCUI.m7(R.string.aci, backupMigratePCUI.getString(R.string.a7b, strW));
        hl.d dVar = backupMigratePCUI.f87040f;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
        dVar.o().setVisibility(0);
        hl.d dVar2 = backupMigratePCUI.f87040f;
        if (dVar2 == null) {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
        dVar2.n().setEnabled(true);
        hl.d dVar3 = backupMigratePCUI.f87040f;
        if (dVar3 == null) {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
        dVar3.c().setEnabled(true);
        hl.d dVar4 = backupMigratePCUI.f87040f;
        if (dVar4 == null) {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
        dVar4.k().setVisibility(8);
        hl.d dVar5 = backupMigratePCUI.f87040f;
        if (dVar5 == null) {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
        dVar5.n().setOnClickListener(new d0(backupMigratePCUI));
        hl.d dVar6 = backupMigratePCUI.f87040f;
        if (dVar6 == null) {
            kotlin.jvm.internal.o.o("vb");
            throw null;
        }
        dVar6.c().setOnClickListener(new e0(backupMigratePCUI));
        hl.d dVar7 = backupMigratePCUI.f87040f;
        if (dVar7 != null) {
            dVar7.d().setVisibility(0);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("vb");
        throw null;
    }
}
