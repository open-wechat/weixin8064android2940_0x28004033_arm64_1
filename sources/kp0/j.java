package kp0;

import android.view.View;
import com.tencent.mm.R;
import cp0.i1;
import rq0.pb;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f293411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f293412e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(f0 f0Var, i1 i1Var) {
        super(1);
        this.f293411d = f0Var;
        this.f293412e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f0 f0Var = this.f293411d;
        if (f0Var.getUserActed$plugin_mj_template_release()) {
            pb pbVarL3 = this.f293412e.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = f0Var.getContext().getString(R.string.m1s);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
        f0Var.D = false;
        return Boolean.TRUE;
    }
}
