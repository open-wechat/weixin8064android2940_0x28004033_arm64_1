package i44;

import android.view.View;
import com.tencent.mm.plugin.taskbar.ui.TaskBarView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c44.b f266834d;

    public p(c44.b bVar) {
        this.f266834d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((TaskBarView) this.f266834d).q1();
        ie0.a.h(this, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
