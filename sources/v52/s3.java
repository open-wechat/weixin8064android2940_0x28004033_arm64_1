package v52;

import com.tencent.mm.autogen.events.FinderLiveSwipeToNextEvent;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import java.util.ArrayList;
import java.util.Iterator;
import qb2.nc;
import tw4.u7;

/* loaded from: classes3.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSwipeToNextEvent f378649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378650e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(FinderLiveSwipeToNextEvent finderLiveSwipeToNextEvent, FinderLiveViewCallback finderLiveViewCallback) {
        super(0);
        this.f378649d = finderLiveSwipeToNextEvent;
        this.f378650e = finderLiveViewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.n nVar;
        ArrayList arrayList;
        int i16;
        xd2.n nVar2;
        com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveViewCallback", "LiveSwipeToNextListener: event feedId " + this.f378649d.f51643g.f212413a + " hint " + this.f378649d.f51643g.f212414b, null);
        long j16 = this.f378649d.f51643g.f212413a;
        androidx.recyclerview.widget.c2 adapter = this.f378650e.f105652q.getAdapter();
        s1 s1Var = adapter instanceof s1 ? (s1) adapter : null;
        if (s1Var != null && (nVar = s1Var.f378641e) != null && (arrayList = nVar.f422709e) != null) {
            FinderLiveSwipeToNextEvent finderLiveSwipeToNextEvent = this.f378649d;
            FinderLiveViewCallback finderLiveViewCallback = this.f378650e;
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (((xd2.m) it.next()).f422690d.f64551s == j16) {
                        i16 = i17;
                        break;
                    }
                    i17++;
                }
                if (i16 != -1) {
                    if (i16 >= arrayList.size()) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "LiveSwipeToNextListener: finish directly", null);
                        tb2.e eVar = tb2.e.f363001m;
                        zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
                        if (v0Var != null) {
                            v0Var.E1 = false;
                        }
                        String str = finderLiveSwipeToNextEvent.f51643g.f212414b;
                        kotlin.jvm.internal.o.d(str);
                        String str2 = wk5.n0.K(str) ^ true ? str : null;
                        if (str2 != null) {
                            u7.g(finderLiveViewCallback.f105652q.getContext(), str2);
                        }
                        finderLiveViewCallback.f105644f.finish();
                    } else {
                        Integer numValueOf = (finderLiveViewCallback.f105646h == null || (nVar2 = nc.D) == null) ? null : Integer.valueOf(nVar2.d());
                        if (numValueOf != null && numValueOf.intValue() == i16) {
                            finderLiveViewCallback.u(i16 + 1, 400);
                            finderLiveViewCallback.f105652q.postDelayed(new r3(arrayList, finderLiveViewCallback, i16, finderLiveSwipeToNextEvent, j16), 450L);
                        } else {
                            FinderLiveViewCallback.f(finderLiveViewCallback, i16, arrayList);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "LiveSwipeToNextListener: remove feedId=" + j16 + ", curIndex=" + i16 + ", flowCurPos=" + numValueOf + ", hint=" + finderLiveSwipeToNextEvent.f51643g.f212414b, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
