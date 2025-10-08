package xj2;

import android.content.res.Resources;
import wq4.fj1;
import wq4.g21;
import wq4.hx3;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class z extends v62.k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(b0 b0Var, tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // v62.k, r62.q
    public boolean b(r62.b respWrapper) throws Resources.NotFoundException {
        jp1 jp1Var;
        fj1 fj1Var;
        com.tencent.mm.protobuf.g byteString;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var == null || (jp1Var = (jp1) g21Var.getCustom(3)) == null || (fj1Var = (fj1) jp1Var.getCustom(7)) == null || (byteString = fj1Var.getByteString(0)) == null) {
            return true;
        }
        hx3 hx3Var = new hx3();
        byte[] bArr = byteString.f181696a;
        if (bArr == null) {
            hx3Var = null;
        } else {
            try {
                hx3Var.parseFrom(bArr);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (hx3Var == null) {
            return true;
        }
        ((zd2.v0) this.f379309a.a(zd2.v0.class)).N6(hx3Var, 2);
        return true;
    }
}
