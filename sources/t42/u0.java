package t42;

import android.widget.PopupWindow;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class u0 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f361272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361273e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mv0 f361274f;

    public u0(f1 f1Var, c75.s0 s0Var, mv0 mv0Var) {
        this.f361272d = f1Var;
        this.f361273e = s0Var;
        this.f361274f = mv0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        f1 f1Var = this.f361272d;
        if (f1Var.f360898s1 == fk2.z2.f230711e) {
            f1Var.f360898s1 = fk2.z2.f230712f;
        }
        f1Var.O(this.f361273e, true, true, this.f361274f);
    }
}
