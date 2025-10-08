package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f327255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f327256e;

    public p(a1 a1Var, u uVar) {
        this.f327255d = a1Var;
        this.f327256e = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        u uVar;
        di5.l onMoreIconClicked;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseContactAdapter$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int adapterPosition = this.f327255d.getAdapterPosition();
        if (adapterPosition != -1 && (onMoreIconClicked = (uVar = this.f327256e).getOnMoreIconClicked()) != null) {
            onMoreIconClicked.invoke(((m) uVar.convList.get(adapterPosition)).f327236a);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseContactAdapter$onCreateViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
