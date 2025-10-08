package b13;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.location.ui.impl.TrackPoint;
import com.tencent.mm.plugin.location_soso.ViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class u0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f11063d;

    public u0(a1 a1Var) {
        this.f11063d = a1Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/TrackPointViewMgrImpl$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        a1 a1Var = this.f11063d;
        if (action != 0) {
            boolean z16 = true;
            if (action != 1) {
                if (action == 2 && (Math.abs(motionEvent.getX() - a1Var.f10971o) > 10.0f || Math.abs(motionEvent.getY() - a1Var.f10972p) > 10.0f)) {
                    a1Var.f10973q = true;
                }
            } else if (!a1Var.f10973q && System.currentTimeMillis() - a1Var.f10974r < 200) {
                if (a1Var.f10965i) {
                    a1Var.d(false);
                }
                Collection childs = a1Var.f10968l.getChilds();
                Iterator it = childs.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    }
                    Object next = it.next();
                    if (next instanceof TrackPoint) {
                        if (((TrackPoint) next).f136043e.getVisibility() == 0) {
                            break;
                        }
                    }
                }
                for (Object obj : childs) {
                    if (obj instanceof TrackPoint) {
                        if (z16) {
                            ((TrackPoint) obj).a();
                        } else {
                            TrackPoint trackPoint = (TrackPoint) obj;
                            trackPoint.f136043e.setVisibility(0);
                            ViewManager viewManager = trackPoint.f136051p;
                            if (viewManager != null) {
                                viewManager.toggleViewVisible(trackPoint.f136043e);
                            }
                        }
                    }
                }
            }
        } else {
            a1Var.f10971o = motionEvent.getX();
            a1Var.f10972p = motionEvent.getY();
            a1Var.f10974r = System.currentTimeMillis();
            a1Var.f10973q = false;
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/location/ui/TrackPointViewMgrImpl$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
