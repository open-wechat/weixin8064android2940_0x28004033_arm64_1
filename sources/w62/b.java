package w62;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.jvm.internal.o;
import oh5.h;
import qb2.dd;
import qb2.nc;
import th0.q;

/* loaded from: classes3.dex */
public abstract class b extends g {

    /* renamed from: b */
    public final AppCompatActivity f389171b;

    /* renamed from: c */
    public td2.a f389172c;

    /* renamed from: d */
    public final oh5.g f389173d;

    /* renamed from: e */
    public q f389174e;

    public b(AppCompatActivity context) {
        o.g(context, "context");
        this.f389171b = context;
        this.f389173d = h.a(new a(this));
    }

    public td2.a e() {
        return this.f389172c;
    }

    public final AppCompatActivity f() {
        return this.f389171b;
    }

    public dd g() {
        return nc.f334681a.j(this.f389172c);
    }

    public q h() {
        return this.f389174e;
    }

    public void i(td2.a baseRouter) {
        o.g(baseRouter, "baseRouter");
        tb2.e buContext = baseRouter.getBuContext();
        o.g(buContext, "<set-?>");
        this.f389186a = buContext;
        this.f389174e = baseRouter.getLiveCore();
        this.f389172c = baseRouter;
    }
}
