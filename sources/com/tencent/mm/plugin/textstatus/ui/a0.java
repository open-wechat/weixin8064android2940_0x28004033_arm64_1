package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class a0 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongTextView f163766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f163767e;

    public a0(LongTextView longTextView, Context context) {
        this.f163766d = longTextView;
        this.f163767e = context;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/LongTextView$mGestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$mGestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e16) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/LongTextView$mGestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.j("LongTextView", "onDoubleTap: ", null);
        if (kotlin.jvm.internal.o.b(this.f163766d.c(), Boolean.TRUE)) {
            f64.o.g(f64.o.f226133a, this.f163767e, 86L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
        }
        boolean zOnDoubleTap = super.onDoubleTap(e16);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$mGestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/LongTextView$mGestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$mGestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e16) throws JSONException {
        Boolean boolValueOf;
        kotlin.jvm.internal.o.g(e16, "e");
        com.tencent.mm.sdk.platformtools.m2.j("LongTextView", "onSingleTapUp: ", null);
        LongTextView longTextView = this.f163766d;
        p64.x1 textviewSuffixWrapper = longTextView.getTextviewSuffixWrapper();
        if (textviewSuffixWrapper != null && textviewSuffixWrapper.f325499t) {
            p64.x1 textviewSuffixWrapper2 = longTextView.getTextviewSuffixWrapper();
            if (textviewSuffixWrapper2 != null) {
                textviewSuffixWrapper2.f325499t = false;
            }
        } else {
            p64.x1 x1Var = longTextView.textviewSuffixWrapper;
            if (x1Var == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(x1Var.f325493n);
            }
            boolean zB = kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE);
            f64.o oVar = f64.o.f226133a;
            if (zB) {
                p64.x1 x1Var2 = longTextView.textviewSuffixWrapper;
                if (x1Var2 != null) {
                    if (x1Var2.f325483d <= longTextView.maxLineCount) {
                        com.tencent.mm.sdk.platformtools.m2.s("LongTextView", "textViewOnClick: can't click textview , fullTextLineCount:" + x1Var2.f325483d + "  maxLineCount:" + longTextView.maxLineCount, null);
                    } else if (longTextView.b(true)) {
                        Context context = longTextView.getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        f64.o.g(oVar, context, 82L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
                    }
                }
            } else {
                Context context2 = longTextView.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                f64.o.g(oVar, context2, 84L, null, null, 0L, 0L, 0L, 0L, null, null, 0L, 2044, null);
                longTextView.a(true);
            }
        }
        return super.onSingleTapUp(e16);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/LongTextView$mGestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/plugin/textstatus/ui/LongTextView$mGestureDetector$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
