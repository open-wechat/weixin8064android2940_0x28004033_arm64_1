package xm2;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes14.dex */
public final class i6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f424967d;

    public i6(String str) {
        this.f424967d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CdnLogic.markVideoBufferingStatus(this.f424967d, 0);
    }
}
