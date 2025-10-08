package v32;

import ah0.v;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes2.dex */
public final class a extends u42.c {

    /* renamed from: e, reason: collision with root package name */
    public final String f378001e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f378001e = "Finder.FinderFeedLogController";
    }

    @Override // u42.c
    public void C3() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onBind ");
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sb6.append(v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(this.f378001e, sb6.toString(), null);
    }

    @Override // u42.c
    public void D3() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onFocusFeedCenter ");
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sb6.append(v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(this.f378001e, sb6.toString(), null);
    }

    @Override // u42.c
    public void E3(List list) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onHotpatch ");
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sb6.append(v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(this.f378001e, sb6.toString(), null);
    }

    @Override // u42.c
    public void F3(View view, Intent intent) {
        kotlin.jvm.internal.o.g(view, "view");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onMediaClick ");
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sb6.append(v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(this.f378001e, sb6.toString(), null);
    }

    @Override // u42.c
    public void I3() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onUnFocusFeedCenter ");
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sb6.append(v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(this.f378001e, sb6.toString(), null);
    }

    @Override // u42.c
    public void J3(g42.f ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onVideoPause ");
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sb6.append(v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(this.f378001e, sb6.toString(), null);
    }

    @Override // u42.c
    public void K3(g42.f ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onVideoRealPlay ");
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sb6.append(v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(this.f378001e, sb6.toString(), null);
    }

    @Override // u42.c
    public void L3() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" onViewRecycled ");
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        sb6.append(v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        m2.j(this.f378001e, sb6.toString(), null);
    }
}
