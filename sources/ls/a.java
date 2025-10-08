package ls;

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
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import o30.w;
import pe0.o0;
import qr.y0;
import qt1.u;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lls/a;", "Lct4/f0;", "Lf30/a;", "Lf30/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "feature-appmsg_release"}, k = 1, mv = {1, 9, 0})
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
        Bitmap bitmapCreateScaledBitmap;
        int i16;
        int iRound;
        int iRound2;
        int i17;
        int i18;
        f30.a aVar = (f30.a) bVar;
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
        if (bitmapD == null || !((k) zVar.i("key_record_params")).f299411e) {
            StringBuilder sb6 = new StringBuilder("not process bitmap: [null:");
            sb6.append(bitmapD == null);
            sb6.append(']');
            m2.j("MicroMsg.AppMsg.AppMsgConvertDataToBitmapPPC", sb6.toString(), null);
        } else {
            h30.f fVarIa = ((w) ((y0) n0.c(y0.class))).Ia(bitmapD.getWidth(), bitmapD.getHeight());
            boolean z16 = x.f182570a;
            int i19 = fVarIa.f258634a;
            if (i19 <= 0 || (i16 = fVarIa.f258635b) <= 0) {
                bitmapCreateScaledBitmap = null;
            } else {
                float width = bitmapD.getWidth();
                float height = bitmapD.getHeight();
                float f16 = width / height;
                float f17 = i19;
                float f18 = i16;
                float f19 = f17 / f18;
                if (Math.abs(f16 - f19) < 1.0E-4f) {
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapD, i19, i16, true);
                } else {
                    if (f16 > f19) {
                        iRound2 = Math.round(width * (f18 / height));
                        iRound = i16;
                    } else {
                        iRound = Math.round(height * (f17 / width));
                        iRound2 = i19;
                    }
                    Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapD, iRound2, iRound, true);
                    if (i19 + 0 <= iRound2 || (i17 = iRound2 - i19) < 0) {
                        i17 = 0;
                    }
                    if (0 + i16 <= iRound || (i18 = iRound - i16) < 0) {
                        i18 = 0;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    arrayList.add(Integer.valueOf(i19));
                    arrayList.add(Integer.valueOf(i18));
                    arrayList.add(Integer.valueOf(i17));
                    arrayList.add(bitmapCreateScaledBitmap2);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "scaleAndCropBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "scaleAndCropBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    bitmapCreateScaledBitmap = bitmapCreateBitmap;
                }
            }
            bitmapD = x.n(bitmapCreateScaledBitmap, R.drawable.bzt);
            m2.j("MicroMsg.AppMsg.AppMsgConvertDataToBitmapPPC", "bitmap process imageKey:" + str + " isHdThumb:" + aVar.f225750d + ' ' + pe0.x.a(bitmapD), null);
        }
        return new f30.b(str, bitmapD);
    }
}
