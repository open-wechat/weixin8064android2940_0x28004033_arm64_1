package xm2;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes14.dex */
public final class m6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f425060d;

    public m6(kotlin.jvm.internal.h0 h0Var) {
        this.f425060d = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CdnLogic.markVideoBufferingStatus((String) this.f425060d.f292782d, 3);
    }
}
