package cg1;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f23582d;

    public e0(y0 y0Var) {
        this.f23582d = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bg1.d.i().j().c(11789, 7);
        Intent intent = new Intent();
        intent.putExtra("BaseScanUI_select_scan_mode", 1);
        intent.putExtra("key_scan_report_enter_scene", 21);
        intent.setFlags(268435456);
        oq4.l.j(this.f23582d.f23641d.getContext(), "scanner", ".ui.BaseScanUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
