package xm2;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes14.dex */
public final class h6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f424932d;

    public h6(String str) {
        this.f424932d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CdnLogic.markVideoBufferingStatus(this.f424932d, 1);
    }
}
