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
public final class j5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f292101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanFilterDialog f292102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Animation f292103f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Animation f292104g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeImageView f292105h;

    public j5(View view, CleanFilterDialog cleanFilterDialog, Animation animation, Animation animation2, WeImageView weImageView) {
        this.f292101d = view;
        this.f292102e = cleanFilterDialog;
        this.f292103f = animation;
        this.f292104g = animation2;
        this.f292105h = weImageView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f292101d;
        boolean z16 = view2.getVisibility() == 0;
        CleanFilterDialog cleanFilterDialog = this.f292102e;
        View view3 = cleanFilterDialog.f90366f;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("background");
            throw null;
        }
        view3.callOnClick();
        if (!z16) {
            View view4 = cleanFilterDialog.f90366f;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("background");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = this.f292101d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$4", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = cleanFilterDialog.f90367g;
            if (textView == null) {
                kotlin.jvm.internal.o.o("sortText");
                throw null;
            }
            CleanFilterDialog.a(cleanFilterDialog, textView, true);
            View view6 = cleanFilterDialog.f90366f;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("background");
                throw null;
            }
            view6.startAnimation(this.f292103f);
            view2.startAnimation(this.f292104g);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = this.f292105h.animate();
            viewPropertyAnimatorAnimate.cancel();
            viewPropertyAnimatorAnimate.rotation(180.0f);
            viewPropertyAnimatorAnimate.setDuration(200L);
            viewPropertyAnimatorAnimate.start();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanFilterDialog$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
