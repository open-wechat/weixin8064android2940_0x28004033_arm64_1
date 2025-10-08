package sh1;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(CreatePackageUI createPackageUI) {
        super(1);
        this.f356383d = createPackageUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        RoamBackupRecoverReport28098Struct it = (RoamBackupRecoverReport28098Struct) obj;
        kotlin.jvm.internal.o.g(it, "it");
        CreatePackageUI createPackageUI = this.f356383d;
        it.f57147i = createPackageUI.f87407r & 1;
        it.f57162x = createPackageUI.f87406q;
        return oh5.f0.f319900a;
    }
}
