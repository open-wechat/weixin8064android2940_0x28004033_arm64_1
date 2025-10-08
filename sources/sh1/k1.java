package sh1;

import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356281d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(CreatePackageUI createPackageUI) {
        super(1);
        this.f356281d = createPackageUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        CreatePackageUI createPackageUI = this.f356281d;
        createPackageUI.f87407r = iIntValue;
        if ((iIntValue & 1) == 1) {
            BackupRangeInfo backupRangeInfo = createPackageUI.f87408s;
            if (backupRangeInfo == null) {
                kotlin.jvm.internal.o.o("rangeInfo");
                throw null;
            }
            backupRangeInfo.f87307h = 0L;
            createPackageUI.O6();
        }
        createPackageUI.N6();
        return oh5.f0.f319900a;
    }
}
