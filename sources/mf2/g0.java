package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class g0 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ FinderMemberSearchUI f304781a;

    public g0(FinderMemberSearchUI finderMemberSearchUI) {
        this.f304781a = finderMemberSearchUI;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        FinderMemberSearchUI finderMemberSearchUI = this.f304781a;
        String str = finderMemberSearchUI.A;
        String str2 = finderMemberSearchUI.B;
        finderMemberSearchUI.getClass();
        m2.j("Finder.FinderMemberSearchUI", "requestLoadMore CgiGetFinderSearchMemberZone " + str + ' ' + str2, null);
        if (!(str2.length() == 0)) {
            if (!(str.length() == 0)) {
                kotlinx.coroutines.l.d(finderMemberSearchUI.getLifecycleAsyncScope(), null, null, new l0(finderMemberSearchUI, str, str2, null), 3, null);
            }
        }
        return true;
    }
}
