package fh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoamLiteTaskDetailUI f229287d;

    /* renamed from: e */
    public final /* synthetic */ jh1.f0 f229288e;

    public p0(RoamLiteTaskDetailUI roamLiteTaskDetailUI, jh1.f0 f0Var) {
        this.f229287d = roamLiteTaskDetailUI;
        this.f229288e = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateErrorState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeakReference weakReference = RoamLiteTaskDetailUI.f87286p;
        m2.j("MM.Roam.RoamLiteTaskDetailUI", "restart task, pkgId=" + this.f229287d.f87287e, null);
        this.f229288e.start();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateErrorState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
