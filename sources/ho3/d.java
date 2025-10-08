package ho3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f263780d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        e0 e0Var = (e0) n0.c(e0.class);
        int iSa = 0;
        if (e0Var != null) {
            iSa = ((oy1.e) e0Var).sa(d0.clicfg_scan_code_image_max_size_new, 0);
        }
        int i16 = 2332800;
        if (iSa < 518400 || iSa > 23328000) {
            m2.j("MicroMsg.ScanCodeImageCompressStrategy", "scanCodeMaxImageSizeOld: 2332800", null);
            iSa = 2332800;
        } else {
            m2.j("MicroMsg.ScanCodeImageCompressStrategy", "scanCodeMaxImageSizeNew: " + iSa, null);
        }
        if (iSa >= 518400 && iSa <= 23328000) {
            i16 = iSa;
        }
        m2.j("MicroMsg.ScanCodeImageCompressStrategy", "scanCodeMaxImageSize: " + i16, null);
        return Integer.valueOf(i16);
    }
}
