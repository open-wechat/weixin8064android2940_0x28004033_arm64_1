package y62;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.ry;
import com.tencent.mm.plugin.finder.live.widget.xy;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ay implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ dy f430266d;

    public ay(dy dyVar) {
        this.f430266d = dyVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/VisitorDefinitionController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        dy dyVar = this.f430266d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(dyVar.f430494m, "rootView FastClick!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/VisitorDefinitionController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        dyVar.O3(2);
        ry ryVar = xy.f113660f;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (ryVar.b(context, dyVar.getStore().getLiveRoomData())) {
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            dyVar.f430498q = new xy(context2, dyVar.getStore().getLiveRoomData());
            xy xyVar = dyVar.f430498q;
            if (xyVar != null) {
                xyVar.f113664d = dyVar.N3();
            }
            xy xyVar2 = dyVar.f430498q;
            if (xyVar2 != null) {
                xyVar2.b(dyVar.I3(), 3);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/VisitorDefinitionController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
