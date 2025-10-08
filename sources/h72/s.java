package h72;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.live.core.view.DebugCanvasView;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import y62.y2;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f259664e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(LiveRoomControllerStore liveRoomControllerStore, Object obj) {
        super(0);
        this.f259663d = liveRoomControllerStore;
        this.f259664e = obj;
    }

    @Override // di5.a
    public Object invoke() {
        DebugCanvasView debugCanvasView;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        HashSet<LiveRoomController> controllers = this.f259663d.getControllers();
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
                Object panelClass = this.f259664e;
                kotlin.jvm.internal.o.g(panelClass, "panelClass");
                if (y2Var.P3(panelClass)) {
                    StringBuilder sb6 = new StringBuilder("onPanelClose panelClass: ");
                    sb6.append(panelClass);
                    sb6.append(" captureJob: ");
                    q2 q2Var = y2Var.f432210q;
                    sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
                    m2.j("FinderLiveRenderController", sb6.toString(), null);
                    q2 q2Var2 = y2Var.f432210q;
                    if (q2Var2 != null) {
                        o2.a(q2Var2, null, 1, null);
                    }
                    View viewO3 = y2Var.O3();
                    if (viewO3 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewO3.animate();
                        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(240L)) != null) {
                            duration.start();
                        }
                        LiveVideoView liveVideoView = viewO3 instanceof LiveVideoView ? (LiveVideoView) viewO3 : null;
                        if (liveVideoView != null && (debugCanvasView = liveVideoView.getDebugCanvasView()) != null) {
                            debugCanvasView.setRectList(null);
                        }
                    }
                    y2Var.f432208o = 0.0f;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
