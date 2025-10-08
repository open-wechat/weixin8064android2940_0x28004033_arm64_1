package qz3;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.util.ArrayList;
import mt3.u1;

/* loaded from: classes3.dex */
public final class e implements GestureDetector.OnGestureListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f341229d;

    public e(f fVar) {
        this.f341229d = fVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e16) {
        SnsMethodCalculate.markStartTimeMs("onDown", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        kotlin.jvm.internal.o.g(e16, "e");
        Float fValueOf = Float.valueOf(e16.getRawX());
        Float fValueOf2 = Float.valueOf(e16.getRawY());
        u1.b(250, fValueOf.intValue(), fValueOf2.intValue());
        m2.j(f.a(this.f341229d), "onDown rawX:" + fValueOf + " rawY:" + fValueOf2, null);
        SnsMethodCalculate.markEndTimeMs("onDown", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        kotlin.jvm.internal.o.g(e26, "e2");
        u1.b(255, (int) f16, (int) f17);
        m2.j(f.a(this.f341229d), "onFling velocityX:" + f16 + " velocityY:" + f17, null);
        SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e16) {
        SnsMethodCalculate.markStartTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/util/ImproveDebugUtil$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        Float fValueOf = Float.valueOf(e16.getRawX());
        Float fValueOf2 = Float.valueOf(e16.getRawY());
        u1.b(254, fValueOf.intValue(), fValueOf2.intValue());
        m2.j(f.a(this.f341229d), "onLongPress rawX:" + fValueOf + " rawY:" + fValueOf2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/util/ImproveDebugUtil$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
        SnsMethodCalculate.markEndTimeMs(w71.m.NAME, "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent e26, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        kotlin.jvm.internal.o.g(e26, "e2");
        u1.b(ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR, (int) f16, (int) f17);
        m2.j(f.a(this.f341229d), "onScroll distanceX:" + f16 + " distanceY:" + f17, null);
        SnsMethodCalculate.markEndTimeMs("onScroll", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e16) {
        SnsMethodCalculate.markStartTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        kotlin.jvm.internal.o.g(e16, "e");
        Float fValueOf = Float.valueOf(e16.getRawX());
        Float fValueOf2 = Float.valueOf(e16.getRawY());
        u1.b(251, fValueOf.intValue(), fValueOf2.intValue());
        m2.j(f.a(this.f341229d), "onShowPress rawX:" + fValueOf + " rawY:" + fValueOf2, null);
        SnsMethodCalculate.markEndTimeMs("onShowPress", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e16) {
        SnsMethodCalculate.markStartTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(e16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/util/ImproveDebugUtil$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(e16, "e");
        Float fValueOf = Float.valueOf(e16.getRawX());
        Float fValueOf2 = Float.valueOf(e16.getRawY());
        u1.b(252, fValueOf.intValue(), fValueOf2.intValue());
        m2.j(f.a(this.f341229d), "onSingleTapUp rawX:" + fValueOf + " rawY:" + fValueOf2, null);
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/improve/util/ImproveDebugUtil$gestureDetector$1", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onSingleTapUp", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveDebugUtil$gestureDetector$1");
        return false;
    }
}
