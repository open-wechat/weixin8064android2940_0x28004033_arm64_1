package y62;

import android.content.Intent;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.v61;

/* loaded from: classes3.dex */
public final class o8 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f431398m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431398m = "Finder.LifeCycleLogController";
    }

    @Override // d72.e
    public void L1(boolean z16, int i16) {
        J3(this.f431398m, "keyboardChange show:" + z16 + ", height:" + i16);
    }

    @Override // d72.e
    public void onActivityResult(int i16, int i17, Intent intent) {
        J3(this.f431398m, "onActivityResult requestCode:" + i16 + ", resultCode:" + i17);
    }

    @Override // d72.e
    public boolean onBackPress() {
        J3(this.f431398m, "onBackPress");
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onFloatMode() {
        J3(this.f431398m, "onFloatMode");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        J3(this.f431398m, "onLiveActivate");
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        J3(this.f431398m, "onLiveDeactivate");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        J3(this.f431398m, "onLiveEnd");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLivePause() {
        J3(this.f431398m, "onLivePause");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveResume() {
        J3(this.f431398m, "onLiveResume");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        J3(this.f431398m, "onLiveStart");
    }

    @Override // d72.e
    public void onNewIntent(Intent intent) {
        J3(this.f431398m, "onNewIntent");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onNormalMode() {
        J3(this.f431398m, "onNormalMode");
    }

    @Override // d72.e
    public boolean onSwipeBack() {
        J3(this.f431398m, "onSwipeBack");
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        J3(this.f431398m, "onViewMount pluginLayout:" + pluginLayout.hashCode());
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        J3(this.f431398m, "onViewUnmount pluginLayout:" + pluginLayout.hashCode());
    }

    @Override // d72.e
    public void pause() {
        J3(this.f431398m, "pause");
    }

    @Override // d72.e
    public void resume() {
        J3(this.f431398m, "resume");
    }
}
