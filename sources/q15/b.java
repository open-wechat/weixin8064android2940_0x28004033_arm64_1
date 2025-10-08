package q15;

import com.tencent.mm.sdk.platformtools.m2;
import j23.e0;
import kotlin.jvm.internal.m;
import oh5.f0;
import p23.r0;

/* loaded from: classes8.dex */
public final /* synthetic */ class b extends m implements di5.a {
    public b(Object obj) {
        super(0, obj, h.class, "onBoundingBoxClick", "onBoundingBoxClick()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        h hVar = (h) this.receiver;
        p15.b bVar = hVar.f332330r;
        String strA = new hk0.b(bVar.f323708a, bVar.f323709b, bVar.f323710c).a();
        e0 e0Var = hVar.f221844f;
        f0 f0Var2 = f0.f319900a;
        if (e0Var != null) {
            ((r0) e0Var).o("OnClientEvent", strA);
            hVar.Q();
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.MEChattingMgr", "onBoundingBoxClick without biz", null);
        }
        return f0Var2;
    }
}
