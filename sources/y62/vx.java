package y62;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import com.tencent.mm.live.core.mini.LiveTRTCForegroundService;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class vx extends d72.b implements com.tencent.mm.app.l2 {

    /* renamed from: m, reason: collision with root package name */
    public String f432025m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f432026n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432025m = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N3() {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.vx.N3():void");
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        N3();
        com.tencent.mm.sdk.platformtools.m2.j("AnchorForegroundServiceController", "onAppBackground: " + str, null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        boolean z16;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorForegroundServiceController", "unBindForegroundServiceIfNeed, isBindForegroundService:" + this.f432026n, null);
        if (this.f432026n) {
            try {
                Intent intent = new Intent();
                intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, LiveTRTCForegroundService.class);
                com.tencent.mm.sdk.platformtools.a3.f181960a.stopService(intent);
                z16 = true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("AnchorForegroundServiceController", e16, "unBind foreground service error: %s", e16.getMessage());
                z16 = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("AnchorForegroundServiceController", "unBindForegroundServiceIfNeed res: " + z16, null);
            if (z16) {
                this.f432026n = false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("AnchorForegroundServiceController", "onAppForeground: " + str, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        super.onLiveActivate();
        com.tencent.mm.app.x.INSTANCE.a(this);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        com.tencent.mm.app.x.INSTANCE.p(this);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        Context context = pluginLayout.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        String name = activity != null ? activity.getClass().getName() : null;
        if (name == null) {
            name = "";
        }
        this.f432025m = name;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorForegroundServiceController", "bind actName: " + this.f432025m, null);
    }
}
