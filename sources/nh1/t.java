package nh1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f311494d;

    public t(u uVar) {
        this.f311494d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showConnectionSwitchBottomDialog$2$1$getView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f311494d.d();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showConnectionSwitchBottomDialog$2$1$getView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
