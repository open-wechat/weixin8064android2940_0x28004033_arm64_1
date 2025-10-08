package w63;

import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f f389234d;

    /* renamed from: e */
    public final /* synthetic */ g f389235e;

    public e(g gVar, f fVar) {
        this.f389235e = gVar;
        this.f389234d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f389235e;
        m2.j("MicroMsg.FrameBufProcessor", "process srcWidth %d srcHeight %d targetWidth %d targetHeight %d bufIndex: %d", Integer.valueOf(gVar.f389245d), Integer.valueOf(gVar.f389246e), Integer.valueOf(gVar.f389247f), Integer.valueOf(gVar.f389248g), Integer.valueOf(gVar.f389244c));
        int i16 = gVar.f389249h;
        if (i16 == 21 || i16 == 2130706688) {
            SightVideoJNI.NV21ToYUV420XXAndScaleRotate(gVar.f389242a, gVar.f389243b, gVar.f389245d, gVar.f389246e, gVar.f389247f, gVar.f389248g, 1, gVar.f389253l, gVar.f389250i, gVar.f389252k, gVar.f389251j);
        } else if (i16 == 19) {
            SightVideoJNI.NV21ToYUV420XXAndScaleRotate(gVar.f389242a, gVar.f389243b, gVar.f389245d, gVar.f389246e, gVar.f389247f, gVar.f389248g, 2, gVar.f389253l, gVar.f389250i, gVar.f389252k, gVar.f389251j);
        }
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        int length = gVar.f389242a.length;
        int length2 = gVar.f389243b.length;
        b bVar = (b) this.f389234d;
        bVar.f389192a.f389228e.post(new a(bVar, gVar));
        x.f389385d.o(gVar.f389242a);
    }
}
