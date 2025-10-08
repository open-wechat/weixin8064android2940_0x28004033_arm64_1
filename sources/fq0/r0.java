package fq0;

import android.app.Activity;
import rq0.pb;

/* loaded from: classes12.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f232785d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(c1 c1Var) {
        super(0);
        this.f232785d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f232785d;
        Activity context = c1Var.getContext();
        pb pbVarL3 = c1Var.L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        return new eq0.i(context, pbVarL3, new q0(c1Var));
    }
}
