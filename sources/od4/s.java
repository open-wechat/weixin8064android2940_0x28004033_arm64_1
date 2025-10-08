package od4;

import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class s implements Runnable {
    public s(OpenGlRender openGlRender) {
    }

    @Override // java.lang.Runnable
    public void run() {
        td4.e eVarB = td4.e.b();
        eVarB.getClass();
        try {
            if (eVarB.f363756c != null) {
                lm0.c cVar = eVarB.f363755b;
                if (cVar != null) {
                    cVar.close();
                }
                eVarB.f363756c.release();
                eVarB.f363756c = null;
                m2.j("MicroMsg.VoipHardDecodeUtil", "uninit surface texture", null);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.VoipHardDecodeUtil", e16, "uninitSurfaceTexture error", new Object[0]);
        }
        int i16 = OpenGlRender.B;
        m2.j("OpenGlRender", "releaseSurfaceTexture call finish", null);
        Object obj = OpenGlRender.E;
        synchronized (obj) {
            try {
                obj.notifyAll();
            } catch (Exception e17) {
                int i17 = OpenGlRender.B;
                m2.n("OpenGlRender", e17, "", new Object[0]);
            }
        }
    }
}
