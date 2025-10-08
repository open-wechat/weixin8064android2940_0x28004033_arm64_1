package h72;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import y62.to;

/* loaded from: classes3.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f259631e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f259632f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(LiveRoomControllerStore liveRoomControllerStore, n1 n1Var, boolean z16) {
        super(0);
        this.f259630d = liveRoomControllerStore;
        this.f259631e = n1Var;
        this.f259632f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259630d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            a aVar = obj2 instanceof a ? (a) obj2 : null;
            if (aVar != null) {
                to toVar = (to) aVar;
                StringBuilder sb6 = new StringBuilder("onFollowChanged isFollow:");
                boolean z16 = this.f259632f;
                sb6.append(z16);
                m2.j(toVar.f431830m, sb6.toString(), null);
                if (z16) {
                    toVar.O3();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
