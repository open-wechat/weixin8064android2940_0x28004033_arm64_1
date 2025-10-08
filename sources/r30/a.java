package r30;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.y1;
import ct4.f0;
import ct4.r;
import ct4.z;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import o30.w;
import pe0.o0;
import qr.y0;
import qt1.u;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lr30/a;", "Lct4/f0;", "Lf30/a;", "Lf30/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "feature-img_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class a extends f0<f30.a, f30.b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(z zVar, ft4.b bVar, Continuation continuation) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapD;
        on4.a aVarO;
        f30.a aVar = (f30.a) bVar;
        g73.e eVar = (g73.e) zVar.i("key_msg_info");
        float fG = is4.a.g(a3.f181960a);
        boolean zH = y1.h(aVar.f225749c);
        byte[] bArr = aVar.f225749c;
        if (zH) {
            ((tp.e) ((o0) n0.c(o0.class))).getClass();
            byte[] bArrFa = ((nt1.z) ((u) n0.c(u.class))).Fa(bArr, 0);
            if (bArrFa == null || (bitmapD = x.D(bArrFa, 0, 0, fG, null)) == null) {
                bitmapD = null;
            }
        } else {
            bitmapD = x.D(bArr, 0, 0, fG, null);
        }
        String str = aVar.f225748b;
        if (bitmapD != null) {
            int width = bitmapD.getWidth();
            int height = bitmapD.getHeight();
            if (eVar.p() <= 0 || eVar.o() <= 0) {
                on4.d dVar = new on4.d();
                String string = eVar.getString(eVar.f236587d + 13);
                if (string == null) {
                    string = "";
                }
                dVar.fromXml(string);
                aVarO = dVar.o();
            } else {
                aVarO = new on4.a();
                aVarO.e0(eVar.p());
                aVarO.b0(eVar.o());
            }
            int iU = aVarO.u();
            int iR = aVarO.r();
            if (iU != 0 && iR != 0) {
                width = iU;
                height = iR;
            }
            h30.f fVarIa = ((w) ((y0) n0.c(y0.class))).Ia(width, height);
            try {
                bitmapD = Bitmap.createScaledBitmap(bitmapD, fVarIa.f258634a, fVarIa.f258635b, true);
            } catch (IllegalArgumentException | OutOfMemoryError unused) {
            }
            o.d(bitmapD);
            bitmapD = x.n(bitmapD, R.drawable.bzt);
            m2.j("MicroMsg.ImgDownload.MsgImgConvertDataToBitmapPPC", "bitmap process imageKey:" + str + " isHdThumb:" + aVar.f225750d + ' ' + pe0.x.a(bitmapD), null);
        } else {
            m2.j("MicroMsg.ImgDownload.MsgImgConvertDataToBitmapPPC", "convert to bitmap null", null);
        }
        return new f30.b(str, bitmapD);
    }
}
