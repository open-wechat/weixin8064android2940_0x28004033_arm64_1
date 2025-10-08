package kl;

import ah0.v;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import dv0.t0;
import oh5.o;

/* loaded from: classes7.dex */
public final class m implements j1 {

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f291243d;

    static {
        new l(null);
        f291243d = oh5.h.a(k.f291242d);
    }

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i17 == 0 || !(n1Var instanceof t0)) {
            return;
        }
        long j16 = ((t0) n1Var).f216421f;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        if (str == null) {
            str = "";
        }
        v.N("AndroidSendMsgFailReport", new j(j16, new o(numValueOf, numValueOf2, str)));
    }
}
