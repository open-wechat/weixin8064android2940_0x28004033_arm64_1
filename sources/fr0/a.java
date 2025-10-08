package fr0;

import com.tencent.maas.camerafun.MJVideoFrame;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f232890d;

    /* renamed from: e */
    public final /* synthetic */ Continuation f232891e;

    public a(b bVar, Continuation continuation) {
        this.f232890d = bVar;
        this.f232891e = continuation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f232890d.f232895g == null) {
            m2.e("ByteBufferVideoFrameSender", "captureFrame: imageReader is null", null);
            this.f232891e.resumeWith(Result.m311constructorimpl(null));
        } else {
            Continuation continuation = this.f232891e;
            MJVideoFrame mJVideoFrame = this.f232890d.f232893e;
            continuation.resumeWith(Result.m311constructorimpl(mJVideoFrame != null ? new MJVideoFrame(mJVideoFrame.getWidth(), mJVideoFrame.getHeight(), mJVideoFrame.getRowStride(), mJVideoFrame.getPixelStride(), mJVideoFrame.getBuffer().duplicate(), mJVideoFrame.getFrameCWAngle(), mJVideoFrame.getTimestamp()) : null));
        }
    }
}
