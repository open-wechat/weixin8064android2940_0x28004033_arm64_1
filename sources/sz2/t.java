package sz2;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.c4;
import tw4.f3;

/* loaded from: classes3.dex */
public final class t extends UIComponent implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public z3 f359972d;

    /* renamed from: e, reason: collision with root package name */
    public final int f359973e;

    /* renamed from: f, reason: collision with root package name */
    public f3 f359974f;

    /* renamed from: g, reason: collision with root package name */
    public c4 f359975g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359973e = 200;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        ObjectAnimator objectAnimatorOfFloat;
        View view;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateNewLabelUIC", "onKeyboardHeightChanged, height: " + i16, null);
        if (eo.h.c(30)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateNewLabelUIC", "onKeyboardHeightChanged: return", null);
            return;
        }
        f3 f3Var = this.f359974f;
        Object parent = (f3Var == null || (view = f3Var.f198538g) == null) ? null : view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return;
        }
        if (i16 > 0) {
            if (!(view2.getTranslationY() == 0.0f)) {
                view2.setTranslationY(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", 0.0f, -i16);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", view2.getTranslationY(), 0.0f);
        }
        if (objectAnimatorOfFloat != null) {
            if (objectAnimatorOfFloat.isRunning()) {
                objectAnimatorOfFloat.cancel();
            }
            f3 f3Var2 = this.f359974f;
            if (f3Var2 != null) {
                kotlin.jvm.internal.o.d(f3Var2);
                if (f3Var2.f198538g != null) {
                    f3 f3Var3 = this.f359974f;
                    kotlin.jvm.internal.o.d(f3Var3);
                    if (f3Var3.f198538g.getParent() != null) {
                        objectAnimatorOfFloat.setDuration(this.f359973e);
                        objectAnimatorOfFloat.setInterpolator(new r4.b());
                        objectAnimatorOfFloat.addUpdateListener(p.f359946d);
                        objectAnimatorOfFloat.start();
                        return;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateNewLabelUIC", "onKeyboardHeightChanged, mAddLebalTipsDialog: isNull", null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z3 z3Var = this.f359972d;
        if (z3Var != null) {
            z3Var.d();
        }
    }
}
