package s65;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.animation.Animation;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class b6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f6 f352366d;

    public b6(f6 f6Var) {
        this.f352366d = f6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/VideoCoverDrawingView$getTextEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f6 f6Var = this.f352366d;
        Animation animation = f6Var.getTextEditView().getAnimation();
        if (animation != null && animation.hasStarted() && !f6Var.getTextEditView().getAnimation().hasEnded()) {
            ie0.a.h(this, "com/tencent/mm/view/VideoCoverDrawingView$getTextEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        f6Var.getTextEditView().clearFocus();
        if (f6Var.getTextEditView().getVisibility() == 0) {
            Editable text = f6Var.f352472t.getText();
            String string = text != null ? text.toString() : null;
            qq4.q presenter = f6Var.getPresenter();
            int currentTextColor = f6Var.f352472t.getCurrentTextColor();
            if (f6Var.f352473u.getCurMode() == 3) {
                Object tag = f6Var.f352473u.getTag();
                kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) tag).intValue();
            } else {
                iIntValue = 0;
            }
            ((qq4.n) presenter).s(string, currentTextColor, iIntValue, "", f6Var.f352473u.getCurMode() == 2, f6Var.f352442x, false, false, ((qq4.n) f6Var.getPresenter()).f339130b.f383237f.width());
            if (f6Var.getContext() instanceof MMActivity) {
                if (!(string == null || string.length() == 0)) {
                    Context context = f6Var.getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                    ((MMActivity) context).hideVKB();
                }
            }
        } else {
            vj.m6 m6Var = ((qq4.n) f6Var.getPresenter()).f339133e;
            if (m6Var != null) {
                m6Var.onFinish();
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/VideoCoverDrawingView$getTextEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
