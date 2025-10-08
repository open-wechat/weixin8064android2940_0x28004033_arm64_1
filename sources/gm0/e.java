package gm0;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d0 f254338d;

    public e(d0 d0Var) {
        this.f254338d = d0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = this.f254338d;
        d0Var.getClass();
        m2.j("MicroMsg.MediaCodecAACCodec", "mixMusic onDecodeEnd delay check, isPostEncodeEnd:" + d0Var.f254336v + ", mixCount:" + d0Var.f254337w + ", decodeMusicFrameCount:" + d0Var.f254331q, null);
        if (d0Var.f254336v) {
            return;
        }
        boolean z16 = x8.f182599a;
        d0Var.h(new byte[0], SystemClock.elapsedRealtime(), true);
    }
}
