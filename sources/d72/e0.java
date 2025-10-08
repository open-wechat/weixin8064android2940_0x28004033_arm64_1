package d72;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f208513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f208514e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(LiveRoomControllerStore liveRoomControllerStore, float f16) {
        super(0);
        this.f208513d = liveRoomControllerStore;
        this.f208514e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var;
        List listB;
        for (LiveRoomController liveRoomController : this.f208513d.getControllers()) {
            b bVar = liveRoomController instanceof b ? (b) liveRoomController : null;
            if (bVar != null && (k0Var = bVar.f208505i) != null && (listB = k0Var.b()) != null) {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    View view = ((c0) it.next()).f208507a;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(this.f208514e));
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/base/VisibleEventExtension$dispatchValueAnimator$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/base/VisibleEventExtension$dispatchValueAnimator$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
