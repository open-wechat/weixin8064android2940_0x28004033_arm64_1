package tb2;

import androidx.lifecycle.b0;
import androidx.lifecycle.n;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f363000d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f363000d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f363000d.f363004h;
        if (b0Var.f7280c != n.INITIALIZED) {
            b0Var.i(n.DESTROYED);
        }
        return f0.f319900a;
    }
}
