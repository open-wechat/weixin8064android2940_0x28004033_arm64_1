package nd0;

import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class s extends r {

    /* renamed from: n, reason: collision with root package name */
    public l f310080n;

    public s(x xVar, WindowInsets windowInsets) {
        super(xVar, windowInsets);
        this.f310080n = null;
    }

    @Override // nd0.w
    public x b() {
        return new x(this.f310075c.consumeStableInsets());
    }

    @Override // nd0.w
    public x c() {
        return new x(this.f310075c.consumeSystemWindowInsets());
    }

    @Override // nd0.w
    public final l h() {
        if (this.f310080n == null) {
            WindowInsets windowInsets = this.f310075c;
            this.f310080n = l.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f310080n;
    }

    @Override // nd0.w
    public boolean l() {
        return this.f310075c.isConsumed();
    }

    @Override // nd0.w
    public void q(l lVar) {
        this.f310080n = lVar;
    }

    public s(x xVar, s sVar) {
        super(xVar, sVar);
        this.f310080n = null;
        this.f310080n = sVar.f310080n;
    }
}
