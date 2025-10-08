package t42;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.ui.kj;

/* loaded from: classes2.dex */
public final class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f361191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f361192e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361193f;

    public r0(f1 f1Var, ViewGroup viewGroup, c75.s0 s0Var) {
        this.f361191d = f1Var;
        this.f361192e = viewGroup;
        this.f361193f = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f1 f1Var = this.f361191d;
        f1Var.J(this.f361192e, 0);
        kj kjVar = new kj(f1Var.S);
        View view = f1Var.S;
        if (view != null) {
            view.setTouchDelegate(kjVar);
        }
        TextView textView = f1Var.f360892J;
        c75.s0 s0Var = this.f361193f;
        if (textView != null) {
            textView.post(new p0(s0Var, textView, kjVar, f1Var));
        }
        View view2 = f1Var.Q;
        if (view2 != null) {
            view2.post(new q0(s0Var, view2, kjVar, f1Var));
        }
    }
}
