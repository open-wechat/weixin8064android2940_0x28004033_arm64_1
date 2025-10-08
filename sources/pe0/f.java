package pe0;

import android.graphics.Bitmap;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lpe0/f;", "Lct4/f0;", "Lpe0/d;", "Lpe0/e;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "imageloader-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class f extends ct4.f0<d, e> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(ct4.z zVar, ft4.b bVar, Continuation continuation) throws IOException {
        Bitmap bitmapE;
        d dVar = (d) bVar;
        boolean zH = y1.h(dVar.f326698c);
        k kVar = dVar.f326699d;
        byte[] bArr = dVar.f326698c;
        if (zH) {
            ((tp.e) ((o0) bv4.n0.c(o0.class))).getClass();
            byte[] bArrFa = ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Fa(bArr, 0);
            if (bArrFa == null || (bitmapE = com.tencent.mm.sdk.platformtools.x.E(bArrFa, kVar.f326711a, kVar.f326712b, kVar.f326718h)) == null) {
                bitmapE = null;
            }
        } else {
            bitmapE = com.tencent.mm.sdk.platformtools.x.E(bArr, kVar.f326711a, kVar.f326712b, kVar.f326718h);
        }
        if (bitmapE != null) {
            bitmapE = com.tencent.mm.sdk.platformtools.x.x0(bitmapE, Exif.fromStream(new ByteArrayInputStream(bArr)));
            float f16 = kVar.f326713c;
            if (f16 > 0.0f) {
                bitmapE = com.tencent.mm.sdk.platformtools.x.o0(bitmapE, false, f16);
            } else {
                float f17 = kVar.f326714d;
                if (f17 > 0.0f) {
                    bitmapE = com.tencent.mm.sdk.platformtools.x.o0(bitmapE, false, f17 * bitmapE.getWidth());
                }
            }
        }
        m2.j("MicroMsg.CommonConvertDataToBitmapPPC", "convert to bitmap " + x.a(bitmapE), null);
        return new e(dVar.f326697b, bitmapE);
    }
}
