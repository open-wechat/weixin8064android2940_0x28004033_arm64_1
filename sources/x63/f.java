package x63;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.x;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class f implements p {

    /* renamed from: a */
    public final /* synthetic */ g f421048a;

    public f(g gVar) {
        this.f421048a = gVar;
    }

    @Override // x63.p
    public void a(byte[] bArr, boolean z16, long j16) {
        o oVar;
        n nVar;
        g gVar = this.f421048a;
        if (gVar.f421069v == null) {
            gVar.f421069v = gVar.f421049b.a();
        }
        gVar.getClass();
        Bitmap bitmap = gVar.f421071x;
        if (bitmap != null) {
            if (gVar.f421072y == null) {
                int i16 = gVar.f421058k;
                if (i16 == 90 || i16 == 270) {
                    gVar.f421071x = x.s0(bitmap, 360 - i16);
                } else if (i16 == 180) {
                    gVar.f421071x = x.s0(bitmap, 180.0f);
                }
                Bitmap bitmap2 = gVar.f421071x;
                Point point = gVar.f421069v;
                gVar.f421071x = Bitmap.createScaledBitmap(bitmap2, point.x, point.y, true);
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(gVar.f421071x.getRowBytes() * gVar.f421071x.getHeight());
                byteBufferAllocateDirect.position(0);
                gVar.f421071x.copyPixelsToBuffer(byteBufferAllocateDirect);
                byteBufferAllocateDirect.position(0);
                gVar.f421072y = new byte[byteBufferAllocateDirect.remaining()];
                byteBufferAllocateDirect.get(gVar.f421072y);
            }
            byte[] bArr2 = gVar.f421072y;
            Point point2 = gVar.f421069v;
            SightVideoJNI.blendYuvFrame(bArr, bArr2, point2.x, point2.y);
        }
        o oVar2 = gVar.f421050c;
        if (oVar2 != null) {
            Point point3 = gVar.f421069v;
            int i17 = point3.x;
            int i18 = point3.y;
            int iE = gVar.f421049b.e();
            if (bArr != null) {
                MP4MuxerJNI.writeYuvDataForSegmentLock(bArr, i17, i18, oVar2.f421121d, oVar2.f421122e, iE, oVar2.f421119b, oVar2.f421120c);
                oVar2.f421123f++;
            } else {
                oVar2.getClass();
            }
        }
        w63.x.f389385d.o(bArr);
        if (!z16 || (oVar = gVar.f421050c) == null || (nVar = oVar.f421118a) == null) {
            return;
        }
        nVar.f421116g = true;
    }
}
