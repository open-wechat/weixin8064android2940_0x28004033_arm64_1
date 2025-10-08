package t42;

import com.tencent.mm.plugin.finder.storage.a20;
import wq4.mv0;

/* loaded from: classes2.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f361302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361303e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mv0 f361304f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(f1 f1Var, c75.s0 s0Var, mv0 mv0Var) {
        super(0);
        this.f361302d = f1Var;
        this.f361303e = s0Var;
        this.f361304f = mv0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((q32.a) ((oh5.n) a20.W4).getValue()).p()).booleanValue()) {
            f1 f1Var = this.f361302d;
            com.tencent.mm.plugin.finder.view.l2 l2Var = f1Var.Y;
            boolean z16 = l2Var != null && l2Var.isShowing();
            mv0 mv0Var = this.f361304f;
            c75.s0 s0Var = this.f361303e;
            if (z16) {
                com.tencent.mm.plugin.finder.view.l2 l2Var2 = f1Var.Y;
                if (l2Var2 != null) {
                    l2Var2.setOnDismissListener(new u0(f1Var, s0Var, mv0Var));
                }
            } else {
                f1Var.f360898s1 = fk2.z2.f230712f;
                f1Var.O(s0Var, true, true, mv0Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
