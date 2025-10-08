package sh1;

import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f356391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356392e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(kotlin.jvm.internal.h0 h0Var, CreatePackageUI createPackageUI) {
        super(0);
        this.f356391d = h0Var;
        this.f356392e = createPackageUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.backup.roambackup.z1 z1Var = com.tencent.mm.plugin.backup.roambackup.z1.f87555a;
        com.tencent.mm.plugin.backup.roambackup.x1 x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87511p;
        ih1.d dVar = (ih1.d) this.f356391d.f292782d;
        CreatePackageUI createPackageUI = this.f356392e;
        BackupRangeInfo backupRangeInfo = createPackageUI.f87408s;
        if (backupRangeInfo != null) {
            com.tencent.mm.plugin.backup.roambackup.z1.a(z1Var, x1Var, null, null, dVar, backupRangeInfo, new s1(createPackageUI), 6, null);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("rangeInfo");
        throw null;
    }
}
