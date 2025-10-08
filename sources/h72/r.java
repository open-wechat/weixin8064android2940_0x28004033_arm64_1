package h72;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import y62.y2;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f259661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f259662f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LiveRoomControllerStore liveRoomControllerStore, Object obj, float f16) {
        super(0);
        this.f259660d = liveRoomControllerStore;
        this.f259661e = obj;
        this.f259662f = f16;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259660d.getControllers();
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
                Object panelObject = this.f259661e;
                kotlin.jvm.internal.o.g(panelObject, "panelObject");
                if (y2Var.P3(panelObject)) {
                    if (!(y2Var.f432208o == 0.0f)) {
                        StringBuilder sb6 = new StringBuilder("onPanelAnimChange panelObject: ");
                        sb6.append(panelObject);
                        sb6.append(" rate: ");
                        float f16 = this.f259662f;
                        sb6.append(f16);
                        sb6.append(" animTranslationY: ");
                        sb6.append(y2Var.f432208o);
                        m2.j("FinderLiveRenderController", sb6.toString(), null);
                        View viewO3 = y2Var.O3();
                        if (viewO3 != null) {
                            viewO3.setTranslationY(f16 * y2Var.f432208o);
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
