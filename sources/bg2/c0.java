package bg2;

import androidx.recyclerview.widget.c2;

/* loaded from: classes9.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v0 f15495d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(v0 v0Var) {
        super(0);
        this.f15495d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c2 adapter = ((q1) this.f15495d.x()).j().getAdapter();
        z0 z0Var = adapter instanceof z0 ? (z0) adapter : null;
        return Integer.valueOf(z0Var != null ? z0Var.f15672e : 0);
    }
}
