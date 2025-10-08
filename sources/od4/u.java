package od4;

import com.tencent.mm.plugin.voip.video.OpenGlRender;
import java.util.concurrent.CountDownLatch;
import wm4.k4;

/* loaded from: classes13.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f318846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f318848f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f318849g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ OpenGlRender f318850h;

    public u(OpenGlRender openGlRender, int i16, int i17, int i18, CountDownLatch countDownLatch) {
        this.f318850h = openGlRender;
        this.f318846d = i16;
        this.f318847e = i17;
        this.f318848f = i18;
        this.f318849g = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        OpenGlRender openGlRender = this.f318850h;
        int i16 = openGlRender.f167026p;
        int i17 = this.f318847e;
        int i18 = this.f318846d;
        if (i18 != i16 || i17 != openGlRender.f167027q) {
            openGlRender.f167024n.K(i18, i17);
            openGlRender.f167026p = i18;
            openGlRender.f167027q = i17;
        }
        k4 k4Var = openGlRender.f167024n;
        byte[] bArr = openGlRender.f167025o;
        k4Var.y(bArr, this.f318846d, this.f318847e, bArr, 5, this.f318848f);
        this.f318849g.countDown();
    }
}
