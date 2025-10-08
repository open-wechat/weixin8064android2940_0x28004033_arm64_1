package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;

/* loaded from: classes7.dex */
public final class l implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ BackupRangeManagerUI f356296a;

    public l(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356296a = backupRangeManagerUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0045  */
    @Override // y45.u1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onStatusChange(boolean r9) {
        /*
            r8 = this;
            r0 = 0
            java.lang.String r2 = "rangeInfo"
            java.lang.String r3 = "timeSubMenu"
            com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI r4 = r8.f356296a
            r5 = 0
            if (r9 == 0) goto L45
            android.widget.LinearLayout r6 = r4.f87375p
            if (r6 == 0) goto L41
            int r6 = r6.getVisibility()
            if (r6 == 0) goto L45
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r9 = r4.f87369g
            if (r9 == 0) goto L3d
            long r6 = r9.f87306g
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 > 0) goto L30
            if (r9 == 0) goto L2c
            java.util.Calendar r0 = com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI.f87366u
            long r0 = r0.getTimeInMillis()
            r9.f87306g = r0
            goto L30
        L2c:
            kotlin.jvm.internal.o.o(r2)
            throw r5
        L30:
            android.widget.LinearLayout r9 = r4.f87375p
            if (r9 == 0) goto L39
            r0 = 0
            r9.setVisibility(r0)
            goto L72
        L39:
            kotlin.jvm.internal.o.o(r3)
            throw r5
        L3d:
            kotlin.jvm.internal.o.o(r2)
            throw r5
        L41:
            kotlin.jvm.internal.o.o(r3)
            throw r5
        L45:
            if (r9 != 0) goto L72
            android.widget.LinearLayout r9 = r4.f87375p
            if (r9 == 0) goto L6e
            int r9 = r9.getVisibility()
            r6 = 8
            if (r9 == r6) goto L72
            boolean r9 = r4.f87379t
            if (r9 != 0) goto L62
            com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo r9 = r4.f87369g
            if (r9 == 0) goto L5e
            r9.f87306g = r0
            goto L62
        L5e:
            kotlin.jvm.internal.o.o(r2)
            throw r5
        L62:
            android.widget.LinearLayout r9 = r4.f87375p
            if (r9 == 0) goto L6a
            r9.setVisibility(r6)
            goto L72
        L6a:
            kotlin.jvm.internal.o.o(r3)
            throw r5
        L6e:
            kotlin.jvm.internal.o.o(r3)
            throw r5
        L72:
            android.widget.LinearLayout r9 = r4.f87375p
            if (r9 == 0) goto L82
            sh1.k r0 = new sh1.k
            r0.<init>(r4)
            r9.post(r0)
            r4.M6()
            return
        L82:
            kotlin.jvm.internal.o.o(r3)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: sh1.l.onStatusChange(boolean):void");
    }
}
