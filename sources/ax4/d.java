package ax4;

import di5.l;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import nt0.b2;
import x25.f0;
import x25.l0;

/* loaded from: classes.dex */
public final class d extends q implements l {

    /* renamed from: d */
    public static final d f10280d = new d();

    public d() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof f0)) {
            HashSet hashSet = state.f419611p;
            hashSet.add("weixin");
            hashSet.addAll(b2.g());
            hashSet.addAll(b2.f());
        }
        return oh5.f0.f319900a;
    }
}
