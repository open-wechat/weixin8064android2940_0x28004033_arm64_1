package tb2;

import androidx.lifecycle.b0;
import androidx.lifecycle.n;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f362999d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(0);
        this.f362999d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f362999d;
        if (eVar.f363004h.f7280c == n.DESTROYED) {
            eVar.f363004h = new b0(eVar);
            eVar.f363005i = new n82.b(eVar, "liveScope");
        }
        eVar.f363004h.i(n.RESUMED);
        return f0.f319900a;
    }
}
