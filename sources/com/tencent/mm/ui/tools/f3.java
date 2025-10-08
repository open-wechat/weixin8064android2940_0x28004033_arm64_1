package com.tencent.mm.ui.tools;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.webview.ui.tools.media.MPVideoPlayFullScreenView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class f3 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f197116d;

    public f3(n3 n3Var) {
        this.f197116d = n3Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ImagePreviewAnimation$9", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/ui/tools/ImagePreviewAnimation$9", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ImagePreviewAnimation$9", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/ui/tools/ImagePreviewAnimation$9", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        rn0.g1 g1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ImagePreviewAnimation$9", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        n3 n3Var = this.f197116d;
        n3Var.E = true;
        k3 k3Var = n3Var.G;
        if (k3Var != null) {
            MPVideoPlayFullScreenView mPVideoPlayFullScreenView = ((com.tencent.mm.plugin.webview.ui.tools.media.v) k3Var).f175766a;
            if (!mPVideoPlayFullScreenView.getForbidForward() && (g1Var = mPVideoPlayFullScreenView.f175666x) != null) {
                com.tencent.mm.plugin.webview.ui.tools.media.v0 v0Var = com.tencent.mm.plugin.webview.ui.tools.media.v0.f175767a;
                Context context = mPVideoPlayFullScreenView.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                v0Var.a(context, g1Var, 3);
            }
        }
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/ui/tools/ImagePreviewAnimation$9", "android/view/GestureDetector$SimpleOnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/ImagePreviewAnimation$9", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        m3 m3Var = this.f197116d.H;
        if (m3Var != null) {
            MPVideoPlayFullScreenView mPVideoPlayFullScreenView = ((com.tencent.mm.plugin.webview.ui.tools.media.w) m3Var).f175768a;
            if (mPVideoPlayFullScreenView.f175650f.getVisibility() == 0) {
                mPVideoPlayFullScreenView.p();
            } else {
                MPVideoPlayFullScreenView.c(mPVideoPlayFullScreenView);
            }
        }
        boolean zOnSingleTapUp = super.onSingleTapUp(motionEvent);
        ie0.a.i(zOnSingleTapUp, this, "com/tencent/mm/ui/tools/ImagePreviewAnimation$9", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return zOnSingleTapUp;
    }
}
