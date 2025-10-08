package t42;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;

/* loaded from: classes2.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f361172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kj f361173f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f1 f361174g;

    public q0(c75.s0 s0Var, View view, kj kjVar, f1 f1Var) {
        this.f361171d = s0Var;
        this.f361172e = view;
        this.f361173f = kjVar;
        this.f361174g = f1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int dimension = (int) this.f361171d.f20431e.getResources().getDimension(R.dimen.f36511cs);
        Rect rect = new Rect();
        View view = this.f361172e;
        view.getHitRect(rect);
        rect.top -= dimension;
        rect.bottom += dimension;
        rect.left = 0;
        this.f361173f.a(new lj(rect, view));
        com.tencent.mm.sdk.platformtools.m2.j(this.f361174g.f360899v, "adTabView Rect: " + rect, null);
    }
}
