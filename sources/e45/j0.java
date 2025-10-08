package e45;

import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f218538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(n0 n0Var) {
        super(0);
        this.f218538d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c4 c4Var = this.f218538d.f218547e;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
