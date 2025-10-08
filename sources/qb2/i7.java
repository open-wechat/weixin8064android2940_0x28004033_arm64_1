package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class i7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f334486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f334487e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(Context context, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f334486d = context;
        this.f334487e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f334486d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getResources().getString(R.string.dls));
        r1Var.n((String) this.f334487e.f292782d);
        r1Var.l(h7.f334455a);
        r1Var.o();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", String.valueOf(context.getResources().getString(R.string.dls)), null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        yc2.o3[] o3VarArr = yc2.o3.f434195d;
        pp2.qa.wf(qaVar, 4L, String.valueOf(1), null, 4, null);
        return oh5.f0.f319900a;
    }
}
