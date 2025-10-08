package v52;

import com.tencent.mm.autogen.events.FinderLiveSwipeToNextEvent;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.u7;

/* loaded from: classes3.dex */
public final class r3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f378632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f378634f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSwipeToNextEvent f378635g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f378636h;

    public r3(ArrayList arrayList, FinderLiveViewCallback finderLiveViewCallback, int i16, FinderLiveSwipeToNextEvent finderLiveSwipeToNextEvent, long j16) {
        this.f378632d = arrayList;
        this.f378633e = finderLiveViewCallback;
        this.f378634f = i16;
        this.f378635g = finderLiveSwipeToNextEvent;
        this.f378636h = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f378632d;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((xd2.m) it.next()).f422690d.f64551s == this.f378636h) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        FinderLiveViewCallback finderLiveViewCallback = this.f378633e;
        if (i16 >= 0) {
            FinderLiveViewCallback.f(finderLiveViewCallback, i16, arrayList);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "LiveSwipeToNextListener: newCurIndex=" + i16 + ", curIndex=" + this.f378634f, null);
        String str = this.f378635g.f51643g.f212414b;
        kotlin.jvm.internal.o.d(str);
        String str2 = wk5.n0.K(str) ^ true ? str : null;
        if (str2 != null) {
            u7.g(finderLiveViewCallback.f105652q.getContext(), str2);
        }
    }
}
