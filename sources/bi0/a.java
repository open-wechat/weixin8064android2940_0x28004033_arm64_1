package bi0;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
import w71.m;

/* loaded from: classes13.dex */
public class a extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ c f16185d;

    public a(c cVar) {
        this.f16185d = cVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/core/postprocessor/customrender/vrrendertool/RotationControl$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/live/core/core/postprocessor/customrender/vrrendertool/RotationControl$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/core/postprocessor/customrender/vrrendertool/RotationControl$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/live/core/core/postprocessor/customrender/vrrendertool/RotationControl$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/core/postprocessor/customrender/vrrendertool/RotationControl$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/live/core/core/postprocessor/customrender/vrrendertool/RotationControl$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        c cVar = this.f16185d;
        boolean z16 = cVar.f16194g;
        if (!z16) {
            return false;
        }
        float f18 = cVar.f16200m;
        float f19 = c.f16187u;
        float f26 = f18 - ((((f16 / 1.0f) * 1.0f) / f19) * 0.2f);
        float f27 = cVar.f16201n - ((((f17 / 1.0f) * 1.0f) / f19) * 0.2f);
        if (!z16) {
            return true;
        }
        cVar.f16200m = f26;
        cVar.f16201n = f27;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/live/core/core/postprocessor/customrender/vrrendertool/RotationControl$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/live/core/core/postprocessor/customrender/vrrendertool/RotationControl$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
