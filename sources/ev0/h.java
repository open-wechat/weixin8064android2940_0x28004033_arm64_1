package ev0;

import oh5.f0;
import rd5.t0;

/* loaded from: classes11.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f224105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(t tVar) {
        super(0);
        this.f224105d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        t tVar = this.f224105d;
        tVar.getClass();
        ((t0) t0.f344539d).k(new i(tVar), 5000L, "initBlockDetector");
        return f0.f319900a;
    }
}
