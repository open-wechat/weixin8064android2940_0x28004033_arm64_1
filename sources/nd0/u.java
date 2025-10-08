package nd0;

import android.view.WindowInsets;

/* loaded from: classes12.dex */
public class u extends t {

    /* renamed from: o, reason: collision with root package name */
    public l f310081o;

    /* renamed from: p, reason: collision with root package name */
    public l f310082p;

    /* renamed from: q, reason: collision with root package name */
    public l f310083q;

    public u(x xVar, WindowInsets windowInsets) {
        super(xVar, windowInsets);
        this.f310081o = null;
        this.f310082p = null;
        this.f310083q = null;
    }

    @Override // nd0.w
    public l g() {
        if (this.f310082p == null) {
            this.f310082p = l.b(this.f310075c.getMandatorySystemGestureInsets());
        }
        return this.f310082p;
    }

    @Override // nd0.w
    public l i() {
        if (this.f310081o == null) {
            this.f310081o = l.b(this.f310075c.getSystemGestureInsets());
        }
        return this.f310081o;
    }

    @Override // nd0.w
    public l k() {
        if (this.f310083q == null) {
            this.f310083q = l.b(this.f310075c.getTappableElementInsets());
        }
        return this.f310083q;
    }

    @Override // nd0.s, nd0.w
    public void q(l lVar) {
    }

    public u(x xVar, u uVar) {
        super(xVar, uVar);
        this.f310081o = null;
        this.f310082p = null;
        this.f310083q = null;
    }
}
