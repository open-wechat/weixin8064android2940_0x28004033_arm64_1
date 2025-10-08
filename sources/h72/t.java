package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import y62.y2;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259665d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f259666e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f259667f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(LiveRoomControllerStore liveRoomControllerStore, Object obj, int i16) {
        super(0);
        this.f259665d = liveRoomControllerStore;
        this.f259666e = obj;
        this.f259667f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259665d.getControllers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : controllers) {
            if (((LiveRoomController) obj) instanceof q) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (LiveRoomController) it.next();
            q qVar = obj2 instanceof q ? (q) obj2 : null;
            if (qVar != null) {
                y2 y2Var = (y2) qVar;
                Object panelClass = this.f259666e;
                kotlin.jvm.internal.o.g(panelClass, "panelClass");
                if (y2Var.P3(panelClass)) {
                    int i16 = this.f259667f;
                    y2Var.f432209p = i16;
                    m2.j("FinderLiveRenderController", "notifyPanelHeightChange panelClass: " + panelClass + " contentHeight: " + i16, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
