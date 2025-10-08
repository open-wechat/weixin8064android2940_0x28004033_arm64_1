package xm2;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes14.dex */
public final class l6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f425038d;

    public l6(kotlin.jvm.internal.h0 h0Var) {
        this.f425038d = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CdnLogic.markVideoBufferingStatus((String) this.f425038d.f292782d, 2);
    }
}
