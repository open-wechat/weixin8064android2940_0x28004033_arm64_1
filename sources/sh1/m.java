package sh1;

import android.view.MenuItem;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;

/* loaded from: classes7.dex */
public final class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupRangeManagerUI f356305d;

    public m(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356305d = backupRangeManagerUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x002b  */
    @Override // android.view.MenuItem.OnMenuItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onMenuItemClick(android.view.MenuItem r7) {
        /*
            r6 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.o.g(r7, r0)
            com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI r7 = r6.f356305d
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r0 = r7.f87369g
            r1 = 0
            java.lang.String r2 = "rangeInfo"
            if (r0 == 0) goto L70
            java.util.List r0 = r0.f87305f
            boolean r0 = r0.isEmpty()
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L2b
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r0 = r7.f87369g
            if (r0 == 0) goto L27
            java.util.List r0 = r0.f87304e
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2b
            r0 = r3
            goto L2c
        L27:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        L2b:
            r0 = r4
        L2c:
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r5 = r7.f87369g
            if (r5 == 0) goto L6c
            ih1.b r2 = r5.f87303d
            ih1.b r5 = ih1.b.f270016e
            if (r2 != r5) goto L38
            if (r0 != 0) goto L39
        L38:
            r4 = r3
        L39:
            if (r4 != 0) goto L5e
            com.tencent.mm.ui.widget.dialog.r1 r0 = new com.tencent.mm.ui.widget.dialog.r1
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0.<init>(r2)
            r2 = 2131774425(0x7f104bd9, float:1.9180265E38)
            java.lang.String r2 = r7.getString(r2)
            r0.g(r2)
            r2 = 2131756993(0x7f1007c1, float:1.914491E38)
            java.lang.String r2 = r7.getString(r2)
            r0.n(r2)
            sh1.a r2 = sh1.a.f356158a
            r0.l(r2)
            r0.o()
        L5e:
            if (r4 == 0) goto L64
            com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI.K6(r7)
            goto L6b
        L64:
            java.lang.String r7 = "MicroMsg.BackupRangeManagerUI"
            java.lang.String r0 = "Not valid to save."
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r1)
        L6b:
            return r3
        L6c:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        L70:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sh1.m.onMenuItemClick(android.view.MenuItem):boolean");
    }
}
