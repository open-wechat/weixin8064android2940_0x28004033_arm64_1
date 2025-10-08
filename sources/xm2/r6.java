package xm2;

import android.os.HandlerThread;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import java.util.HashSet;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes14.dex */
public final class r6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f425150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f425151e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(FinderThumbPlayerProxy finderThumbPlayerProxy, String str) {
        super(0);
        this.f425150d = finderThumbPlayerProxy;
        this.f425151e = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet hashSet = FinderThumbPlayerProxy.R1;
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f425150d;
        finderThumbPlayerProxy.getClass();
        finderThumbPlayerProxy.getPlayer().release();
        FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) d05.u.f207372a.e(dz0.w6.class).a(FinderVideoRecycler.class);
        String finderVideoProxyHashcode = String.valueOf(finderThumbPlayerProxy.hashCode());
        finderVideoRecycler.getClass();
        kotlin.jvm.internal.o.g(finderVideoProxyHashcode, "finderVideoProxyHashcode");
        ConcurrentSkipListSet concurrentSkipListSet = finderVideoRecycler.f125678w;
        concurrentSkipListSet.remove(finderVideoProxyHashcode);
        StringBuilder sb6 = new StringBuilder("tryQuitHandlerThread proxy:");
        sb6.append(finderVideoProxyHashcode);
        sb6.append(" threadId:");
        HandlerThread handlerThread = finderVideoRecycler.f125677v;
        sb6.append(handlerThread != null ? Integer.valueOf(handlerThread.getThreadId()) : null);
        sb6.append(" count\uff1a");
        sb6.append(concurrentSkipListSet.size());
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", sb6.toString(), null);
        if (concurrentSkipListSet.size() == 0) {
            HandlerThread handlerThread2 = finderVideoRecycler.f125677v;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            finderVideoRecycler.f125677v = null;
        }
        finderThumbPlayerProxy.l(11);
        com.tencent.mm.sdk.platformtools.m2.j(finderThumbPlayerProxy.getFTPPTag(), this.f425151e + " onReleaseInternal releaseInternal  FinderThumbPlayerProxy " + finderThumbPlayerProxy.hashCode() + ' ' + FinderThumbPlayerProxy.i(finderThumbPlayerProxy), null);
        return oh5.f0.f319900a;
    }
}
