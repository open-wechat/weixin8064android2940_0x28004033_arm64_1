package wi1;

import bv4.n0;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.io.IOException;
import java.lang.ref.WeakReference;
import o60.b0;
import wq4.sx;

/* loaded from: classes4.dex */
public final class p extends a {
    public p() {
        q[] qVarArr = q.f392200d;
    }

    @Override // wi1.g
    public boolean a(BizComSchIntermediateUI ui6, b context, com.tencent.mm.protobuf.g actionBuffer, com.tencent.mm.protobuf.g gVar, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionBuffer, "actionBuffer");
        l lVar = l.f392195a;
        if (!lVar.a(c.f392190d, context, lVar.b())) {
            return false;
        }
        sx sxVar = new sx();
        try {
            sxVar.parseFrom(actionBuffer.g());
            o60.a aVarGa = ((n60.k) ((b0) n0.c(b0.class))).ga(ui6.getContext(), sxVar.f410257d, 1, null, null, false, new o(new WeakReference(ui6), this));
            r3 r3Var = ui6.f88458i;
            if (r3Var == null) {
                return true;
            }
            r3Var.setOnCancelListener(new n(aVarGa, ui6));
            return true;
        } catch (IOException e16) {
            m2.e("MicroMsg.BizSchemeWWProfile", "e = " + e16.getMessage(), null);
            return false;
        }
    }
}
