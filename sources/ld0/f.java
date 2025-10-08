package ld0;

import io.flutter.Log;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.t2;
import oh5.f0;

/* loaded from: classes12.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f297504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f297505e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, long j16) {
        super(0);
        this.f297504d = gVar;
        this.f297505e = j16;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        g gVar = this.f297504d;
        boolean zQ = ((b3) gVar.f297516k).Q();
        f0 f0Var = f0.f319900a;
        if (!zQ) {
            Log.i(gVar.f297510e, "pre render next frame displayed, cost:" + (System.currentTimeMillis() - this.f297505e));
            ((t2) gVar.f297516k).T(f0Var);
            di5.a aVar = gVar.f297517l;
            if (aVar != null) {
                aVar.invoke();
            }
        }
        return f0Var;
    }
}
