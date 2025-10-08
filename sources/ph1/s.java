package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f327271d;

    public s(t tVar) {
        this.f327271d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseContactAdapter$selectedListAdapter$1$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t tVar = this.f327271d;
        boolean z16 = !tVar.f327276f;
        tVar.f327276f = z16;
        di5.l lVar = tVar.f327224d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseContactAdapter$selectedListAdapter$1$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
