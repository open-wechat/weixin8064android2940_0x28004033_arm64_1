package ph1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.backup.roambackup.a f327233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327234e;

    public l0(com.tencent.mm.plugin.backup.roambackup.a aVar, com.tencent.wechat.aff.affroam.g gVar) {
        this.f327233d = aVar;
        this.f327234e = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onExtState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("[onExtState] remove extState=");
        sb6.append(this.f327233d);
        sb6.append(", pkgId=");
        com.tencent.wechat.aff.affroam.g gVar = this.f327234e;
        sb6.append(gVar.f202440d);
        m2.j("MicroMsg.BaseTaskStatusView", sb6.toString(), null);
        com.tencent.mm.plugin.backup.roambackup.b.f87146a.b(gVar.f202440d);
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.q(gVar.f202440d);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onExtState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
