package y62;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final class cp implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430393e;

    public cp(er erVar, kotlin.jvm.internal.h0 h0Var) {
        this.f430392d = erVar;
        this.f430393e = h0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        String str = er.V;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "dismiss half dialog", null);
        er erVar = this.f430392d;
        erVar.S = null;
        erVar.f430567w = true;
        erVar.k4();
        ((xb0.h3) ((yb0.x2) bv4.n0.c(yb0.x2.class))).da((String) this.f430393e.f292782d);
        qb2.nc.f334681a.S(false);
    }
}
