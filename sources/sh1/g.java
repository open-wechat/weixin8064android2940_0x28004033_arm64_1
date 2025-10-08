package sh1;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.BackupRangeManagerUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupRangeManagerUI f356229d;

    public g(BackupRangeManagerUI backupRangeManagerUI) {
        this.f356229d = backupRangeManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupRangeManagerUI backupRangeManagerUI = this.f356229d;
        BackupRangeInfo backupRangeInfo = backupRangeManagerUI.f87369g;
        if (backupRangeInfo == null) {
            kotlin.jvm.internal.o.o("rangeInfo");
            throw null;
        }
        backupRangeInfo.f87303d = ih1.b.f270016e;
        LinearLayout linearLayout = backupRangeManagerUI.f87374o;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("specificConvSubMenu");
            throw null;
        }
        if (linearLayout.getVisibility() == 8) {
            LinearLayout linearLayout2 = backupRangeManagerUI.f87374o;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("specificConvSubMenu");
                throw null;
            }
            linearLayout2.setVisibility(0);
            WeImageView weImageView = backupRangeManagerUI.f87373n;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("specificIndicatorIv");
                throw null;
            }
            weImageView.setImageResource(R.raw.arrow_up);
        } else {
            LinearLayout linearLayout3 = backupRangeManagerUI.f87374o;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.o.o("specificConvSubMenu");
                throw null;
            }
            linearLayout3.setVisibility(8);
            WeImageView weImageView2 = backupRangeManagerUI.f87373n;
            if (weImageView2 == null) {
                kotlin.jvm.internal.o.o("specificIndicatorIv");
                throw null;
            }
            weImageView2.setImageResource(R.raw.arrow_down);
        }
        backupRangeManagerUI.O6();
        backupRangeManagerUI.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/BackupRangeManagerUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
