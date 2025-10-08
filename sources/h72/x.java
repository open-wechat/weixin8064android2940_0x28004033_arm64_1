package h72;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f259672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f259673f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(LiveRoomControllerStore liveRoomControllerStore, int i16, Bundle bundle) {
        super(0);
        this.f259671d = liveRoomControllerStore;
        this.f259672e = i16;
        this.f259673f = bundle;
    }

    @Override // di5.a
    public Object invoke() {
        for (Object obj : this.f259671d.getControllers()) {
            v vVar = obj instanceof v ? (v) obj : null;
            if (vVar != null) {
                vVar.v3(this.f259672e, this.f259673f);
            }
        }
        return oh5.f0.f319900a;
    }
}
