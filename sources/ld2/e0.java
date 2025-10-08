package ld2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mapsdk.internal.rv;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final e0 f297592a = new e0();

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap c(e0 e0Var, String url, int i16, c0 style, float f16, float f17, int i17, int i18, int i19, Object obj) {
        Object[] objArr;
        int[] iArr;
        byte[] bArrF;
        int i26;
        int i27;
        int i28 = (i19 & 64) != 0 ? 0 : i18;
        e0Var.getClass();
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(style, "style");
        try {
            iArr = new int[]{0, 0};
            ((v80.w1) ((w80.b2) bv4.n0.c(w80.b2.class))).getClass();
            boolean z16 = lc5.h.f297479a;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(CodecError.DEQUEUEINPUTBUFFER_ILLEGAL);
            int iE = lc5.h.e(byteBufferAllocateDirect, iArr, url, 12, i16, rv.f32703b, -1);
            bArrF = lc5.h.f(byteBufferAllocateDirect);
            if (bArrF == null || iE != 0) {
                bArrF = null;
            }
        } catch (Exception e16) {
            e = e16;
            objArr = null;
        }
        if (!(bArrF != null) || (i26 = iArr[0]) <= 0 || (i27 = iArr[1]) <= 0) {
            objArr = null;
            return objArr;
        }
        kotlin.jvm.internal.o.d(bArrF);
        d0 d0Var = new d0(i26, i27, bArrF);
        objArr = null;
        try {
            return e0Var.a(d0Var, style, f16, f17, i17, i28);
        } catch (Exception e17) {
            e = e17;
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveQrCodeGenerator", "generate failed with exception: " + e, objArr);
            return objArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap a(ld2.d0 r28, ld2.c0 r29, float r30, float r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.e0.a(ld2.d0, ld2.c0, float, float, int, int):android.graphics.Bitmap");
    }

    public final void b(float f16, float f17, float f18, Canvas canvas, int i16) {
        float f19 = 3.5f * f18;
        float f26 = 2.5f * f18;
        float f27 = f16 + f19;
        float f28 = f17 + f19;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f19 - f26);
        paint.setColor(i16);
        paint.setAntiAlias(true);
        canvas.drawCircle(f27, f28, (f26 + f19) / 2, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(i16);
        canvas.drawCircle(f27, f28, f18 * 1.5f, paint2);
    }
}
