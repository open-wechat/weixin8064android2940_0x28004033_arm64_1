package md2;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f304147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f304148e;

    public p0(com.tencent.mm.plugin.finder.live.plugin.i iVar, boolean z16) {
        this.f304147d = iVar;
        this.f304148e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f304147d;
        if (iVar.f106919f.getLayoutParams() != null && (iVar.f106919f.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && iVar.v0()) {
            int iS0 = iVar.s0();
            k4 k4Var = k4.f304092a;
            Context context = iVar.f106919f.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            int iC0 = k4Var.C0(context, k4Var.X1(iVar.S0()) || k4Var.D1(iVar.S0()));
            boolean z16 = this.f304148e;
            if (z16) {
                ViewGroup.LayoutParams layoutParams = iVar.f106919f.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(iC0);
            } else {
                ViewGroup.LayoutParams layoutParams2 = iVar.f106919f.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(iC0);
            }
            iVar.f106919f.requestLayout();
            if (j4.f304079a.E()) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "plugin:" + iVar.name() + ",Orientation:" + iS0 + ",ifLeft:" + z16 + ", padding:" + iC0, null);
            }
            iVar.f106919f.setTag(R.id.ffz, Integer.valueOf(iS0));
        }
    }
}
