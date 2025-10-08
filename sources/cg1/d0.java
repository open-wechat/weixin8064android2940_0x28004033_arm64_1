package cg1;

import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI;
import com.tencent.mm.sdk.platformtools.m2;
import g70.f;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f23574d;

    public d0(y0 y0Var) {
        this.f23574d = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        y0 y0Var = this.f23574d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$TetherSettingsActivity"));
            BackupMoveRecoverUI backupMoveRecoverUI = y0Var.f23641d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(backupMoveRecoverUI, arrayList2.toArray(), "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$14", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            backupMoveRecoverUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(backupMoveRecoverUI, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$14", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception unused) {
            m2.e("MicroMsg.BackupMoveRecoverUI", "jump to Settings$TetherSettingsActivity failed", null);
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            AppCompatActivity context = y0Var.f23641d.getContext();
            ((f) jVar).getClass();
            pp4.u.g(context);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
