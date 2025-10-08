package qb2;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f334780d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f334781e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f334782f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(Context context, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.f0 f0Var) {
        super(0);
        this.f334780d = context;
        this.f334781e = h0Var;
        this.f334782f = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f334780d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.g(context.getResources().getString(R.string.dlt));
        r1Var.n((String) this.f334781e.f292782d);
        r1Var.l(o7.f334739a);
        r1Var.o();
        this.f334782f.f292775d = 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", String.valueOf(context.getResources().getString(R.string.dlt)), null);
        return oh5.f0.f319900a;
    }
}
