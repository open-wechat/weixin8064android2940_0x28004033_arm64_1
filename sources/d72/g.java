package d72;

import android.content.Intent;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208519d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f208520e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f208521f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f208522g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(LiveRoomControllerStore liveRoomControllerStore, int i16, int i17, Intent intent) {
        super(0);
        this.f208519d = liveRoomControllerStore;
        this.f208520e = i16;
        this.f208521f = i17;
        this.f208522g = intent;
    }

    @Override // di5.a
    public Object invoke() {
        for (Object obj : this.f208519d.getControllers()) {
            e eVar = obj instanceof e ? (e) obj : null;
            if (eVar != null) {
                eVar.onActivityResult(this.f208520e, this.f208521f, this.f208522g);
            }
        }
        return oh5.f0.f319900a;
    }
}
