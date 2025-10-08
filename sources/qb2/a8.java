package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f334157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f334158e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(Context context, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f334157d = context;
        this.f334158e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f334157d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getResources().getString(R.string.eaq));
        r1Var.n((String) this.f334158e.f292782d);
        r1Var.l(z7.f335191a);
        r1Var.o();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", String.valueOf(context.getResources().getString(R.string.eaq)), null);
        return oh5.f0.f319900a;
    }
}
