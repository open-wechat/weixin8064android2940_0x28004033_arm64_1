package v52;

import com.tencent.mm.autogen.events.FinderLiveSwitchEvent;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import dl.cc;
import java.util.HashMap;
import qb2.nc;

/* loaded from: classes3.dex */
public final class h4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f378501e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f378502f;

    public h4(FinderLiveViewCallback finderLiveViewCallback, long j16, String str) {
        this.f378500d = finderLiveViewCallback;
        this.f378501e = j16;
        this.f378502f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        xd2.n nVar;
        HashMap map;
        xd2.n nVar2;
        FinderLiveSwitchEvent finderLiveSwitchEvent = new FinderLiveSwitchEvent();
        t1 t1Var = this.f378500d.f105646h;
        int i16 = (t1Var == null || (nVar2 = nc.D) == null) ? 0 : nVar2.f422711g;
        cc ccVar = finderLiveSwitchEvent.f51644g;
        ccVar.f212484a = i16;
        String str2 = this.f378502f;
        if (i16 != 4 || t1Var == null || (nVar = nc.D) == null || (map = nVar.f422712h) == null || (str = (String) map.get(Long.valueOf(this.f378501e))) == null) {
            str = str2;
        }
        ccVar.f212485b = str;
        finderLiveSwitchEvent.e();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "notifyLiveSwitch data.liveId:" + ccVar.f212485b + ", liveId:" + str2 + ", source:" + ccVar.f212484a, null);
    }
}
