package d72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f208516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f208517f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LiveRoomControllerStore liveRoomControllerStore, boolean z16, int i16) {
        super(0);
        this.f208515d = liveRoomControllerStore;
        this.f208516e = z16;
        this.f208517f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        for (Object obj : this.f208515d.getControllers()) {
            e eVar = obj instanceof e ? (e) obj : null;
            if (eVar != null) {
                eVar.L1(this.f208516e, this.f208517f);
            }
        }
        return oh5.f0.f319900a;
    }
}
