package bl4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.modules.hash.PHash;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.x0;

@cv4.b
/* loaded from: classes4.dex */
public final class w extends bv4.w implements ne0.e {

    /* renamed from: d, reason: collision with root package name */
    public static al4.e f16967d;

    public final void aa() {
        m2.j("MicroMsg.OcrApiImpl", "destroyEnv", null);
        al4.e eVar = f16967d;
        if (eVar != null) {
            eVar.c();
        }
        f16967d = null;
    }

    public final a da(String imagePath) {
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        m2.j("MicroMsg.OcrApiImpl", "getBufferImageData >> ".concat(imagePath), null);
        if (!w6.k(imagePath)) {
            m2.j("MicroMsg.OcrApiImpl", "file is no exists", null);
            return null;
        }
        Bitmap bitmapI = com.tencent.mm.sdk.platformtools.x.I(imagePath, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, true, null);
        if (bitmapI == null) {
            m2.j("MicroMsg.OcrApiImpl", "bitmap is null", null);
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapI.getByteCount());
        bitmapI.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length / 4;
        int i16 = length * 3;
        byte[] bArr = new byte[i16];
        Iterator it = ji5.p.l(0, length).iterator();
        while (it.hasNext()) {
            int iB = ((x0) it).b();
            int i17 = iB * 3;
            int i18 = iB * 4;
            bArr[i17] = bArrArray[i18];
            bArr[i17 + 1] = bArrArray[i18 + 1];
            bArr[i17 + 2] = bArrArray[i18 + 2];
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
        byteBufferAllocateDirect.put(bArr);
        return new a(bitmapI, byteBufferAllocateDirect);
    }

    public ArrayList fa(ArrayList imagePathList) {
        kotlin.jvm.internal.o.g(imagePathList, "imagePathList");
        ArrayList arrayList = new ArrayList();
        if (f16967d == null) {
            f16967d = new al4.e();
        }
        Iterator it = imagePathList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            m2.j("MicroMsg.OcrApiImpl", "getImageHash >> " + str, null);
            a aVarDa = da(str);
            Buffer buffer = aVarDa != null ? aVarDa.f16942b : null;
            Bitmap bitmap = aVarDa != null ? aVarDa.f16941a : null;
            String str2 = "";
            if (buffer == null || bitmap == null) {
                m2.e("MicroMsg.OcrApiImpl", "getImageHash >> buffer get error", null);
                arrayList.add("");
            } else {
                if (f16967d != null) {
                    str2 = PHash.makeFromImage(new PixelBuffer(bitmap.getWidth(), bitmap.getHeight(), 3, (ByteBuffer) buffer)).value;
                    m2.j("MicroMsg.WeChatClsManager", "getImageOcrHash >> result: " + str2, null);
                    kotlin.jvm.internal.o.d(str2);
                }
                arrayList.add(str2);
                m2.j("MicroMsg.OcrApiImpl", "getImageHash >> ".concat(str2), null);
            }
        }
        f16967d = null;
        return arrayList;
    }

    public ArrayList ga(ArrayList imagePathList) {
        String strA;
        kotlin.jvm.internal.o.g(imagePathList, "imagePathList");
        ArrayList arrayList = new ArrayList();
        if (!ma()) {
            return arrayList;
        }
        Iterator it = imagePathList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            m2.j("MicroMsg.OcrApiImpl", "getImageOcrResult >> " + str, null);
            a aVarDa = da(str);
            Buffer buffer = aVarDa != null ? aVarDa.f16942b : null;
            Bitmap bitmap = aVarDa != null ? aVarDa.f16941a : null;
            String str2 = "";
            if (buffer == null || bitmap == null) {
                m2.e("MicroMsg.OcrApiImpl", "getImageOcrResult >> buffer get error", null);
                arrayList.add("");
            } else {
                al4.e eVar = f16967d;
                if (eVar != null && (strA = eVar.a(buffer, bitmap.getWidth(), bitmap.getHeight())) != null) {
                    str2 = strA;
                }
                arrayList.add(str2);
            }
        }
        aa();
        return arrayList;
    }

    public final boolean ma() {
        if (f16967d != null) {
            return true;
        }
        al4.e eVar = new al4.e();
        f16967d = eVar;
        boolean zD = eVar.d(false);
        m2.j("MicroMsg.OcrApiImpl", "initEnv >> " + zD, null);
        return zD;
    }
}
