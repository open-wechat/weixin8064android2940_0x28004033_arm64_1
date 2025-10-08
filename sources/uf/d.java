package uf;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;

/* loaded from: classes6.dex */
public final class d extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ e f372600d;

    public d(e eVar) {
        this.f372600d = eVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        e eVar = this.f372600d;
        Rect2 rect2 = eVar.f372604d;
        if (rect2 != null && motionEvent != null) {
            float f16 = rect2.getOrigin().f29312x;
            float f17 = rect2.getOrigin().f29313y;
            float f18 = rect2.getOrigin().f29312x + rect2.getSize().f29312x;
            float f19 = rect2.getOrigin().f29313y + rect2.getSize().f29313y;
            if (motionEvent.getX() > f16 && motionEvent.getY() > f17 && motionEvent.getX() < f18 && motionEvent.getY() < f19) {
                tf.e.a("MJHandleBoxGestureDetector", "onDoubleTap, origin:[" + rect2.getOrigin() + "]  size:[" + rect2.getSize() + ']');
                ((tf.c) eVar.f372603c).f364183a.getClass();
            }
        }
        return super.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        this.f372600d.getClass();
        tf.e.a("MJHandleBoxGestureDetector", "onScroll, distanceX:" + f16 + ", distanceY:" + f17 + ", touchCurRect:false");
        return super.onScroll(motionEvent, motionEvent2, f16, f17);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        e eVar = this.f372600d;
        if (eVar.f372605e) {
            eVar.f372605e = false;
            return true;
        }
        if (motionEvent != null) {
            f fVar = eVar.f372603c;
            Vec2 vec2 = new Vec2(motionEvent.getX(), motionEvent.getY());
            Vec2 vec22 = eVar.f372602b;
            Vec2 vec23 = new Vec2(vec22.f29312x, vec22.f29313y);
            tf.c cVar = (tf.c) fVar;
            cVar.getClass();
            cVar.f364183a.f364170a.onTapRenderView(vec2, new Rect2(new Vec2(0.0f, 0.0f), vec23));
        }
        return true;
    }
}
