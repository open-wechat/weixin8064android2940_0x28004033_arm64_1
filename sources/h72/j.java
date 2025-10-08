package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f259650e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f259651f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(LiveRoomControllerStore liveRoomControllerStore, String str, JSONObject jSONObject) {
        super(0);
        this.f259649d = liveRoomControllerStore;
        this.f259650e = str;
        this.f259651f = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259649d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof c) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            c cVar = obj2 instanceof c ? (c) obj2 : null;
            if (cVar != null) {
                cVar.I(this.f259650e, this.f259651f);
            }
        }
        return oh5.f0.f319900a;
    }
}
