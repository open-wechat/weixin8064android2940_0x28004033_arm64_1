package xh3;

import com.tencent.mm.sdk.platformtools.m2;
import gl.ib;
import wq4.lj0;
import wq4.r95;
import wq4.te0;

/* loaded from: classes4.dex */
public final class g extends ib {

    /* renamed from: y0 */
    public static final ht4.e0 f423860y0 = ib.initAutoDBInfo(g.class);

    /* renamed from: l1 */
    public static final String f423858l1 = "VideoEditInfo";

    /* renamed from: p1 */
    public static final String[] f423859p1 = ib.C;

    public g() {
        new r95();
        new te0();
    }

    @Override // gl.ib, ht4.f0
    public ht4.e0 getDBInfo() {
        ht4.e0 INFO = f423860y0;
        kotlin.jvm.internal.o.f(INFO, "INFO");
        return INFO;
    }

    public lj0 y0() {
        lj0 lj0Var = new lj0();
        byte[] bArr = this.field_extraConfig;
        if (bArr != null) {
            try {
                lj0Var.parseFrom(bArr);
                return lj0Var;
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        return null;
    }
}
