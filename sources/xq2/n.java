package xq2;

import com.tencent.pigeon.mega_video.MegaVideoFeedInfo;
import sf2.r1;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MegaVideoFeedInfo f427021d;

    /* renamed from: e */
    public final /* synthetic */ p f427022e;

    /* renamed from: f */
    public final /* synthetic */ long f427023f;

    public n(MegaVideoFeedInfo megaVideoFeedInfo, p pVar, long j16) {
        this.f427021d = megaVideoFeedInfo;
        this.f427022e = pVar;
        this.f427023f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r1 r1VarD = sq2.i.d(this.f427021d);
        if (r1VarD != null) {
            p.a(this.f427022e, r1VarD, (int) this.f427023f);
        }
    }
}
