package k52;

import android.view.View;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class d implements ia2.g {

    /* renamed from: a, reason: collision with root package name */
    public final MMPAGView f286320a;

    /* renamed from: b, reason: collision with root package name */
    public final ia2.f f286321b;

    public d(MMPAGView battleStartView, ia2.f animateCallback) {
        o.g(battleStartView, "battleStartView");
        o.g(animateCallback, "animateCallback");
        this.f286320a = battleStartView;
        this.f286321b = animateCallback;
        battleStartView.a(new a(this));
    }

    @Override // ia2.g
    public View a() {
        return this.f286320a;
    }

    @Override // ia2.g
    public void b(x0 scope) {
        o.g(scope, "scope");
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(scope, b0.f293133a, null, new c(this, null), 2, null);
    }

    @Override // ia2.g
    public int getVisibility() {
        return this.f286320a.getVisibility();
    }

    @Override // ia2.g
    public void reset() {
        this.f286320a.n();
        setVisibility(8);
    }

    @Override // ia2.g
    public void setVisibility(int i16) {
        this.f286320a.setVisibility(i16);
    }
}
