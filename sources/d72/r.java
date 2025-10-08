package d72;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f208541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208542e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Bundle bundle, LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f208541d = bundle;
        this.f208542e = liveRoomControllerStore;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundle = this.f208541d;
        if (bundle != null) {
            bundle.getInt("EVT_PARAM1");
        }
        if (bundle != null) {
            bundle.getInt("EVT_PARAM2");
        }
        HashSet<LiveRoomController> controllers = this.f208542e.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof d) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            if (obj2 instanceof d) {
            }
        }
        return oh5.f0.f319900a;
    }
}
