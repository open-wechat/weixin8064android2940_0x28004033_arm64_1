package fh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import jh1.i1;

/* loaded from: classes7.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoamLiteTaskDetailUI f229309d;

    public w0(RoamLiteTaskDetailUI roamLiteTaskDetailUI) {
        this.f229309d = roamLiteTaskDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateStatus$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeakReference weakReference = RoamLiteTaskDetailUI.f87286p;
        StringBuilder sb6 = new StringBuilder("stop task, pkgId=");
        RoamLiteTaskDetailUI roamLiteTaskDetailUI = this.f229309d;
        sb6.append(roamLiteTaskDetailUI.f87287e);
        m2.j("MM.Roam.RoamLiteTaskDetailUI", sb6.toString(), null);
        i1.f279987a.i(roamLiteTaskDetailUI.f87287e);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateStatus$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
