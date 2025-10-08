package nj4;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class s implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f311904a;

    public s(CountDownLatch countDownLatch) {
        this.f311904a = countDownLatch;
    }

    @Override // d30.y
    public final void a(Bitmap bitmap, byte[] bArr) {
        this.f311904a.countDown();
    }
}
