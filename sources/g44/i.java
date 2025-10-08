package g44;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f236066d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f236067e;

    public i(j jVar, b bVar) {
        this.f236066d = jVar;
        this.f236067e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherViewBaseHelper$onBindViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((e) this.f236066d.f236068a).d(this.f236067e.getAdapterPosition());
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/section/other/TaskBarSectionOtherViewBaseHelper$onBindViewHolder$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
