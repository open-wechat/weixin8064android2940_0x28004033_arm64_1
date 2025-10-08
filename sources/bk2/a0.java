package bk2;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f16667d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var) {
        super(0);
        this.f16667d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f16667d;
        return new x(((dk2.j) b0Var.P0(dk2.j.class)).B3(), new WeakReference(b0Var));
    }
}
