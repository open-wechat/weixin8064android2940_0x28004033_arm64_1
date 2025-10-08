package r75;

import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes11.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c0 f343061d;

    /* renamed from: e */
    public final /* synthetic */ androidx.lifecycle.y f343062e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(c0 c0Var, androidx.lifecycle.y yVar) {
        super(0);
        this.f343061d = c0Var;
        this.f343062e = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        Map map = q1.f343075b;
        c0 c0Var = this.f343061d;
        String str = c0Var.f343015a;
        map.put(str, new k1(str, null, c0Var.f343017c, o1.f343059d, new WeakReference(this.f343062e), 2, null));
        return oh5.f0.f319900a;
    }
}
