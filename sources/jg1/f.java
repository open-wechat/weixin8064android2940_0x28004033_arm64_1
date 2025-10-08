package jg1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupui.BackupChooseBackupModeUI;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tt.x;

/* loaded from: classes7.dex */
public class f implements com.tencent.mm.plugin.setting.ui.setting.b {

    /* renamed from: a, reason: collision with root package name */
    public LinearLayout f279799a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f279800b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f279801c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupChooseBackupModeUI f279802d;

    public f(BackupChooseBackupModeUI backupChooseBackupModeUI) {
        this.f279802d = backupChooseBackupModeUI;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.b
    public void a(Drawable drawable) {
        c();
        if (drawable == null) {
            this.f279799a.setVisibility(8);
            this.f279801c.setVisibility(8);
        } else {
            this.f279799a.setVisibility(0);
            this.f279801c.setVisibility(0);
            this.f279801c.setImageDrawable(drawable);
        }
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.b
    public void b(String str, Integer num) {
        c();
        this.f279800b.setText(str);
        if (str != null && !str.isEmpty()) {
            this.f279799a.setVisibility(0);
        }
        if (num != null) {
            this.f279800b.setTextColor(num.intValue());
        }
    }

    public final void c() {
        if (this.f279799a != null) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.f279802d.findViewById(R.id.rcx);
        this.f279799a = linearLayout;
        this.f279800b = (TextView) linearLayout.findViewById(R.id.f43811sa0);
        this.f279801c = (ImageView) this.f279799a.findViewById(R.id.qc9);
        this.f279799a.setOnClickListener(new View.OnClickListener() { // from class: jg1.f$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f fVar = this.f279803d;
                fVar.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", fVar, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", fVar, array2);
                m2.j("MicroMsg.BackupChooseBackupModeUI", "BackupChooseBackupModeUI onViewClick", null);
                if (((o1) ((x) n0.c(x.class))).ya()) {
                    h hVar = new h(fVar);
                    ((o1) ((x) n0.c(x.class))).Ca(fVar.f279802d, hVar);
                }
                ie0.a.h(fVar, "com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                ie0.a.h(fVar, "com/tencent/mm/plugin/backup/backupui/BackupChooseBackupModeUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }
}
