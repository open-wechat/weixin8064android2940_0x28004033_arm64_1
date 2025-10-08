package ph1;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.backup.roambackup.ui.component.TaskStatusCardView;
import java.util.ArrayList;
import sh1.b4;

/* loaded from: classes7.dex */
public final class o1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskStatusCardView f327254d;

    public o1(TaskStatusCardView taskStatusCardView) {
        this.f327254d = taskStatusCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b4 b4Var;
        FrameLayout frameLayout;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/TaskStatusCardView$setOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TaskStatusCardView taskStatusCardView = this.f327254d;
        if (!taskStatusCardView.f87343z && (b4Var = taskStatusCardView.f87340w) != null && (frameLayout = b4Var.f356173d) != null) {
            frameLayout.callOnClick();
        }
        View.OnClickListener onClickListener = taskStatusCardView.f87339v;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/TaskStatusCardView$setOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
