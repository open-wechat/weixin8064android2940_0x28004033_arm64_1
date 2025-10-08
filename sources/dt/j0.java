package dt;

import android.content.Context;
import android.view.View;
import wq4.ln2;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f215874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(View view) {
        super(1);
        this.f215874d = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ln2 ln2Var = (ln2) obj;
        if (ln2Var != null) {
            ln2Var.set(15, "");
            m00.h0 h0Var = (m00.h0) bv4.n0.c(m00.h0.class);
            Context context = this.f215874d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((j00.m) h0Var).aa(context, ln2Var, "", null);
        }
        return oh5.f0.f319900a;
    }
}
