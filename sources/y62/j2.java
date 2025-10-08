package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f430955d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f430956e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f430957f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f430958g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(LiveRoomControllerStore liveRoomControllerStore, int i16, int i17, String str) {
        super(0);
        this.f430955d = liveRoomControllerStore;
        this.f430956e = i16;
        this.f430957f = i17;
        this.f430958g = str;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f430955d.getControllers();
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
                w0Var.E0(this.f430956e, this.f430957f, this.f430958g);
            }
        }
        return oh5.f0.f319900a;
    }
}
