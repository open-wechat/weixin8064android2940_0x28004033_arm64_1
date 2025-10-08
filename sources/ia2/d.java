package ia2;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import s65.i2;
import s65.k2;
import s65.x5;
import x52.nl;

/* loaded from: classes3.dex */
public final class d implements g {

    /* renamed from: a, reason: collision with root package name */
    public final MMPAGView f268908a;

    /* renamed from: b, reason: collision with root package name */
    public final f f268909b;

    public d(MMPAGView battleStartView, f animateCallback) {
        o.g(battleStartView, "battleStartView");
        o.g(animateCallback, "animateCallback");
        this.f268908a = battleStartView;
        this.f268909b = animateCallback;
        k2 k2Var = k2.f352543a;
        i2[] i2VarArr = i2.f352507d;
        battleStartView.o(nl.f420402a.a(x5.S));
        x0 x0VarB = y0.b();
        o0 o0Var = p1.f293214a;
        l.d(x0VarB, b0.f293133a, null, new a(this, null), 2, null);
        battleStartView.a(new b(this));
    }

    @Override // ia2.g
    public View a() {
        return this.f268908a;
    }

    @Override // ia2.g
    public void b(x0 scope) {
        o.g(scope, "scope");
        this.f268908a.setVisibility(0);
        o0 o0Var = p1.f293214a;
        l.d(scope, b0.f293133a, null, new c(this, null), 2, null);
    }

    @Override // ia2.g
    public int getVisibility() {
        return this.f268908a.getVisibility();
    }

    @Override // ia2.g
    public void reset() {
        this.f268908a.n();
        setVisibility(8);
    }

    @Override // ia2.g
    public void setVisibility(int i16) {
        this.f268908a.setVisibility(i16);
    }
}
