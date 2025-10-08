package p23;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323932d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(r0 r0Var) {
        super(0);
        this.f323932d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323932d;
        r0Var.f323893n = 4;
        m2.j(r0Var.f323899t, "onMainScriptInjected", null);
        y33.n nVar = r0Var.f323897r;
        if (nVar != null) {
            nVar.c();
        }
        Iterator it = r0Var.f323886g.iterator();
        while (it.hasNext()) {
            ((j23.q) it.next()).b();
        }
        return oh5.f0.f319900a;
    }
}
