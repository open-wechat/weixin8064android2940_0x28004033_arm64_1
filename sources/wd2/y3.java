package wd2;

import android.os.Looper;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f391197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(e4 e4Var) {
        super(0);
        this.f391197d = e4Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("onFinderBackground: preloadCount=");
        e4 e4Var = this.f391197d;
        sb6.append(e4Var.f390847d.size());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePlayerFactory", sb6.toString(), null);
        e4Var.f390848e = false;
        Looper.getMainLooper().getQueue().removeIdleHandler(e4Var.f390850g);
        List list = e4Var.f390847d;
        kotlin.jvm.internal.o.f(list, "access$getPreloadPlayer$p(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((yh0.c) it.next()).x();
        }
        list.clear();
        return oh5.f0.f319900a;
    }
}
