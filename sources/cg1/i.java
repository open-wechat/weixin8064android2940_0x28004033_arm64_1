package cg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes13.dex */
public class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackupMoveChooseUI f23603d;

    public i(BackupMoveChooseUI backupMoveChooseUI) {
        this.f23603d = backupMoveChooseUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BackupMoveChooseUI backupMoveChooseUI = this.f23603d;
        if (backupMoveChooseUI.S6().f345615f) {
            c cVar = backupMoveChooseUI.f86990f;
            HashSet hashSet = cVar.f23566e;
            if (hashSet.size() == cVar.getCount()) {
                hashSet.clear();
            } else {
                for (int i16 = 0; i16 < cVar.getCount(); i16++) {
                    hashSet.add(Integer.valueOf(i16));
                }
            }
            cVar.notifyDataSetChanged();
            cVar.f23565d.U6(hashSet);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
