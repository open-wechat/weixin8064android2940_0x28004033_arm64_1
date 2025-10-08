package dl2;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import pp2.f5;
import pp2.xa;
import tw4.t4;
import wq4.u92;

/* loaded from: classes.dex */
public final class h implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f214839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa f214840e;

    public h(BaseFinderFeed baseFinderFeed, xa xaVar) {
        this.f214839d = baseFinderFeed;
        this.f214840e = xaVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            ((f5) n0.c(f5.class)).getClass();
            k32.z zVar = k32.z.f286074e;
            BaseFinderFeed baseFinderFeed = this.f214839d;
            zVar.t(baseFinderFeed.getFeedObject().getId(), baseFinderFeed.getFeedObject().getFeedObject(), baseFinderFeed.getFeedObject().getObjectNonceId(), u92.CloseComment, this.f214840e);
        }
    }
}
