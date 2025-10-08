package nd2;

import java.util.Map;

/* loaded from: classes3.dex */
public final class y0 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f310259a;

    public y0(Map.Entry entry) {
        this.f310259a = entry;
    }

    public b1 b(int i16) {
        b1 b1Var = new b1(i16);
        Map.Entry entry = this.f310259a;
        String _nickName = ((z0) entry.getValue()).f310264b;
        kotlin.jvm.internal.o.g(_nickName, "_nickName");
        b1Var.f310120e = _nickName;
        h3 h3Var = (h3) entry.getKey();
        kotlin.jvm.internal.o.g(h3Var, "<set-?>");
        b1Var.f310117b = h3Var;
        return b1Var;
    }
}
