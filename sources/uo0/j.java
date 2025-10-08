package uo0;

import android.view.View;
import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f374584d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(f0 f0Var) {
        super(1);
        this.f374584d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f0 f0Var = this.f374584d;
        pb pbVarL3 = f0Var.L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        String string = f0Var.getContext().getString(R.string.lmj);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, null);
        return Boolean.TRUE;
    }
}
