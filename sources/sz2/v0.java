package sz2;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.c4;
import tw4.f3;

/* loaded from: classes3.dex */
public final class v0 extends ob3.a implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public z3 f359993d;

    /* renamed from: e, reason: collision with root package name */
    public final int f359994e;

    /* renamed from: f, reason: collision with root package name */
    public f3 f359995f;

    /* renamed from: g, reason: collision with root package name */
    public String f359996g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f359997h;

    /* renamed from: i, reason: collision with root package name */
    public c4 f359998i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359994e = 200;
        this.f359996g = "";
        this.f359997h = oh5.h.a(new u0(this));
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        ObjectAnimator objectAnimatorOfFloat;
        View view;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReNameLabelDialogUIC", "onKeyboardHeightChanged, height: " + i16, null);
        if (eo.h.c(30)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReNameLabelDialogUIC", "onKeyboardHeightChanged: return", null);
            return;
        }
        f3 f3Var = this.f359995f;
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
            f3 f3Var2 = this.f359995f;
            if (f3Var2 != null) {
                kotlin.jvm.internal.o.d(f3Var2);
                if (f3Var2.f198538g != null) {
                    f3 f3Var3 = this.f359995f;
                    kotlin.jvm.internal.o.d(f3Var3);
                    if (f3Var3.f198538g.getParent() != null) {
                        objectAnimatorOfFloat.setDuration(this.f359994e);
                        objectAnimatorOfFloat.setInterpolator(new r4.b());
                        objectAnimatorOfFloat.addUpdateListener(q0.f359952d);
                        objectAnimatorOfFloat.start();
                        return;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReNameLabelDialogUIC", "onKeyboardHeightChanged, mAddLebalTipsDialog: isNull", null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        z3 z3Var = this.f359993d;
        if (z3Var != null) {
            z3Var.d();
        }
    }
}
