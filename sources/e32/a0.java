package e32;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import pp2.f5;
import pp2.xa;
import tw4.t4;

/* loaded from: classes2.dex */
public final class a0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f218133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f218134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xa f218135f;

    public a0(BaseFinderFeed baseFinderFeed, boolean z16, xa xaVar) {
        this.f218133d = baseFinderFeed;
        this.f218134e = z16;
        this.f218135f = xaVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            k32.z zVar = k32.z.f286074e;
            BaseFinderFeed baseFinderFeed = this.f218133d;
            zVar.s(baseFinderFeed.getItemId(), baseFinderFeed.getFeedObject().getObjectNonceId(), this.f218134e, this.f218135f);
        }
    }
}
