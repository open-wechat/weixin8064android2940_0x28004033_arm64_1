package sh1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class o implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a */
    public final /* synthetic */ boolean f356327a;

    /* renamed from: b */
    public final /* synthetic */ BackupRangeManagerUI f356328b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f356329c;

    public o(boolean z16, BackupRangeManagerUI backupRangeManagerUI, di5.l lVar) {
        this.f356327a = z16;
        this.f356328b = backupRangeManagerUI;
        this.f356329c = lVar;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public final void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            boolean z17 = this.f356327a;
            BackupRangeManagerUI backupRangeManagerUI = this.f356328b;
            if (i16 != 1 || z17) {
                Calendar calendar = Calendar.getInstance();
                calendar.set(i16, i17 - 1, i18);
                this.f356329c.invoke(calendar);
                if (z17) {
                    backupRangeManagerUI.f87379t = true;
                    BackupRangeInfo backupRangeInfo = backupRangeManagerUI.f87369g;
                    if (backupRangeInfo == null) {
                        kotlin.jvm.internal.o.o("rangeInfo");
                        throw null;
                    }
                    backupRangeInfo.f87306g = calendar.getTimeInMillis();
                    TextView textView = backupRangeManagerUI.f87377r;
                    if (textView == null) {
                        kotlin.jvm.internal.o.o("startTimeTv");
                        throw null;
                    }
                    textView.setText(backupRangeManagerUI.getString(R.string.a7h, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))));
                } else {
                    BackupRangeInfo backupRangeInfo2 = backupRangeManagerUI.f87369g;
                    if (backupRangeInfo2 == null) {
                        kotlin.jvm.internal.o.o("rangeInfo");
                        throw null;
                    }
                    backupRangeInfo2.f87307h = calendar.getTimeInMillis();
                    TextView textView2 = backupRangeManagerUI.f87378s;
                    if (textView2 == null) {
                        kotlin.jvm.internal.o.o("endTimeTv");
                        throw null;
                    }
                    textView2.setText(backupRangeManagerUI.getString(R.string.a7h, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))));
                }
            } else {
                BackupRangeInfo backupRangeInfo3 = backupRangeManagerUI.f87369g;
                if (backupRangeInfo3 == null) {
                    kotlin.jvm.internal.o.o("rangeInfo");
                    throw null;
                }
                backupRangeInfo3.f87307h = 0L;
                TextView textView3 = backupRangeManagerUI.f87378s;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("endTimeTv");
                    throw null;
                }
                textView3.setText(R.string.mz_);
            }
            Calendar calendar2 = BackupRangeManagerUI.f87366u;
            backupRangeManagerUI.M6();
        }
    }
}
