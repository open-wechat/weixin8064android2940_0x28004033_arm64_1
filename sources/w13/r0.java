package w13;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class r0 implements GestureDetector.OnGestureListener {

    /* renamed from: d */
    public final /* synthetic */ ShuffleView f388387d;

    public r0(ShuffleView shuffleView) {
        this.f388387d = shuffleView;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        ShuffleView shuffleView = this.f388387d;
        if (shuffleView.f136450e.f388395b == 4) {
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            for (int i16 = 0; i16 < shuffleView.f136464v; i16++) {
                Rect rectF = shuffleView.f(i16);
                if (rectF != null && rectF.contains(x16, y16)) {
                    View view = (View) ((ArrayList) shuffleView.f136449d).get(i16);
                    View view2 = shuffleView.f136460r;
                    if (view2 != view && view2 != null) {
                        shuffleView.d();
                    } else if (view2 == view) {
                        m2.j("ShuffleView", "down on the select card", null);
                        return true;
                    }
                    ShuffleView.a(shuffleView, i16);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        m2.j("ShuffleView", "fling up " + f17, null);
        ShuffleView shuffleView = this.f388387d;
        if (f17 >= (-shuffleView.C)) {
            return false;
        }
        if (shuffleView.f136450e.f388395b != 4) {
            return true;
        }
        if (shuffleView.f136460r != null) {
            shuffleView.d();
        }
        if (shuffleView.f136462t == null) {
            return true;
        }
        u0 u0Var = shuffleView.f136457o;
        if (u0Var != null) {
            ((f) u0Var).b(shuffleView.f136463u, shuffleView.f136464v);
        }
        shuffleView.j(shuffleView.f136463u);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView$8", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView$8", "android/view/GestureDetector$OnGestureListener", w71.m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        if (motionEvent2.getActionMasked() == 2) {
            int x16 = (int) motionEvent2.getX();
            int y16 = (int) motionEvent2.getY();
            ShuffleView shuffleView = this.f388387d;
            if (shuffleView.f136450e.f388395b == 4) {
                if (Math.abs(f17) < shuffleView.B) {
                    int i16 = 0;
                    while (true) {
                        if (i16 >= shuffleView.f136464v) {
                            break;
                        }
                        Rect rectF = shuffleView.f(i16);
                        if (rectF != null && rectF.contains(x16, y16)) {
                            View view = (View) ((ArrayList) shuffleView.f136449d).get(i16);
                            View view2 = shuffleView.f136460r;
                            if (view2 != view && view2 != null) {
                                shuffleView.d();
                            } else if (view2 == view) {
                                m2.j("ShuffleView", "scroll on the select card", null);
                                break;
                            }
                            if (shuffleView.f136462t != view) {
                                shuffleView.e();
                                ShuffleView.a(shuffleView, i16);
                            }
                        }
                        i16++;
                    }
                }
                if (Math.abs(f16) < shuffleView.B) {
                    View view3 = shuffleView.f136462t;
                    if (view3 == null && (view3 = shuffleView.f136460r) == null) {
                        view3 = null;
                    }
                    if (view3 != null) {
                        m2.j("ShuffleView", "scroll translationY:" + view3.getTranslationY() + "," + (view3.getHeight() / 7), null);
                        if (((int) view3.getTranslationY()) <= (-view3.getHeight()) / 7) {
                            if (f17 < 0.0f && Math.abs(f17) > shuffleView.B) {
                                if (((int) f17) <= (-view3.getHeight()) / 7) {
                                    view3.setTranslationY(0.0f);
                                } else {
                                    view3.setTranslationY(view3.getTranslationY() - f17);
                                }
                                View view4 = shuffleView.f136460r;
                                if (view3 == view4) {
                                    shuffleView.f136462t = view4;
                                    shuffleView.f136463u = shuffleView.f136461s;
                                    if (shuffleView.f136454i.isStarted()) {
                                        m2.j("ShuffleView", "scroll when select view is animation", null);
                                        shuffleView.f136454i.cancel();
                                    }
                                    shuffleView.f136460r = null;
                                    shuffleView.f136461s = 0;
                                }
                            }
                        } else if (view3.getTranslationY() == 0.0f) {
                            if (f17 > 0.0f && Math.abs(f17) > shuffleView.B) {
                                if (((int) f17) >= view3.getHeight() / 7) {
                                    view3.setTranslationY((-view3.getHeight()) / 7);
                                } else {
                                    view3.setTranslationY(view3.getTranslationY() - f17);
                                }
                            }
                        } else if (f17 < 0.0f) {
                            if (view3.getTranslationY() - f17 >= 0.0f) {
                                view3.setTranslationY(0.0f);
                            } else {
                                view3.setTranslationY(view3.getTranslationY() - f17);
                            }
                        } else if (((int) (view3.getTranslationY() - f17)) <= (-view3.getHeight()) / 7) {
                            view3.setTranslationY((-view3.getHeight()) / 7);
                        } else {
                            view3.setTranslationY(view3.getTranslationY() - f17);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView$8", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        ShuffleView shuffleView = this.f388387d;
        if (shuffleView.f136450e.f388395b != 4) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView$8", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (shuffleView.f136460r != null) {
            u0 u0Var = shuffleView.f136457o;
            if (u0Var != null) {
                ((f) u0Var).a(shuffleView.f136461s, shuffleView.f136464v);
            }
            shuffleView.d();
        }
        if (shuffleView.f136462t != null) {
            u0 u0Var2 = shuffleView.f136457o;
            if (u0Var2 != null) {
                ((f) u0Var2).b(shuffleView.f136463u, shuffleView.f136464v);
            }
            shuffleView.j(shuffleView.f136463u);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/luckymoney/f2f/ui/ShuffleView$8", "android/view/GestureDetector$OnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
        return true;
    }
}
