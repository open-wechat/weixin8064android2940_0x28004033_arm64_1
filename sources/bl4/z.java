package bl4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import ph5.x0;
import wk5.n0;

@cv4.b
/* loaded from: classes4.dex */
public final class z extends bv4.w implements me0.j {

    /* renamed from: d, reason: collision with root package name */
    public static al4.f f16972d = null;

    /* renamed from: e, reason: collision with root package name */
    public static String f16973e = "";

    public final void aa() {
        m2.j("MicroMsg.WeCLIPV2ApiImpl", "destroyEnv " + f16972d, null);
        try {
            try {
                al4.f fVar = f16972d;
                if (fVar != null) {
                    fVar.b();
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.WeCLIPV2ApiImpl", "destroyEnv >> Exception: " + e16.getMessage(), e16);
            }
        } finally {
            f16972d = null;
        }
    }

    public float[] da(Bitmap bitmap) {
        boolean zC;
        String str;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        if (f16972d != null) {
            zC = true;
        } else {
            al4.f fVar = new al4.f();
            f16972d = fVar;
            try {
                zC = fVar.c("MODEL_WECLIP_FEATURE");
            } catch (Exception e16) {
                m2.e("MicroMsg.WeCLIPV2ApiImpl", "initEnv >> Exception: " + e16.getMessage(), e16);
                zC = false;
            }
            m2.j("MicroMsg.WeCLIPV2ApiImpl", "initEnv >> " + zC + ' ' + f16972d, null);
            if (zC) {
                al4.f fVar2 = f16972d;
                if (fVar2 == null || (str = fVar2.f4167b) == null) {
                    str = "";
                }
                f16973e = str;
                f16973e = n0.l0(str, "/", str);
            } else {
                f16972d = null;
            }
        }
        if (!zC) {
            return new float[0];
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length / 4;
        int i16 = length * 3;
        byte[] bArr = new byte[i16];
        x0 it = ji5.p.l(0, length).iterator();
        while (((ji5.j) it).f280347f) {
            int iB = it.b();
            int i17 = iB * 3;
            int i18 = iB * 4;
            bArr[i17] = bArrArray[i18];
            bArr[i17 + 1] = bArrArray[i18 + 1];
            bArr[i17 + 2] = bArrArray[i18 + 2];
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
        byteBufferAllocateDirect.put(bArr);
        float[] fArrA = new float[0];
        try {
            try {
                al4.f fVar3 = f16972d;
                fArrA = fVar3 != null ? fVar3.a(byteBufferAllocateDirect, bitmap.getWidth(), bitmap.getHeight()) : new float[0];
            } catch (Exception e17) {
                m2.e("MicroMsg.WeCLIPV2ApiImpl", "getImageFeatureResult >> applyReq error: " + e17.getMessage(), e17);
            }
            return fArrA;
        } finally {
            aa();
        }
    }
}
