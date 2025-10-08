package al;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f4120d;

    public e(g gVar) {
        this.f4120d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f4120d;
        gVar.f4126f = new byte[gVar.f4123c];
        while (gVar.f4127g) {
            int i16 = gVar.f4121a.read(gVar.f4126f, 0, gVar.f4123c);
            if (i16 > 0) {
                f fVar = gVar.f4128h;
                byte[] bArr = gVar.f4126f;
                d dVar = ((b) fVar).f4107a;
                synchronized (dVar.f4112e) {
                    y91.e eVar = dVar.f4109b;
                    if (eVar != null) {
                        try {
                            if (!eVar.a(false, bArr, i16)) {
                                m2.e("MicroMsg.RecorderPcm", "encode pcm fail!", null);
                            }
                        } catch (Exception e16) {
                            m2.o("MicroMsg.RecorderPcm", "", e16);
                        }
                    }
                }
            }
        }
    }
}
