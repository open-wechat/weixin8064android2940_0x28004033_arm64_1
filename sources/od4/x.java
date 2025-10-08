package od4;

import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenGlRender f318853d;

    public x(OpenGlRender openGlRender) {
        this.f318853d = openGlRender;
    }

    @Override // java.lang.Runnable
    public void run() {
        OpenGlRender openGlRender = this.f318853d;
        openGlRender.f167023m.e();
        openGlRender.A = false;
        openGlRender.f167017g = null;
        openGlRender.f167018h = null;
        int i16 = OpenGlRender.B;
        m2.j("OpenGlRender", "detach finish", null);
    }
}
