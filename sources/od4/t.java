package od4;

import com.tencent.mm.plugin.voip.video.OpenGlRender;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f318844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OpenGlRender f318845e;

    public t(OpenGlRender openGlRender, CountDownLatch countDownLatch) {
        this.f318845e = openGlRender;
        this.f318844d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        OpenGlRender openGlRender = this.f318845e;
        int i16 = openGlRender.f167026p;
        int i17 = openGlRender.f167027q;
        byte[] bArr = new byte[i16 * i17 * 2];
        openGlRender.f167025o = bArr;
        openGlRender.f167024n.y(bArr, i16, i17, bArr, 5, 0);
        this.f318844d.countDown();
    }
}
