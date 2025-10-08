package cg1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f23607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f23608e;

    public j(k kVar, LinkedList linkedList) {
        this.f23608e = kVar;
        this.f23607d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f23607d.size();
        k kVar = this.f23608e;
        if (size != 0) {
            kVar.f23612d.f86992h.setClickable(true);
            BackupMoveChooseUI backupMoveChooseUI = kVar.f23612d;
            backupMoveChooseUI.f86992h.setTextColor(backupMoveChooseUI.getResources().getColor(R.color.f36141vs));
            kVar.f23612d.f86994m.setVisibility(8);
            kVar.f23612d.f86990f.notifyDataSetChanged();
            return;
        }
        kVar.f23612d.f86994m.setVisibility(8);
        kVar.f23612d.f86993i.setVisibility(0);
        BackupMoveChooseUI backupMoveChooseUI2 = kVar.f23612d;
        int i16 = backupMoveChooseUI2.f87003v;
        if (i16 == 0) {
            backupMoveChooseUI2.f86993i.setText(R.string.a7s);
        } else {
            if (i16 != 1) {
                return;
            }
            backupMoveChooseUI2.f86993i.setText(R.string.abz);
        }
    }
}
