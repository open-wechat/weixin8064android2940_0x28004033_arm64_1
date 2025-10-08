package gt1;

import ah0.v;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.g6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f255730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f255731e;

    public q(s sVar, String str) {
        this.f255730d = sVar;
        this.f255731e = str;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        j jVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        WeakReference weakReference = this.f255730d.f255736f;
        if (weakReference != null && (jVar = (j) weakReference.get()) != null) {
            com.tencent.mm.ui.chatting.component.j jVar2 = (com.tencent.mm.ui.chatting.component.j) jVar;
            String frameSetName = this.f255731e;
            kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
            m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "showPopupMenu framesetname:".concat(frameSetName), null);
            Object obj = jVar2.f187557e.get(frameSetName);
            g6 g6Var = obj instanceof g6 ? (g6) obj : null;
            if (g6Var == null) {
                m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "showPopupMenu framesetname:" + frameSetName + " holder is null", null);
            } else {
                i8 currentMsgInfo = g6Var.getCurrentMsgInfo(jVar2.f186947d);
                o55.r rVar = new o55.r(jVar2.f186947d.g(), g6Var.f191071b);
                rVar.C = true;
                rVar.V = true;
                rVar.f316751y = new com.tencent.mm.ui.chatting.component.g(1, jVar2);
                rVar.f316750x = new com.tencent.mm.ui.chatting.component.i(1, frameSetName, currentMsgInfo, jVar2);
                View viewC = jVar2.f186947d.c(R.id.f40364bp0);
                if (viewC != null) {
                    v.r(viewC);
                    rVar.R = false;
                    rVar.m();
                } else {
                    m2.e("MicroMsg.AppMsgEcsKFDynamicCardComponent", "chatting list view is null", null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/ecskfcard/api/MagicEcsKFDynamicCardServiceFeatureService$setFrameSetView$1$1$gestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
