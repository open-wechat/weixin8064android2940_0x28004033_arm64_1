package gg1;

import android.view.View;
import com.tencent.mm.plugin.backup.backuppcui.BackupMigratePCUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BackupMigratePCUI f246817d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f246818e;

    public b0(BackupMigratePCUI backupMigratePCUI, di5.a aVar) {
        this.f246817d = backupMigratePCUI;
        this.f246818e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$showKownBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = BackupMigratePCUI.f87039p;
        this.f246817d.N6(1);
        this.f246818e.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupMigratePCUI$showKownBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
