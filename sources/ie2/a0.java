package ie2;

import android.view.View;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ he2.o0 f269495d;

    /* renamed from: e */
    public final /* synthetic */ b0 f269496e;

    /* renamed from: f */
    public final /* synthetic */ View f269497f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(he2.o0 o0Var, b0 b0Var, View view) {
        super(1);
        this.f269495d = o0Var;
        this.f269496e = b0Var;
        this.f269497f = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        he2.o0 o0Var = this.f269495d;
        o0Var.f260870j = zBooleanValue;
        b0 b0Var = this.f269496e;
        if (zBooleanValue) {
            b0Var.e(3, 1);
            o0Var.b().l(-1);
        } else {
            b0Var.e(4, 1);
            q2 q2Var = b0Var.f269504e;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            b0Var.f269504e = ld2.u.n(o0Var.f260862b, null, null, new z(b0Var, o0Var, this.f269497f, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
