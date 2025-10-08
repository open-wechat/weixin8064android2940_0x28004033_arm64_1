package qq4;

import android.view.View;
import android.view.animation.Animation;
import android.widget.EditText;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class e implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f339110a;

    public e(n nVar) {
        this.f339110a = nVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        n nVar = this.f339110a;
        ((EditText) nVar.f339129a.getTextEditView().findViewById(R.id.o4a)).setText("");
        View textEditView = nVar.f339129a.getTextEditView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(textEditView, arrayList.toArray(), "com/tencent/mm/presenter/DrawingPresenter$4", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textEditView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(textEditView, "com/tencent/mm/presenter/DrawingPresenter$4", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        this.f339110a.f339129a.getSelectedFeatureListener().c(false);
    }
}
