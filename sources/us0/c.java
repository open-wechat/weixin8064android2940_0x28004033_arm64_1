package us0;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class c implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ k f375278d;

    public c(k kVar) {
        this.f375278d = kVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        motionEvent.getAction();
        k kVar = this.f375278d;
        GestureDetector gestureDetector = kVar.f375308t;
        if (gestureDetector != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(motionEvent);
            Collections.reverse(arrayList2);
            ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0)), "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        if (kVar.f375309u == null) {
            kVar.f375309u = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = kVar.f375309u;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    VelocityTracker velocityTracker2 = kVar.f375309u;
                    kotlin.jvm.internal.o.d(velocityTracker2);
                    velocityTracker2.computeCurrentVelocity(1000);
                    int xVelocity = (int) velocityTracker2.getXVelocity();
                    int yVelocity = (int) velocityTracker2.getYVelocity();
                    float translationX = kVar.D3().getTranslationX();
                    float translationY = kVar.D3().getTranslationY();
                    kVar.f375314z = (int) translationX;
                    kVar.A = (int) translationY;
                    m2.j("MicroMsg.Maas.FakeVideoAniUIC", "scaled:%s, tx:%s, ty:%s, vx:%s, vy:%s", Boolean.valueOf(kVar.f375310v), Float.valueOf(translationX), Float.valueOf(translationY), Integer.valueOf(xVelocity), Integer.valueOf(yVelocity));
                    if ((Math.abs(translationX) > 250.0f || Math.abs(yVelocity) <= Math.abs(xVelocity) || yVelocity <= 0 || kVar.f375311w) && !kVar.f375310v) {
                        kVar.f375310v = false;
                    } else {
                        float height = 1 - (translationY / kVar.C3().getHeight());
                        float f16 = height <= 1.0f ? height : 1.0f;
                        if (((yVelocity > 0 && f16 < kVar.f375313y) || yVelocity < 0) && f16 >= 0.5d) {
                            kVar.f375313y = f16;
                            kVar.D3().setPivotX(kVar.C3().getWidth() / 2);
                            kVar.D3().setPivotY(kVar.C3().getHeight() / 2);
                            kVar.D3().setScaleX(f16);
                            kVar.D3().setScaleY(f16);
                            kVar.D3().setTranslationY(translationY);
                            View viewB3 = kVar.B3();
                            ArrayList arrayList3 = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList3.add(Float.valueOf(f16));
                            Collections.reverse(arrayList3);
                            ie0.a.d(viewB3, arrayList3.toArray(), "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            viewB3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                            ie0.a.f(viewB3, "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                        }
                        kVar.f375310v = true;
                    }
                    if (translationY > 200.0f) {
                        kVar.f375312x = false;
                    } else if (translationY > 10.0f) {
                        kVar.f375312x = true;
                    }
                    if (translationY > 50.0f) {
                        kVar.D3().setOnLongClickListener(null);
                    }
                    VelocityTracker velocityTracker3 = kVar.f375309u;
                    if (velocityTracker3 != null) {
                        kotlin.jvm.internal.o.d(velocityTracker3);
                        velocityTracker3.recycle();
                        kVar.f375309u = null;
                    }
                    if (kVar.f375310v) {
                        ie0.a.i(true, this, "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return true;
                    }
                }
            } else {
                if (kVar.f375312x) {
                    kVar.D3().setPivotX(kVar.C3().getWidth() / 2);
                    kVar.D3().setPivotY(kVar.C3().getHeight() / 2);
                    kVar.D3().setScaleX(1.0f);
                    kVar.D3().setScaleY(1.0f);
                    kVar.D3().setTranslationX(0.0f);
                    kVar.D3().setTranslationY(0.0f);
                    View viewB32 = kVar.B3();
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList4.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewB32, arrayList4.toArray(), "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewB32.setAlpha(((Float) arrayList4.get(0)).floatValue());
                    ie0.a.f(viewB32, "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    kVar.f375313y = 1.0f;
                    kVar.f375310v = false;
                    kVar.f375311w = false;
                    ie0.a.i(true, this, "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return true;
                }
                if (kVar.f375310v && !kVar.f375311w) {
                    kVar.E3(false);
                    kVar.f375311w = false;
                    ie0.a.i(true, this, "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return true;
                }
                kVar.f375311w = false;
            }
        } else if (kVar.f375312x) {
            kVar.f375312x = false;
        }
        ie0.a.i(false, this, "com/tencent/mm/mj_template/sns/backgroundwork/ui/MaasFakeVideoAniUIC$onCreate$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
