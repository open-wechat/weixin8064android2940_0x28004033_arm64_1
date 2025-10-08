package sh1;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class d4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b4 f356199d;

    /* renamed from: e */
    public final /* synthetic */ k4 f356200e;

    public d4(b4 b4Var, k4 k4Var) {
        this.f356199d = b4Var;
        this.f356200e = k4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$PackageListAdapter$onCreateViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f356199d.getAdapterPosition();
        int i16 = -1;
        if (adapterPosition != -1) {
            k4 k4Var = this.f356200e;
            if (k4Var.getItemCount() > 1) {
                if (k4Var.f356294h == ((com.tencent.wechat.aff.affroam.g) k4Var.f356291e.get(adapterPosition)).f202440d) {
                    k4Var.y(-1L);
                    k4Var.notifyItemChanged(adapterPosition);
                } else {
                    a4 a4Var = k4Var.f356290d;
                    if (a4Var != null) {
                        ((r4) a4Var).a(adapterPosition);
                    }
                    long j16 = k4Var.f356294h;
                    k4Var.y(((com.tencent.wechat.aff.affroam.g) k4Var.f356291e.get(adapterPosition)).f202440d);
                    k4Var.notifyItemChanged(adapterPosition);
                    if (j16 >= 0) {
                        Iterator it = k4Var.f356291e.iterator();
                        int i17 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((com.tencent.wechat.aff.affroam.g) it.next()).f202440d == j16) {
                                i16 = i17;
                                break;
                            }
                            i17++;
                        }
                    }
                    if (i16 >= 0) {
                        k4Var.notifyItemChanged(i16);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/SelectPackageUI$PackageListAdapter$onCreateViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
