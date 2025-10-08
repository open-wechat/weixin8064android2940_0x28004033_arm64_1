package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f327248d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f327249e;

    public o(a1 a1Var, u uVar) {
        this.f327248d = a1Var;
        this.f327249e = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseContactAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f327248d.getAdapterPosition();
        if (adapterPosition != -1) {
            u uVar = this.f327249e;
            uVar.w(adapterPosition);
            uVar.notifyItemChanged(adapterPosition);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseContactAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
