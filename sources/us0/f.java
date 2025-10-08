package us0;

import android.view.ViewTreeObserver;
import com.tencent.mm.ui.tools.n3;

/* loaded from: classes3.dex */
public final class f implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ k f375284d;

    /* renamed from: e */
    public final /* synthetic */ n3 f375285e;

    public f(k kVar, n3 n3Var) {
        this.f375284d = kVar;
        this.f375285e = n3Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        k kVar = this.f375284d;
        kVar.D3().getViewTreeObserver().removeOnPreDrawListener(this);
        this.f375285e.c(kVar.D3(), kVar.B3(), new e(kVar));
        return true;
    }
}
