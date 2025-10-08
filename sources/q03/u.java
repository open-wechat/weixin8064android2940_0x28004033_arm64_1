package q03;

import android.view.PixelCopy;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes4.dex */
public final class u implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f332086a;

    public u(CountDownLatch countDownLatch) {
        this.f332086a = countDownLatch;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i16) {
        if (i16 == 0) {
            m2.j("MicroMsg.SnapShotUtilKt", "PixelCopy success", null);
        } else {
            m2.e("MicroMsg.SnapShotUtilKt", "PixelCopy failed with error code " + i16, null);
        }
        this.f332086a.countDown();
    }
}
