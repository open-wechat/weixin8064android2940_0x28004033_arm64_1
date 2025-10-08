package od4;

import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenGlRender f318852d;

    public w(OpenGlRender openGlRender) {
        this.f318852d = openGlRender;
    }

    @Override // java.lang.Runnable
    public void run() {
        OpenGlRender openGlRender = this.f318852d;
        if (openGlRender.A) {
            openGlRender.f167023m.e();
            OpenGlRender openGlRender2 = this.f318852d;
            openGlRender2.A = false;
            openGlRender2.f167017g = null;
            openGlRender2.f167018h = null;
            int i16 = OpenGlRender.B;
            m2.j("OpenGlRender", "detach finish", null);
        }
        Object obj = OpenGlRender.C;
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
