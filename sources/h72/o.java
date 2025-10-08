package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import zd2.n4;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n4 f259656e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f259657f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f259658g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f259659h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(LiveRoomControllerStore liveRoomControllerStore, n4 n4Var, boolean z16, boolean z17, boolean z18) {
        super(0);
        this.f259655d = liveRoomControllerStore;
        this.f259656e = n4Var;
        this.f259657f = z16;
        this.f259658g = z17;
        this.f259659h = z18;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259655d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof n) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            n nVar = obj2 instanceof n ? (n) obj2 : null;
            if (nVar != null) {
                nVar.j0(this.f259656e, this.f259657f, this.f259658g, this.f259659h);
            }
        }
        return oh5.f0.f319900a;
    }
}
