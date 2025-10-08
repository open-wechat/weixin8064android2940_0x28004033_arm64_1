package v52;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.assist.d9;
import com.tencent.mm.plugin.finder.assist.w8;
import com.tencent.mm.plugin.finder.assist.y8;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import java.util.ArrayList;
import qb2.nc;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class l4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378561d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FeedUpdateEvent f378562e;

    public l4(FinderLiveViewCallback finderLiveViewCallback, FeedUpdateEvent feedUpdateEvent) {
        this.f378561d = finderLiveViewCallback;
        this.f378562e = feedUpdateEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jp1 jp1Var;
        ArrayList arrayList;
        FinderLiveViewCallback finderLiveViewCallback = this.f378561d;
        int i16 = finderLiveViewCallback.f105655t.f378680f;
        nc ncVar = nc.f334681a;
        xd2.n nVar = nc.D;
        int size = (nVar == null || (arrayList = nVar.f422709e) == null) ? 0 : arrayList.size();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "restartLive curPos:" + i16 + ",size:" + size + '!', null);
        if (i16 >= 0 && i16 < size) {
            FinderLiveLayoutManager finderLiveLayoutManager = finderLiveViewCallback.f105653r;
            if (finderLiveLayoutManager != null) {
                FinderLiveLayoutManager.Y(finderLiveLayoutManager, false, true, this.f378562e, 1, null);
            }
            zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
            if (x0Var == null || (jp1Var = x0Var.f444317q) == null) {
                return;
            }
            long j16 = jp1Var.getLong(0);
            d9 d9Var = d9.f96622a;
            String str = "RV_VISITOR_" + j16;
            w8 w8Var = y8.f97209a;
            d9.e(d9Var, str, y8.f97226r.f97187b, null, false, false, false, 60, null);
        }
    }
}
