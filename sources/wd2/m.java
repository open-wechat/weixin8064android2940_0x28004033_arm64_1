package wd2;

import com.tencent.mm.autogen.events.FinderLiveCloseEvent;
import com.tencent.mm.autogen.events.FinderLiveFinishEvent;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;
import dl.qb;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveExitAnimateOpUIC f390958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC) {
        super(0);
        this.f390958d = finderLiveExitAnimateOpUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC = this.f390958d;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveExitAnimateOpUIC.f110543d, "toggleExitAnimation end", null);
        FinderLiveFinishEvent finderLiveFinishEvent = new FinderLiveFinishEvent();
        int iHashCode = finderLiveExitAnimateOpUIC.getActivity().hashCode();
        qb qbVar = finderLiveFinishEvent.f51632g;
        qbVar.f213908a = iHashCode;
        qbVar.f213909b = Boolean.FALSE;
        finderLiveFinishEvent.e();
        finderLiveExitAnimateOpUIC.f110544e = true;
        new FinderLiveCloseEvent().e();
        return oh5.f0.f319900a;
    }
}
