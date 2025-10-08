package s62;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import qb2.cd;
import qb2.nc;
import wq4.ae1;
import wq4.vj1;
import wq4.xa1;
import zd2.c6;

/* loaded from: classes3.dex */
public final class h1 extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.X(msgList);
        ae1 ae1Var = new ae1();
        byte[] bArrG = (xa1Var == null || (byteString = xa1Var.getByteString(4)) == null) ? null : byteString.g();
        if (bArrG != null) {
            try {
                ae1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        vj1 vj1Var = (vj1) ae1Var.getCustom(0);
        if (vj1Var != null) {
            cd cdVar = new cd(vj1Var);
            ((c6) this.f342852a.a(c6.class)).L3(cdVar);
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
            if (k0Var != null) {
                if (vj1Var.getInteger(0) != 0) {
                    x72.h hVar = (x72.h) k0Var.getController(x72.h.class);
                    if (hVar != null) {
                        ah0.v.V(new x72.b(hVar));
                        return;
                    }
                    return;
                }
                x72.h hVar2 = (x72.h) k0Var.getController(x72.h.class);
                if (hVar2 != null) {
                    hVar2.N3();
                }
                com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = nc.f334687d;
                Context context = k0Var2 != null ? k0Var2.getContext() : null;
                if (context == null) {
                    context = a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                }
                x72.s.b(cdVar, context, k0Var);
            }
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20087};
    }
}
