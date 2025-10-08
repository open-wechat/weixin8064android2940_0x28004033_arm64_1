package tn;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes8.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f365942d;

    public i(long j16) {
        this.f365942d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16 = this.f365942d / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        m2.s("MicroMsg.CameraCompat", "openCameraErrOkay: deltaMin=" + j16, null);
        Throwable th6 = new Throwable();
        String[] strArr = new String[2];
        strArr[0] = String.valueOf(j16);
        strArr[1] = n.f365950a.c() ? "1" : "0";
        zn.a.a(1, "openCameraErrOkay", th6, null, strArr);
    }
}
