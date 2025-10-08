package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f327265d;

    /* renamed from: e */
    public final /* synthetic */ String f327266e;

    public r(u uVar, String str) {
        this.f327265d = uVar;
        this.f327266e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseContactAdapter$selectedListAdapter$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327265d.toggleSelected(this.f327266e);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseContactAdapter$selectedListAdapter$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
