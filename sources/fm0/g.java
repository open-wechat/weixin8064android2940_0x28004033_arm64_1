package fm0;

import ah0.v;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.media.camera.view.control.CameraFocusAndMeteringView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ CameraFocusAndMeteringView f231632d;

    public g(CameraFocusAndMeteringView cameraFocusAndMeteringView) {
        this.f231632d = cameraFocusAndMeteringView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        StringBuilder sb6 = new StringBuilder("onDoubleTap enable:[");
        CameraFocusAndMeteringView cameraFocusAndMeteringView = this.f231632d;
        sb6.append(cameraFocusAndMeteringView.f64891y.f4293e);
        sb6.append(']');
        m2.j("MicroMsg.Camera.CameraFocusAndMeteringView", sb6.toString(), null);
        if (System.currentTimeMillis() - cameraFocusAndMeteringView.f64874e > 1000 && cameraFocusAndMeteringView.f64891y.f4293e) {
            b bVar = cameraFocusAndMeteringView.f64873d;
            if (bVar != null) {
                CameraKitView cameraKitView = (CameraKitView) bVar;
                em0.e eVar = cameraKitView.f64870i;
                if (eVar != null) {
                    eVar.e();
                }
                cameraKitView.switchCamera();
            }
            cameraFocusAndMeteringView.f64874e = System.currentTimeMillis();
        }
        ie0.a.i(false, this, "com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) {
        o.g(e16, "e");
        m2.j("MicroMsg.Camera.CameraFocusAndMeteringView", "onSingleTapConfirmed", null);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        o.g(e16, "e");
        StringBuilder sb6 = new StringBuilder("onSingleTapUp ");
        sb6.append(e16.getX());
        sb6.append(", ");
        sb6.append(e16.getY());
        sb6.append(' ');
        CameraFocusAndMeteringView cameraFocusAndMeteringView = this.f231632d;
        sb6.append(cameraFocusAndMeteringView.f64891y.f4292d);
        m2.j("MicroMsg.Camera.CameraFocusAndMeteringView", sb6.toString(), null);
        if (!cameraFocusAndMeteringView.f64891y.f4292d) {
            m2.j("MicroMsg.Camera.CameraFocusAndMeteringView", "no to use focus on", null);
            ie0.a.i(false, this, "com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
            return false;
        }
        float x16 = e16.getX();
        float y16 = e16.getY();
        v.V(new d(cameraFocusAndMeteringView));
        if (cameraFocusAndMeteringView.f64891y.f4291c && cameraFocusAndMeteringView.f64882p == null) {
            cameraFocusAndMeteringView.f64889w = kotlinx.coroutines.l.d(cameraFocusAndMeteringView.f64888v, null, null, new f(cameraFocusAndMeteringView, x16, y16, null), 3, null);
        } else {
            i iVar = cameraFocusAndMeteringView.f64877h;
            if (iVar != null) {
                iVar.b(x16, y16, cameraFocusAndMeteringView.a());
            }
            b bVar = cameraFocusAndMeteringView.f64873d;
            if (bVar != null) {
                ((CameraKitView) bVar).m(x16, y16);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/media/camera/view/control/CameraFocusAndMeteringView$simpleGestureListener$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return false;
    }
}
