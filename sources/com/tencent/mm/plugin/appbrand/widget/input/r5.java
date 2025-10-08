package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.i8;
import com.tencent.mm.plugin.appbrand.widget.base.AppBrandViewMotionCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class r5 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ o f86381d;

    /* renamed from: e */
    public final /* synthetic */ h5 f86382e;

    public r5(s5 s5Var, o oVar, h5 h5Var) {
        this.f86381d = oVar;
        this.f86382e = h5Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zDispatchTransformedTouchEvent;
        i8 i8Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/NativeWidgetContainerWithInputDuplicateTouch$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() != 0) {
            w71.s.b(this.f86381d, motionEvent);
        }
        h5 h5Var = this.f86382e;
        o oVar = h5Var.f86217a;
        sd1.g duplicateDispatch = oVar.getDuplicateDispatch();
        ViewGroup viewGroup = duplicateDispatch.f354818a;
        if (viewGroup.onFilterTouchEventForSecurity(motionEvent)) {
            int actionMasked = motionEvent.getActionMasked();
            LinkedList linkedList = duplicateDispatch.f354819b;
            Iterator bVar = actionMasked == 0 ? new sd1.b(viewGroup) : linkedList.iterator();
            duplicateDispatch.f354820c = motionEvent.getActionMasked() == 0 ? new sd1.f(motionEvent.getDownTime(), motionEvent.getEventTime(), null) : null;
            zDispatchTransformedTouchEvent = false;
            while (bVar.hasNext()) {
                View view2 = (View) bVar.next();
                int actionIndex = motionEvent.getActionIndex();
                int pointerId = viewGroup.isMotionEventSplittingEnabled() ? 1 << motionEvent.getPointerId(actionIndex) : -1;
                float x16 = motionEvent.getX(actionIndex);
                float y16 = motionEvent.getY(actionIndex);
                if (motionEvent.getActionMasked() != 0) {
                    zDispatchTransformedTouchEvent |= AppBrandViewMotionCompat.dispatchTransformedTouchEvent(viewGroup, motionEvent, false, view2, pointerId);
                } else if (AppBrandViewMotionCompat.a(view2) && AppBrandViewMotionCompat.b(viewGroup, x16, y16, view2, null) && AppBrandViewMotionCompat.d(view2) && AppBrandViewMotionCompat.dispatchTransformedTouchEvent(viewGroup, motionEvent, false, view2, pointerId)) {
                    linkedList.addLast(view2);
                    zDispatchTransformedTouchEvent |= true;
                }
            }
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 1 || actionMasked2 == 3) {
                linkedList.clear();
            }
        } else {
            zDispatchTransformedTouchEvent = false;
        }
        sd1.a.c("MicroMsg.AppBrand.InputTouchDuplicateDispatcher", "[textscroll] handled | " + zDispatchTransformedTouchEvent, motionEvent);
        int actionMasked3 = motionEvent.getActionMasked();
        g5 g5Var = h5Var.f86221e;
        if (2 == actionMasked3) {
            if (zDispatchTransformedTouchEvent && !h5Var.f86218b && (i8Var = (i8) g5Var.a(oVar)) != null) {
                h5Var.f86219c = !i8Var.f81617h;
                i8Var.setPullDownEnabled(false);
                i8Var.requestDisallowInterceptTouchEvent(true);
                h5Var.f86218b = true;
            }
            if (zDispatchTransformedTouchEvent) {
                h5Var.f86220d = true;
            } else if (h5Var.f86220d) {
                h5Var.f86220d = false;
            }
        }
        int actionMasked4 = motionEvent.getActionMasked();
        if (actionMasked4 == 0) {
            zDispatchTransformedTouchEvent = false;
        } else if (actionMasked4 == 1 || actionMasked4 == 3) {
            if (h5Var.f86218b) {
                i8 i8Var2 = (i8) g5Var.a(oVar);
                if (i8Var2 != null) {
                    i8Var2.setPullDownEnabled(h5Var.f86219c);
                }
                h5Var.f86218b = false;
            }
            zDispatchTransformedTouchEvent = false;
        }
        if (zDispatchTransformedTouchEvent) {
            ie0.a.i(true, this, "com/tencent/mm/plugin/appbrand/widget/input/NativeWidgetContainerWithInputDuplicateTouch$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return true;
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/appbrand/widget/input/NativeWidgetContainerWithInputDuplicateTouch$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
