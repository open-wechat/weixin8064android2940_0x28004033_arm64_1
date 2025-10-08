package d72;

import android.content.Intent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f208525e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LiveRoomControllerStore liveRoomControllerStore, Intent intent) {
        super(0);
        this.f208524d = liveRoomControllerStore;
        this.f208525e = intent;
    }

    @Override // di5.a
    public Object invoke() {
        for (Object obj : this.f208524d.getControllers()) {
            e eVar = obj instanceof e ? (e) obj : null;
            if (eVar != null) {
                eVar.onNewIntent(this.f208525e);
            }
        }
        return oh5.f0.f319900a;
    }
}
