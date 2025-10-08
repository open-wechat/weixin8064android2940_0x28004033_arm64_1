package x63;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class d extends q3 {

    /* renamed from: a */
    public final /* synthetic */ e f421023a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, Looper looper) {
        super(looper);
        this.f421023a = eVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        l lVar;
        if (message.what == 1) {
            byte[] bArr = (byte[]) message.obj;
            boolean z16 = message.arg1 == 1;
            long j16 = message.arg2;
            e eVar = this.f421023a;
            if (eVar.f421025c != null) {
                if (eVar.f421042t == null) {
                    eVar.f421042t = eVar.f421024b.a();
                }
                eVar.getClass();
                Bitmap bitmap = eVar.f421046x;
                if (bitmap != null) {
                    if (eVar.f421047y == null) {
                        int i16 = eVar.f421033k;
                        if (i16 == 90 || i16 == 270) {
                            eVar.f421046x = x.s0(bitmap, 360 - i16);
                        } else if (i16 == 180) {
                            eVar.f421046x = x.s0(bitmap, 180.0f);
                        }
                        Bitmap bitmap2 = eVar.f421046x;
                        Point point = eVar.f421042t;
                        eVar.f421046x = Bitmap.createScaledBitmap(bitmap2, point.x, point.y, true);
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(eVar.f421046x.getRowBytes() * eVar.f421046x.getHeight());
                        byteBufferAllocateDirect.position(0);
                        eVar.f421046x.copyPixelsToBuffer(byteBufferAllocateDirect);
                        byteBufferAllocateDirect.position(0);
                        eVar.f421047y = new byte[byteBufferAllocateDirect.remaining()];
                        byteBufferAllocateDirect.get(eVar.f421047y);
                    }
                    byte[] bArr2 = eVar.f421047y;
                    Point point2 = eVar.f421042t;
                    SightVideoJNI.blendYuvFrame(bArr, bArr2, point2.x, point2.y);
                }
                l lVar2 = eVar.f421025c;
                Point point3 = eVar.f421042t;
                int i17 = point3.x;
                int i18 = point3.y;
                lVar2.getClass();
                if (z16 || bArr == null) {
                    lVar2.c(lVar2.f421112u, true, j16);
                } else {
                    int i19 = lVar2.f421095d;
                    int i26 = lVar2.f421094c;
                    boolean z17 = (i17 == i26 && i18 == i19) ? false : true;
                    if (lVar2.f421112u == null) {
                        lVar2.f421112u = new byte[((i26 * i19) * 3) >> 1];
                    }
                    if (lVar2.f421096e != 19 || z17) {
                        lVar = lVar2;
                        MP4MuxerJNI.yuv420pTo420XXAndScaleLock(bArr, 2, lVar2.f421112u, lVar2.f421113v, i17, i18, i17, i18, i26, i19);
                    } else {
                        System.arraycopy(bArr, 0, lVar2.f421112u, 0, bArr.length);
                        lVar = lVar2;
                    }
                    lVar.f421098g++;
                    lVar.c(lVar.f421112u, false, j16);
                }
                w63.x.f389385d.o(bArr);
            }
        }
    }
}
