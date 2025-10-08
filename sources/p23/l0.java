package p23;

import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f323845d;

    /* renamed from: e */
    public final /* synthetic */ e4 f323846e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(r0 r0Var, e4 e4Var) {
        super(0);
        this.f323845d = r0Var;
        this.f323846e = e4Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323845d;
        m2.j(r0Var.f323899t, "setMBService", null);
        r0Var.f323900u = this.f323846e;
        Iterator it = r0Var.f323886g.iterator();
        while (it.hasNext()) {
            ((j23.q) it.next()).R0();
        }
        return oh5.f0.f319900a;
    }
}
