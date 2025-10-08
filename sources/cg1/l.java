package cg1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import java.util.HashSet;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f23615d;

    public l(m mVar) {
        this.f23615d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        BackupMoveChooseUI backupMoveChooseUI = this.f23615d.f23617a;
        c cVar = backupMoveChooseUI.f86990f;
        HashSet hashSet = cVar.f23566e;
        hashSet.clear();
        cVar.f23565d.U6(hashSet);
        backupMoveChooseUI.S6().b();
        if (backupMoveChooseUI.S6().b().size() == 0) {
            int i16 = backupMoveChooseUI.f87003v;
            if (i16 == 0) {
                backupMoveChooseUI.f86993i.setText(R.string.a7s);
            } else if (i16 == 1) {
                backupMoveChooseUI.f86993i.setText(R.string.abz);
            }
            backupMoveChooseUI.f86993i.setVisibility(0);
        } else {
            backupMoveChooseUI.f86993i.setVisibility(4);
        }
        backupMoveChooseUI.f86994m.setVisibility(4);
        backupMoveChooseUI.f86991g.setVisibility(0);
        cVar.notifyDataSetChanged();
    }
}
