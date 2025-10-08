package wd2;

import android.os.Looper;
import android.os.MessageQueue;
import java.util.List;

/* loaded from: classes13.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f390803d;

    /* renamed from: e */
    public final /* synthetic */ e4 f390804e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(String str, e4 e4Var) {
        super(0);
        this.f390803d = str;
        this.f390804e = e4Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("checkPreload: source=");
        sb6.append(this.f390803d);
        sb6.append(", isInFinder=");
        e4 e4Var = this.f390804e;
        sb6.append(e4Var.f390848e);
        sb6.append(", preloadPlayer.size=");
        List list = e4Var.f390847d;
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePlayerFactory", sb6.toString(), null);
        if (e4Var.f390848e && list.size() < 2) {
            MessageQueue queue = Looper.getMainLooper().getQueue();
            MessageQueue.IdleHandler idleHandler = e4Var.f390850g;
            queue.removeIdleHandler(idleHandler);
            Looper.getMainLooper().getQueue().addIdleHandler(idleHandler);
        }
        return oh5.f0.f319900a;
    }
}
