package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f430792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f430793e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(LiveRoomControllerStore liveRoomControllerStore, long j16) {
        super(0);
        this.f430792d = liveRoomControllerStore;
        this.f430793e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f430792d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof ei0.w0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            ei0.w0 w0Var = obj2 instanceof ei0.w0 ? (ei0.w0) obj2 : null;
            if (w0Var != null) {
                w0Var.e(this.f430793e);
            }
        }
        return oh5.f0.f319900a;
    }
}
