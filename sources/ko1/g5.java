package ko1;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Animation;
import android.widget.TextView;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanFilterDialog;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class g5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f292017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanFilterDialog f292018e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeImageView f292019f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f292020g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Animation f292021h;

    public g5(View view, CleanFilterDialog cleanFilterDialog, WeImageView weImageView, View view2, Animation animation) {
        this.f292017d = view;
        this.f292018e = cleanFilterDialog;
        this.f292019f = weImageView;
        this.f292020g = view2;
        this.f292021h = animation;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        TextView textView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View filterPanel = this.f292017d;
        int visibility = filterPanel.getVisibility();
        CleanFilterDialog cleanFilterDialog = this.f292018e;
        if (visibility == 0) {
            kotlin.jvm.internal.o.f(filterPanel, "$sortPanel");
            textView = cleanFilterDialog.f90367g;
            if (textView == null) {
                kotlin.jvm.internal.o.o("sortText");
                throw null;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.f292019f.animate();
            viewPropertyAnimatorAnimate.cancel();
            viewPropertyAnimatorAnimate.rotation(0.0f);
            viewPropertyAnimatorAnimate.setDuration(200L);
            viewPropertyAnimatorAnimate.start();
        } else {
            filterPanel = this.f292020g;
            if (filterPanel.getVisibility() != 0) {
                ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            kotlin.jvm.internal.o.f(filterPanel, "$filterPanel");
            textView = cleanFilterDialog.f90368h;
            if (textView == null) {
                kotlin.jvm.internal.o.o("filterText");
                throw null;
            }
            if (cleanFilterDialog.f90371n) {
                e5 onFilterChangeListener = cleanFilterDialog.getOnFilterChangeListener();
                if (onFilterChangeListener != null) {
                    ((k2$$q) onFilterChangeListener).a(cleanFilterDialog.f90372o, cleanFilterDialog.f90373p);
                }
                cleanFilterDialog.f90371n = false;
            }
        }
        f5 f5Var = new f5(filterPanel);
        Animation animation = this.f292021h;
        animation.setAnimationListener(f5Var);
        filterPanel.startAnimation(animation);
        CleanFilterDialog.a(cleanFilterDialog, textView, false);
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
