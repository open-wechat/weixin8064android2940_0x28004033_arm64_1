package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class fs extends d72.b {

    /* renamed from: m */
    public final String f430666m;

    /* renamed from: n */
    public String f430667n;

    /* renamed from: o */
    public final oh5.g f430668o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430666m = "LiveShopWeAppController";
        this.f430667n = "";
        this.f430668o = oh5.h.a(new es(this));
    }

    public final void N3(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        if (kotlin.jvm.internal.o.b(this.f430667n, appId)) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f430666m, "appId:" + appId + " is same, return", null);
            return;
        }
        boolean z16 = this.f430667n.length() > 0;
        oh5.g gVar = this.f430668o;
        if (z16) {
            ((t51.s) ((yr.b4) bv4.n0.c(yr.b4.class))).fa(this.f430667n, (ds) ((oh5.n) gVar).getValue());
        }
        this.f430667n = appId;
        if (appId.length() > 0) {
            ((t51.s) ((yr.b4) bv4.n0.c(yr.b4.class))).aa(appId, (ds) ((oh5.n) gVar).getValue());
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f430666m, "onViewUnmount, resetListener", null);
        N3("");
    }
}
