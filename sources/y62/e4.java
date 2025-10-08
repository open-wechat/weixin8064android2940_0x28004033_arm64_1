package y62;

import android.content.Intent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes.dex */
public final class e4 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public kotlinx.coroutines.q2 f430512m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f430513n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderGestureEffectAnchorEnableController", "#setEnable=" + this.f430513n, null);
        if (z16 != this.f430513n) {
            this.f430513n = z16;
            if (z16) {
                this.f430512m = ld2.u.d(this, null, null, new c4(this, null), 3, null);
            } else {
                ld2.u.d(this, null, null, new d4(this, null), 3, null);
            }
        }
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (1003 == i16 && i17 == -1) {
            N3(u4.f431880n.c(getStore().getLiveRoomData()));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        N3(u4.f431880n.c(getStore().getLiveRoomData()));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
    }
}
