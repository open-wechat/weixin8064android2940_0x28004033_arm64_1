package fh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoamLiteTaskDetailUI f229304d;

    public u0(RoamLiteTaskDetailUI roamLiteTaskDetailUI) {
        this.f229304d = roamLiteTaskDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateStatus$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RoamLiteTaskDetailUI roamLiteTaskDetailUI = this.f229304d;
        com.tencent.wechat.aff.affroam.g gVar = roamLiteTaskDetailUI.f87288f;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        roamLiteTaskDetailUI.Q6(gVar, null);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateStatus$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
