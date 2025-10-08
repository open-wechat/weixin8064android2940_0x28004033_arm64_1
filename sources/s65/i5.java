package s65;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class i5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f352514d;

    public i5(q5 q5Var) {
        this.f352514d = q5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/StickerDrawingView$getTextEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q5 q5Var = this.f352514d;
        Animation animation = q5Var.getTextEditView().getAnimation();
        if (animation == null || !animation.hasStarted() || q5Var.getTextEditView().getAnimation().hasEnded()) {
            Editable text = q5Var.f352472t.getText();
            String string = text != null ? text.toString() : null;
            if (x8.K0(string)) {
                q5Var.f();
            } else {
                q5Var.getTextEditView().clearFocus();
                q5Var.j();
                StringBuilder sb6 = new StringBuilder("textEditView: finish click, visible=");
                boolean z16 = true;
                sb6.append(q5Var.getTextEditView().getVisibility() == 0);
                com.tencent.mm.sdk.platformtools.m2.j(q5Var.f352602x, sb6.toString(), null);
                if (q5Var.getTextEditView().getVisibility() == 0) {
                    ((qq4.n) q5Var.getPresenter()).s(string, q5Var.f352472t.getCurrentTextColor(), q5Var.f352473u.getCurMode() == 3 ? q5Var.f352472t.getTextBgColor() : 0, "", q5Var.f352473u.getCurMode() == 2, q5Var.f352603y, false, true, Integer.MAX_VALUE);
                    if (q5Var.getContext() instanceof MMActivity) {
                        if (string != null && string.length() != 0) {
                            z16 = false;
                        }
                        if (!z16) {
                            Context context = q5Var.getContext();
                            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                            ((MMActivity) context).hideVKB();
                        }
                    }
                } else {
                    vj.m6 m6Var = ((qq4.n) q5Var.getPresenter()).f339133e;
                    if (m6Var != null) {
                        m6Var.onFinish();
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/StickerDrawingView$getTextEditView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
