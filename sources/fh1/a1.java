package fh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoamLiteTaskDetailUI f229234d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.q0 f229235e;

    public a1(RoamLiteTaskDetailUI roamLiteTaskDetailUI, com.tencent.wechat.aff.affroam.q0 q0Var) {
        this.f229234d = roamLiteTaskDetailUI;
        this.f229235e = q0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateStatus$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WeakReference weakReference = RoamLiteTaskDetailUI.f87286p;
        m2.j("MM.Roam.RoamLiteTaskDetailUI", "Remove task and close activity. pkgId=" + this.f229234d.f87287e + ", state=" + this.f229235e, null);
        this.f229234d.M6();
        ((rd5.t0) rd5.t0.f344539d).j(new z0(this.f229234d), 150L);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI$updateStatus$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
