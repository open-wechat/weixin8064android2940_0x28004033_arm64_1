package x72;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import ld2.u;
import qb2.cd;
import zd2.c6;

/* loaded from: classes3.dex */
public final class h extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f421206m;

    /* renamed from: n, reason: collision with root package name */
    public ViewGroup f421207n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f421208o;

    /* renamed from: p, reason: collision with root package name */
    public int f421209p;

    /* renamed from: q, reason: collision with root package name */
    public final e4 f421210q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f421211r;

    /* renamed from: s, reason: collision with root package name */
    public View f421212s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f421206m = "FlashSaleBubbleController";
        this.f421210q = new e4("FlashSaleBubble::Timer", (d4) new g(this), true);
    }

    public final void N3() {
        cd cdVar = ((c6) business(c6.class)).Y;
        if (cdVar != null) {
            u.p(this, null, null, new c(this, cdVar, null), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        View viewF3 = F3(R.id.exy);
        ViewGroup viewGroup = viewF3 instanceof ViewGroup ? (ViewGroup) viewF3 : null;
        this.f421207n = viewGroup;
        this.f421208o = viewGroup != null ? (ImageView) viewGroup.findViewById(R.id.f41516g85) : null;
        ViewGroup viewGroup2 = this.f421207n;
        this.f421212s = viewGroup2 != null ? viewGroup2.findViewById(R.id.f41514g83) : null;
        ViewGroup viewGroup3 = this.f421207n;
        this.f421211r = viewGroup3 != null ? (TextView) viewGroup3.findViewById(R.id.cjn) : null;
        View view = this.f421212s;
        if (view != null) {
            view.setOnClickListener(new a(this));
        }
        ViewGroup viewGroup4 = this.f421207n;
        boolean z16 = false;
        if (viewGroup4 != null && viewGroup4.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        N3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f421210q.d();
        this.f421207n = null;
        this.f421208o = null;
        this.f421212s = null;
        this.f421211r = null;
    }
}
