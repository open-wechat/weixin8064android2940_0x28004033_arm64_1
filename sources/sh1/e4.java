package sh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class e4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f356208d;

    /* renamed from: e */
    public final /* synthetic */ k4 f356209e;

    public e4(b4 b4Var, k4 k4Var) {
        this.f356208d = b4Var;
        this.f356209e = k4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        k4 k4Var;
        a4 a4Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$PackageListAdapter$onCreateViewHolder$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f356208d.getAdapterPosition();
        if (adapterPosition != -1 && (a4Var = (k4Var = this.f356209e).f356290d) != null) {
            Object obj = k4Var.f356291e.get(adapterPosition);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) obj;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "onAutoBackupBtnClick, pkgId=" + gVar.f202440d, null);
            com.tencent.mm.plugin.backup.roambackup.z1.a(com.tencent.mm.plugin.backup.roambackup.z1.f87555a, com.tencent.mm.plugin.backup.roambackup.x1.G, gVar, null, null, null, null, 60, null);
            x3 x3Var = SelectPackageUI.f87446r;
            SelectPackageUI selectPackageUI = ((r4) a4Var).f356377a;
            selectPackageUI.getClass();
            nh1.w wVar = nh1.w.f311502a;
            int i16 = gVar.f202446m;
            ih1.c cVar = ih1.d.f270020i;
            com.tencent.wechat.aff.affroam.u uVar = gVar.f202443g;
            kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
            String strB = cVar.a(uVar).b();
            long j16 = gVar.f202440d;
            oh5.l lVar = new oh5.l(0L, 0L);
            if (gVar.f202445i.f202453d.size() >= 1) {
                com.tencent.wechat.aff.affroam.m mVar = (com.tencent.wechat.aff.affroam.m) gVar.f202445i.f202453d.get(0);
                if (mVar.f202496f.size() >= 1) {
                    com.tencent.wechat.aff.affroam.l lVar2 = (com.tencent.wechat.aff.affroam.l) mVar.f202496f.get(0);
                    lVar = new oh5.l(Long.valueOf(lVar2.f202489d), Long.valueOf(lVar2.f202490e));
                }
            }
            wVar.a(selectPackageUI, i16, strB, j16, ((Number) lVar.f319908e).longValue() > 0, new h5(gVar, selectPackageUI));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$PackageListAdapter$onCreateViewHolder$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
