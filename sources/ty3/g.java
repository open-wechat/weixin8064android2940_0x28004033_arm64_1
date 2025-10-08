package ty3;

import android.content.Intent;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.component.UIComponent;
import dl.he;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g extends UIComponent implements View.OnTouchListener {

    /* renamed from: d */
    public final VelocityTracker f368145d;

    /* renamed from: e */
    public View f368146e;

    /* renamed from: f */
    public View f368147f;

    /* renamed from: g */
    public FlexibleVideoView f368148g;

    /* renamed from: h */
    public nz3.p f368149h;

    /* renamed from: i */
    public float f368150i;

    /* renamed from: m */
    public boolean f368151m;

    /* renamed from: n */
    public boolean f368152n;

    /* renamed from: o */
    public boolean f368153o;

    /* renamed from: p */
    public int f368154p;

    /* renamed from: q */
    public int f368155q;

    /* renamed from: r */
    public boolean f368156r;

    /* renamed from: s */
    public boolean f368157s;

    /* renamed from: t */
    public final GestureDetector f368158t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        kotlin.jvm.internal.o.f(velocityTrackerObtain, "obtain(...)");
        this.f368145d = velocityTrackerObtain;
        this.f368150i = 1.0f;
        this.f368158t = new GestureDetector(getContext(), new a(this));
    }

    public static void B3(g gVar, boolean z16, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("finishImpl$default", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        gVar.getClass();
        SnsMethodCalculate.markStartTimeMs("finishImpl", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        gVar.C3(2);
        gVar.getActivity().setResult(-1, new Intent());
        gVar.getActivity().finish();
        if (z16) {
            gVar.getActivity().overridePendingTransition(0, 0);
        }
        SnsMethodCalculate.markEndTimeMs("finishImpl", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        SnsMethodCalculate.markEndTimeMs("finishImpl$default", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
    }

    public final void C3(int i16) {
        SnsMethodCalculate.markStartTimeMs("publishExitStatus", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        GalleryPhotoInfoEvent galleryPhotoInfoEvent = new GalleryPhotoInfoEvent();
        int intExtra = getIntent().getIntExtra("sns_position", 0);
        he heVar = galleryPhotoInfoEvent.f51700g;
        heVar.f213026a = intExtra;
        heVar.f213030e = i16;
        nz3.p pVar = this.f368149h;
        heVar.f213029d = pVar != null ? pVar.c1() : null;
        galleryPhotoInfoEvent.e();
        SnsMethodCalculate.markEndTimeMs("publishExitStatus", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D3() {
        /*
            Method dump skipped, instructions count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ty3.g.D3():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        SnsMethodCalculate.markStartTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        D3();
        SnsMethodCalculate.markEndTimeMs("onBackPressed", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00e9  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ty3.g.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        this.f368145d.recycle();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(event, "event");
        GestureDetector gestureDetector = this.f368158t;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(event);
        Collections.reverse(arrayList2);
        ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0)), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        VelocityTracker velocityTracker = this.f368145d;
        velocityTracker.addMovement(event);
        int action = event.getAction() & 255;
        if (action == 1) {
            velocityTracker.clear();
            if (this.f368152n) {
                view.setPivotX(view.getWidth() / 2);
                view.setPivotY(view.getHeight() / 2);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                View view2 = this.f368147f;
                if (view2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList3.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view2.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
                this.f368150i = 1.0f;
                this.f368151m = false;
                this.f368153o = false;
                View view3 = this.f368146e;
                if (view3 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
                return true;
            }
            if (this.f368151m && !this.f368153o) {
                D3();
                ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
                return true;
            }
            this.f368153o = false;
            view.setLongClickable(true);
        } else if (action == 2) {
            velocityTracker.computeCurrentVelocity(1000);
            int xVelocity = (int) velocityTracker.getXVelocity();
            int yVelocity = (int) velocityTracker.getYVelocity();
            float translationX = view.getTranslationX();
            float translationY = view.getTranslationY();
            this.f368154p = (int) translationX;
            this.f368155q = (int) translationY;
            if ((Math.abs(translationX) > 250.0f || Math.abs(yVelocity) <= Math.abs(xVelocity) || yVelocity <= 0 || this.f368153o) && !this.f368151m) {
                this.f368151m = false;
            } else {
                float height = 1 - (translationY / view.getHeight());
                float f16 = height <= 1.0f ? height : 1.0f;
                if (((yVelocity > 0 && f16 < this.f368150i) || yVelocity < 0) && f16 >= 0.5d) {
                    this.f368150i = f16;
                    view.setPivotX(view.getWidth() / 2);
                    view.setPivotY(view.getHeight() / 2);
                    view.setScaleX(f16);
                    view.setScaleY(f16);
                    view.setTranslationY(translationY);
                    View view4 = this.f368147f;
                    if (view4 != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ThreadLocal threadLocal3 = je0.c.f279565a;
                        arrayList5.add(Float.valueOf(f16));
                        Collections.reverse(arrayList5);
                        ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        view4.setAlpha(((Float) arrayList5.get(0)).floatValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    }
                    View view5 = this.f368146e;
                    if (view5 != null) {
                        ArrayList arrayList6 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList6.add(4);
                        Collections.reverse(arrayList6);
                        ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList6.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (!this.f368156r) {
                        this.f368156r = true;
                        C3(1);
                    }
                }
                this.f368151m = true;
            }
            if (translationY > 200.0f) {
                this.f368152n = false;
            } else if (translationY > 10.0f) {
                this.f368152n = true;
            }
            if (translationY > 50.0f) {
                view.setLongClickable(false);
            }
            boolean z16 = this.f368151m;
            ie0.a.i(z16, this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
            return z16;
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        return false;
    }
}
