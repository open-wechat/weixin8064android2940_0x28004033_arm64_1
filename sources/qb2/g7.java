package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f334388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f334389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(Context context, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f334388d = context;
        this.f334389e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f334388d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getResources().getString(R.string.e5a));
        r1Var.n((String) this.f334389e.f292782d);
        r1Var.l(f7.f334355a);
        r1Var.o();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "pad can't create live!", null);
        return oh5.f0.f319900a;
    }
}
