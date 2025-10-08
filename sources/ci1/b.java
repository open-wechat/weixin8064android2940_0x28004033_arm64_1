package ci1;

import kotlin.jvm.internal.q;
import oh5.f0;
import zh1.n;

/* loaded from: classes9.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f23897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n nVar) {
        super(0);
        this.f23897d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f23897d;
        if (nVar != null) {
            nVar.onEnter();
        }
        return f0.f319900a;
    }
}
