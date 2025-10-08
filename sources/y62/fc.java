package y62;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.Set;
import wq4.v61;

/* loaded from: classes3.dex */
public final class fc extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public a62.d f430630m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onFloatMode() {
        super.onFloatMode();
        int iB = ld2.h0.f297651a.b();
        Set set = ld2.h0.f297661k;
        synchronized (set) {
            set.add(Integer.valueOf(iB));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSlideStatusReport", "onFloatMode offsetPos=" + iB + " size=" + set.size(), null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentBottomTipController", "onLiveDeactivate!", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentBottomTipController", "onLiveStart", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentBottomTipController", "onViewMount", null);
        this.f430630m = new a62.d((ViewGroup) F3(R.id.bxe));
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentBottomTipController", "onViewUnmount", null);
        a62.d dVar = this.f430630m;
        if (dVar != null) {
            dVar.f1401b.clear();
            a62.f fVar = dVar.f1402c;
            if (fVar != null) {
                fVar.a();
            }
            dVar.f1400a = null;
        }
        this.f430630m = null;
    }
}
