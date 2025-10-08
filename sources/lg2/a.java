package lg2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.nearby.live.square.more.NearbyLiveMoreUI;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyLiveMoreUI f298079d;

    public a(NearbyLiveMoreUI nearbyLiveMoreUI) {
        this.f298079d = nearbyLiveMoreUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f298079d.finish();
        return true;
    }
}
