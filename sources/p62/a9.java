package p62;

import android.view.ViewGroup;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class a9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e9 f324622d;

    public a9(e9 e9Var) {
        this.f324622d = e9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e9 e9Var = this.f324622d;
        int iC = nk.c(e9Var.f324721d.getContext());
        com.tencent.mm.sdk.platformtools.m2.j(e9Var.f324724g, "navigationBarHeight:" + iC, null);
        ViewGroup.LayoutParams layoutParams = e9Var.f324721d.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += iC;
    }
}
