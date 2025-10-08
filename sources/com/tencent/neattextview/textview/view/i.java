package com.tencent.neattextview.textview.view;

import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes12.dex */
public class i implements View.OnTouchListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* renamed from: d */
    public final GestureDetector f201831d;

    /* renamed from: e */
    public final a f201832e;

    /* renamed from: f */
    public rb5.a f201833f;

    /* renamed from: g */
    public qb5.c f201834g;

    /* renamed from: h */
    public View f201835h;

    public i(Context context, a aVar, Handler handler) {
        this.f201832e = aVar;
        GestureDetector gestureDetector = new GestureDetector(context, this, handler);
        this.f201831d = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
    }

    public void a(int i16) {
        qb5.c cVar = this.f201834g;
        if (cVar != null) {
            cVar.f335421h = false;
            this.f201835h.invalidate();
            this.f201834g = null;
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        a aVar = this.f201832e;
        if (aVar.getOnDoubleClickListener() == null) {
            return false;
        }
        aVar.getOnDoubleClickListener().e(this.f201835h, motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean onDown(MotionEvent motionEvent) {
        boolean z16;
        a aVar = this.f201832e;
        if (((NeatTextView) aVar).f201801e || this.f201833f.m() == null) {
            return false;
        }
        for (qb5.c cVar : this.f201833f.m()) {
            float x16 = motionEvent.getX() - aVar.getHorizontalOffset();
            float y16 = motionEvent.getY() - aVar.getVerticalOffset();
            LinkedList linkedList = cVar.f335417d;
            if (linkedList == null) {
                z16 = false;
            } else {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    if (((RectF) it.next()).contains(x16, y16)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                this.f201834g = cVar;
                cVar.f335421h = true;
                this.f201835h.postInvalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        a(3);
        return false;
    }

    public void onLongPress(MotionEvent motionEvent) {
        a(1);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        qb5.c cVar;
        if (((NeatTextView) this.f201832e).f201801e || (cVar = this.f201834g) == null) {
            return false;
        }
        cVar.onClick(this.f201835h);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        a aVar = this.f201832e;
        if (aVar.getLayout() == null) {
            return false;
        }
        this.f201833f = aVar.getLayout();
        this.f201835h = view;
        GestureDetector gestureDetector = this.f201831d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/neattextview/textview/view/NeatViewTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        boolean zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0));
        ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/neattextview/textview/view/NeatViewTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            a(2);
        }
        return zOnTouchEvent;
    }
}
