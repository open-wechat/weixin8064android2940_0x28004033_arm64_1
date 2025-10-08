package wd2;

import com.tencent.mm.autogen.events.FinderLiveBgVisibleChangeEvent;
import com.tencent.mm.plugin.finder.live.viewmodel.component.FinderLiveExitAnimateOpUIC;
import dl.pb;

/* loaded from: classes3.dex */
public final class f implements z22.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveExitAnimateOpUIC f390865a;

    public f(FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC) {
        this.f390865a = finderLiveExitAnimateOpUIC;
    }

    public void a(boolean z16) {
        FinderLiveExitAnimateOpUIC finderLiveExitAnimateOpUIC = this.f390865a;
        com.tencent.mm.sdk.platformtools.m2.j(finderLiveExitAnimateOpUIC.f110543d, "onDragUp close=" + z16, null);
        finderLiveExitAnimateOpUIC.getActivity().getWindow().getDecorView().setBackgroundColor(-16777216);
        if (z16) {
            FinderLiveBgVisibleChangeEvent finderLiveBgVisibleChangeEvent = new FinderLiveBgVisibleChangeEvent();
            Boolean bool = Boolean.FALSE;
            pb pbVar = finderLiveBgVisibleChangeEvent.f51631g;
            pbVar.f213827a = bool;
            finderLiveExitAnimateOpUIC.getActivity().hashCode();
            pbVar.getClass();
            finderLiveBgVisibleChangeEvent.e();
            finderLiveExitAnimateOpUIC.f110553q = true;
        }
    }
}
