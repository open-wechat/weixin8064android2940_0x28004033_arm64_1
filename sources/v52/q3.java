package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;

/* loaded from: classes3.dex */
public final class q3 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n, reason: collision with root package name */
    public final int f378617n;

    public q3(FinderLiveViewCallback finderLiveViewCallback, int i16) {
        super(finderLiveViewCallback.f105652q.getContext());
        this.f378617n = i16;
    }

    @Override // androidx.recyclerview.widget.l1
    public int g(int i16, int i17, int i18, int i19, int i26) {
        int iG = super.g(i16, i17, i18, i19, i26);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "scroll calculateDtToFit : " + iG, null);
        if (iG > 0) {
            int i27 = FinderLiveLayoutManager.E;
            return iG - FinderLiveLayoutManager.E;
        }
        int i28 = FinderLiveLayoutManager.E;
        return iG + FinderLiveLayoutManager.E;
    }

    @Override // androidx.recyclerview.widget.l1
    public int k(int i16) {
        int i17 = this.f378617n;
        return i17 > 0 ? i17 : super.k(i16);
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        int i17 = this.f378617n;
        return i17 > 0 ? i17 : super.l(i16);
    }
}
