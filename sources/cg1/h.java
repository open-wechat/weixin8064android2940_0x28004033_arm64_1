package cg1;

import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import com.tencent.mm.ui.widget.dialog.k2;

/* loaded from: classes13.dex */
public class h extends k2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String[] f23599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BackupMoveChooseUI f23600f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(BackupMoveChooseUI backupMoveChooseUI, String[] strArr, int i16, String[] strArr2) {
        super(strArr, i16);
        this.f23600f = backupMoveChooseUI;
        this.f23599e = strArr2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public CharSequence b(int i16) {
        if (i16 == 1) {
            return this.f23599e[1];
        }
        return null;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m2
    public boolean d(int i16) {
        if (i16 == 0) {
            BackupMoveChooseUI backupMoveChooseUI = this.f23600f;
            backupMoveChooseUI.X6(backupMoveChooseUI.f87003v, backupMoveChooseUI.f87005x, backupMoveChooseUI.f87006y, 0);
        } else if (i16 == 1) {
            BackupMoveChooseUI backupMoveChooseUI2 = this.f23600f;
            backupMoveChooseUI2.X6(backupMoveChooseUI2.f87003v, backupMoveChooseUI2.f87005x, backupMoveChooseUI2.f87006y, 1);
        }
        BackupMoveChooseUI backupMoveChooseUI3 = this.f23600f;
        c cVar = backupMoveChooseUI3.f86990f;
        int i17 = backupMoveChooseUI3.f87004w;
        if (i17 != cVar.f23568g) {
            cVar.f23568g = i17;
            cVar.notifyDataSetChanged();
        }
        long jR6 = backupMoveChooseUI3.R6(backupMoveChooseUI3.f86990f.f23566e);
        if (backupMoveChooseUI3.G && jR6 > 0) {
            backupMoveChooseUI3.f87000s.setVisibility(0);
            backupMoveChooseUI3.Y6(jR6);
        } else if (jR6 == 0) {
            backupMoveChooseUI3.f87000s.setVisibility(8);
        }
        super.d(i16);
        return true;
    }
}
