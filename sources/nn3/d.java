package nn3;

import bv4.n0;
import iw1.d0;
import iw1.e0;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f312852d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iSa;
        e0 e0Var = (e0) n0.c(e0.class);
        int i16 = 1555200;
        if (e0Var != null) {
            iSa = ((oy1.e) e0Var).sa(d0.clicfg_image_ocr_pic_max_size, 1555200);
        } else {
            iSa = 1555200;
        }
        if (iSa <= 7372800 && iSa >= 230400) {
            i16 = iSa;
        }
        return Integer.valueOf(i16);
    }
}
