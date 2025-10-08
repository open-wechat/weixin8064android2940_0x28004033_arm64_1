package v52;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveUninterestedEvent;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import qb2.nc;
import tw4.u7;

/* loaded from: classes3.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveUninterestedEvent f378673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378674e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(FinderLiveUninterestedEvent finderLiveUninterestedEvent, FinderLiveViewCallback finderLiveViewCallback) {
        super(0);
        this.f378673d = finderLiveUninterestedEvent;
        this.f378674e = finderLiveViewCallback;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.n nVar;
        ArrayList arrayList;
        xd2.n nVar2;
        long j16 = this.f378673d.f51646g.f212696a;
        androidx.recyclerview.widget.c2 adapter = this.f378674e.f105652q.getAdapter();
        s1 s1Var = adapter instanceof s1 ? (s1) adapter : null;
        if (s1Var != null && (nVar = s1Var.f378641e) != null && (arrayList = nVar.f422709e) != null) {
            FinderLiveViewCallback finderLiveViewCallback = this.f378674e;
            FinderLiveUninterestedEvent finderLiveUninterestedEvent = this.f378673d;
            synchronized (arrayList) {
                kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                f0Var.f292775d = -1;
                int i16 = 0;
                for (Object obj : arrayList) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    if (((xd2.m) obj).f422690d.f64551s == j16) {
                        f0Var.f292775d = i16;
                    }
                    i16 = i17;
                }
                if (f0Var.f292775d != -1) {
                    androidx.recyclerview.widget.c2 adapter2 = finderLiveViewCallback.f105652q.getAdapter();
                    if ((adapter2 != null ? adapter2.getItemCount() : 0) <= 1 || f0Var.f292775d >= arrayList.size()) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "FinderLiveUninterestedEvent: finish directly", null);
                        tb2.e eVar = tb2.e.f363001m;
                        zd2.v0 v0Var = eVar != null ? (zd2.v0) eVar.a(zd2.v0.class) : null;
                        if (v0Var != null) {
                            v0Var.E1 = false;
                        }
                        MMActivity mMActivity = finderLiveViewCallback.f105644f;
                        u7.m(mMActivity, mMActivity.getResources().getString(R.string.ea6));
                        finderLiveViewCallback.f105644f.finish();
                    } else {
                        Integer numValueOf = (finderLiveViewCallback.f105646h == null || (nVar2 = nc.D) == null) ? null : Integer.valueOf(nVar2.d());
                        int i18 = f0Var.f292775d;
                        if (numValueOf != null && numValueOf.intValue() == i18) {
                            finderLiveViewCallback.u(f0Var.f292775d + 1, 400);
                            finderLiveViewCallback.f105652q.postDelayed(new t3(arrayList, finderLiveViewCallback, f0Var, finderLiveUninterestedEvent, j16), 450L);
                        } else {
                            FinderLiveViewCallback.f(finderLiveViewCallback, f0Var.f292775d, arrayList);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "FinderLiveUninterestedEvent: remove feedId=" + j16 + ", curIndex=" + f0Var.f292775d + ", flowCurPos=" + numValueOf + ", isUserAction=" + finderLiveUninterestedEvent.f51646g.f212697b, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
