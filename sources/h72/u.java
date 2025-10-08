package h72;

import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import wm4.k4;
import y62.v2;
import y62.y2;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f259669e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(LiveRoomControllerStore liveRoomControllerStore, Object obj) {
        super(0);
        this.f259668d = liveRoomControllerStore;
        this.f259669e = obj;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet<LiveRoomController> controllers = this.f259668d.getControllers();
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
                Object panelClass = this.f259669e;
                kotlin.jvm.internal.o.g(panelClass, "panelClass");
                if (y2Var.P3(panelClass)) {
                    m2.j("FinderLiveRenderController", "onPanelOpen panelClass: " + panelClass, null);
                    String str = y2Var.f432207n;
                    m2.j("FinderLiveRenderController", "tryInitXLab facePath: " + str + " xLabEffect: " + y2Var.f432206m, null);
                    if (y2Var.f432206m == null) {
                        if (str.length() > 0) {
                            bv4.m mVarC = n0.c(lc0.a0.class);
                            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                            lc0.u uVar = lc0.u.f297413h;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("FaceAlignmentCombined", "1");
                            linkedHashMap.put("Face3DLandmark", "0");
                            lc0.y yVarO4 = lc0.a0.O4((lc0.a0) mVarC, 1, uVar, linkedHashMap, false, 8, null);
                            y2Var.f432206m = yVarO4;
                            ((k4) yVarO4).d(str);
                        }
                    }
                    y2Var.f432210q = ld2.u.p(y2Var, null, null, new v2(panelClass, y2Var, System.currentTimeMillis(), null), 3, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
