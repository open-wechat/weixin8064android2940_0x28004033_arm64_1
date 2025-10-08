package od4;

import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenGlRender f318854d;

    public y(OpenGlRender openGlRender) {
        this.f318854d = openGlRender;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f318854d.f167036z) {
            int i16 = OpenGlRender.B;
            m2.j("OpenGlRender", "attachGLContext", null);
            this.f318854d.f167036z = !r0.f167023m.a();
            OpenGlRender openGlRender = this.f318854d;
            openGlRender.f167017g = null;
            openGlRender.f167018h = null;
            m2.j("OpenGlRender", "attach finish", null);
        }
        Object obj = OpenGlRender.D;
        synchronized (obj) {
            try {
                obj.notifyAll();
            } catch (Exception e16) {
                int i17 = OpenGlRender.B;
                m2.n("OpenGlRender", e16, "", new Object[0]);
            }
        }
    }
}
