package n14;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.tencent.mm.plugin.sport.ui.SportChartView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import w71.m;

/* loaded from: classes12.dex */
public class c extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: d */
    public long f308219d;

    /* renamed from: e */
    public final /* synthetic */ SportChartView f308220e;

    public c(SportChartView sportChartView) {
        this.f308220e = sportChartView;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
    public boolean onContextClick(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sport/ui/SportChartView$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnContextClick = super.onContextClick(motionEvent);
        ie0.a.i(zOnContextClick, this, "com/tencent/mm/plugin/sport/ui/SportChartView$1", "android/view/GestureDetector$SimpleOnGestureListener", "onContextClick", "(Landroid/view/MotionEvent;)Z");
        return zOnContextClick;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sport/ui/SportChartView$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z", this, array);
        boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
        ie0.a.i(zOnDoubleTap, this, "com/tencent/mm/plugin/sport/ui/SportChartView$1", "android/view/GestureDetector$SimpleOnGestureListener", "onDoubleTap", "(Landroid/view/MotionEvent;)Z");
        return zOnDoubleTap;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sport/ui/SportChartView$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V", this, array);
        super.onLongPress(motionEvent);
        ie0.a.h(this, "com/tencent/mm/plugin/sport/ui/SportChartView$1", "android/view/GestureDetector$SimpleOnGestureListener", m.NAME, "(Landroid/view/MotionEvent;)V");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f16, float f17) {
        m2.j("MicroMsg.Sport.SportChartView", "onScroll %.2f", Float.valueOf(f16));
        if (System.currentTimeMillis() - this.f308219d >= 500) {
            SportChartView sportChartView = this.f308220e;
            if (sportChartView.f161969y0) {
                this.f308219d = System.currentTimeMillis();
                if (f16 > 0.0f) {
                    int i16 = sportChartView.M + 1;
                    sportChartView.M = i16;
                    int i17 = sportChartView.N;
                    if (i16 > i17) {
                        sportChartView.M = i17;
                    }
                    SportChartView.a(sportChartView, false);
                    sportChartView.invalidate();
                    return true;
                }
                if (f16 < 0.0f) {
                    int i18 = sportChartView.M - 1;
                    sportChartView.M = i18;
                    if (i18 < 1) {
                        sportChartView.M = 1;
                    }
                    SportChartView.a(sportChartView, false);
                    sportChartView.invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sport/ui/SportChartView$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", this, array);
        float x16 = motionEvent.getX();
        float y16 = motionEvent.getY();
        SportChartView sportChartView = this.f308220e;
        sportChartView.f161951i = Integer.MAX_VALUE;
        if (sportChartView.R.length > 0) {
            int i16 = 0;
            while (true) {
                e[] eVarArr = sportChartView.R;
                if (i16 < eVarArr.length) {
                    if (i16 != 0) {
                        if (i16 > 0 && i16 < eVarArr.length - 1) {
                            float f16 = eVarArr[i16].f308226c;
                            float f17 = sportChartView.K / 2;
                            if (x16 < f17 + f16 && x16 > f16 - f17) {
                                sportChartView.f161951i = i16;
                                sportChartView.invalidate();
                                break;
                            }
                            i16++;
                        } else {
                            if (i16 != eVarArr.length - 1) {
                                sportChartView.f161951i = Integer.MAX_VALUE;
                                break;
                            }
                            if (x16 < sportChartView.f161953m && x16 > eVarArr[i16].f308226c - (sportChartView.K / 2)) {
                                sportChartView.f161951i = i16;
                                sportChartView.invalidate();
                                break;
                            }
                            i16++;
                        }
                    } else {
                        if (x16 < eVarArr[i16].f308226c + (sportChartView.K / 2) && x16 > 0.0f) {
                            sportChartView.f161951i = i16;
                            sportChartView.invalidate();
                            break;
                        }
                        i16++;
                    }
                } else {
                    break;
                }
            }
        }
        sportChartView.f161951i = sportChartView.f161951i;
        int i17 = 0;
        while (true) {
            int i18 = sportChartView.Q;
            if (i17 >= i18) {
                sportChartView.f161967x0 = false;
                m2.j("MicroMsg.Sport.SportChartView", "onSingleTapUp %s %s %d", Float.valueOf(x16), Float.valueOf(y16), Integer.valueOf(sportChartView.f161951i));
                sportChartView.invalidate();
                ie0.a.i(true, this, "com/tencent/mm/plugin/sport/ui/SportChartView$1", "android/view/GestureDetector$SimpleOnGestureListener", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z");
                return true;
            }
            if (i17 == i18 - 1) {
                sportChartView.R[i17].f308228e = true;
            } else {
                sportChartView.R[i17].f308228e = false;
            }
            i17++;
        }
    }
}
