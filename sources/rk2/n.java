package rk2;

import com.tencent.mm.plugin.finder.search.eventsearch.FinderActivitySearchLoader;
import com.tencent.mm.plugin.finder.search.ui.FinderSearchBaseUI;
import s65.q3;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f346765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderSearchBaseUI f346766e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f346767f;

    public n(int i16, FinderSearchBaseUI finderSearchBaseUI, int i17) {
        this.f346765d = i16;
        this.f346766e = finderSearchBaseUI;
        this.f346767f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f346767f;
        FinderSearchBaseUI finderSearchBaseUI = this.f346766e;
        int i17 = this.f346765d;
        if (i17 == 0) {
            finderSearchBaseUI.V6().N(i16);
            return;
        }
        q3 q3Var = new q3(1);
        q3Var.f352593f = ((FinderActivitySearchLoader) finderSearchBaseUI.T6()).f118239e == 1;
        int i18 = i16 - i17;
        q3Var.f352594g = i18 <= 0;
        q3Var.f352595h = i18;
        finderSearchBaseUI.V6().onPreFinishLoadMoreSmooth(q3Var);
    }
}
