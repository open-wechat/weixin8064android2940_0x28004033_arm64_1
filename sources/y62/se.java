package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.v61;

/* loaded from: classes3.dex */
public final class se extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f431691m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431691m = "Finder.LiveFloatMsgDanmakuController";
    }

    public final void N3(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        boolean zG3 = ((zd2.b2) business(zd2.b2.class)).G3();
        com.tencent.mm.sdk.platformtools.m2.j(this.f431691m, "tryGetFloatMsgConfig: source=" + source + ", enablePostFloatMsg=" + zG3, null);
        if (zG3) {
            ld2.u.d(this, kotlinx.coroutines.p1.f293216c, null, new re(this, null), 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431691m, "onLiveActivate!", null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        com.tencent.mm.sdk.platformtools.m2.j(this.f431691m, "onLiveDeactivate!", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        boolean zY = ah0.v.y(v61Var != null ? (int) v61Var.getLong(42) : 0, 16);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431691m, "onLiveStart enableGetConfigImmediate:" + zY + '!', null);
        if (zY) {
            N3("onLiveStart");
        }
    }
}
