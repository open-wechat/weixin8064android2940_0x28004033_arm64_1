package cg1;

import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class k implements ag1.m {

    /* renamed from: d */
    public final /* synthetic */ BackupMoveChooseUI f23612d;

    public k(BackupMoveChooseUI backupMoveChooseUI) {
        this.f23612d = backupMoveChooseUI;
    }

    @Override // ag1.m
    public void d6(LinkedList linkedList, zf1.i iVar, int i16) {
        this.f23612d.f86990f.notifyDataSetChanged();
    }

    @Override // ag1.m
    public void k1(LinkedList linkedList) {
    }

    @Override // ag1.l
    public void l2(LinkedList linkedList) {
        if (linkedList == null) {
            return;
        }
        this.f23612d.runOnUiThread(new j(this, linkedList));
    }
}
