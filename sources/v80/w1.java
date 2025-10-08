package v80;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.nio.ByteBuffer;

@cv4.b
/* loaded from: classes9.dex */
public class w1 extends bv4.w implements w80.b2 {
    public Bitmap aa(Context context, Bitmap bitmap, String str, int i16) {
        int[] iArr = new int[2];
        boolean z16 = lc5.h.f297479a;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(CodecError.DEQUEUEINPUTBUFFER_ILLEGAL);
        int iE = lc5.h.e(byteBufferAllocateDirect, iArr, str, 12, i16, rv.f32703b, -1);
        byte[] bArrF = lc5.h.f(byteBufferAllocateDirect);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QRCodeBitmapFactory", "createQRCodeBitmap result: %d, matrix: %s", Integer.valueOf(iE), bArrF);
        if (bArrF != null && iE == 0) {
            Bitmap bitmapA = cr4.a.a(context, bitmap, bArrF, iArr, 0.1d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QRCodeBitmapFactory", "createBitmap %s", bitmapA);
            return bitmapA;
        }
        Integer numValueOf = Integer.valueOf(iE);
        boolean z17 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QRCodeBitmapFactory", "result %d %s", numValueOf, c4.b(true));
        return null;
    }

    public Bitmap da(Context context, Bitmap bitmap, String str, int i16, double d16) {
        int[] iArr = new int[2];
        boolean z16 = lc5.h.f297479a;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(CodecError.DEQUEUEINPUTBUFFER_ILLEGAL);
        int iE = lc5.h.e(byteBufferAllocateDirect, iArr, str, 12, i16, rv.f32703b, -1);
        byte[] bArrF = lc5.h.f(byteBufferAllocateDirect);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QRCodeBitmapFactory", "createAvatarQRCodeBitmap result: %d, matrix: %s", Integer.valueOf(iE), bArrF);
        if (bArrF != null && iE == 0) {
            Bitmap bitmapA = cr4.a.a(context, bitmap, bArrF, iArr, d16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QRCodeBitmapFactory", "createBitmap %s", bitmapA);
            return bitmapA;
        }
        Integer numValueOf = Integer.valueOf(iE);
        boolean z17 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QRCodeBitmapFactory", "result %d %s", numValueOf, c4.b(true));
        return null;
    }

    public Bitmap fa(Context context, String str, int i16, int i17) {
        return cr4.a.b(context, str, i16, i17, 0.1d);
    }
}
