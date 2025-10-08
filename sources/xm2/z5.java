package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes14.dex */
public final class z5 implements s64.u {

    /* renamed from: a */
    public final /* synthetic */ FinderThumbPlayerProxy f425319a;

    /* renamed from: b */
    public final /* synthetic */ int f425320b;

    /* renamed from: c */
    public final /* synthetic */ b6 f425321c;

    /* renamed from: d */
    public final /* synthetic */ CountDownLatch f425322d;

    public z5(FinderThumbPlayerProxy finderThumbPlayerProxy, int i16, b6 b6Var, CountDownLatch countDownLatch) {
        this.f425319a = finderThumbPlayerProxy;
        this.f425320b = i16;
        this.f425321c = b6Var;
        this.f425322d = countDownLatch;
    }

    @Override // s64.u
    public void a(int i16) {
        b6 b6Var = this.f425321c;
        int i17 = this.f425320b;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f425319a;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.s(finderThumbPlayerProxy.getFTPPTag(), "requestedResource taskId:" + i17 + " requestVideoData fail, ret:" + i16 + ' ' + this, null);
            b6Var.c(false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(finderThumbPlayerProxy.getFTPPTag(), "requestedResource taskId:" + i17 + " requestVideoData success, ret:" + i16 + ' ' + this, null);
            b6Var.c(true);
        }
        this.f425322d.countDown();
    }
}
