package com.tencent.mm.plugin.fav.ui;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class b4 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FavPostVoiceUI f94950d;

    public b4(FavPostVoiceUI favPostVoiceUI) {
        this.f94950d = favPostVoiceUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FavPostVoiceUI favPostVoiceUI = this.f94950d;
        if (view != favPostVoiceUI.f94829f) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        int rawY = (int) motionEvent.getRawY();
        int[] iArr = new int[2];
        favPostVoiceUI.f94841u = favPostVoiceUI.getResources().getDisplayMetrics().heightPixels;
        favPostVoiceUI.f94829f.getLocationOnScreen(iArr);
        int i16 = iArr[1];
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (rawY > favPostVoiceUI.f94841u - com.tencent.mm.sdk.platformtools.j.d(favPostVoiceUI, 60.0f) || rawY >= i16) {
                        View view2 = favPostVoiceUI.f94839s;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        View view3 = favPostVoiceUI.f94840t;
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    } else {
                        View view4 = favPostVoiceUI.f94839s;
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        View view5 = favPostVoiceUI.f94840t;
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(0);
                        Collections.reverse(arrayList5);
                        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                } else if (action == 3) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavPostVoiceUI", "action cancel", null);
                    FavPostVoiceUI.F6(favPostVoiceUI);
                }
            } else {
                if (!favPostVoiceUI.f94830g) {
                    ie0.a.i(false, this, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return false;
                }
                if (favPostVoiceUI.f94840t.getVisibility() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavPostVoiceUI", "action up -> cancel", null);
                    FavPostVoiceUI.F6(favPostVoiceUI);
                } else if (!favPostVoiceUI.f94833m) {
                    favPostVoiceUI.G6();
                }
            }
        } else if (!favPostVoiceUI.f94830g) {
            favPostVoiceUI.f94830g = true;
            favPostVoiceUI.f94829f.setKeepScreenOn(true);
            favPostVoiceUI.f94829f.setBackgroundResource(R.drawable.awn);
            favPostVoiceUI.f94829f.setText(R.string.ccf);
            favPostVoiceUI.f94833m = false;
            ((ht.q0) ((jt.y0) bv4.n0.c(jt.y0.class))).getClass();
            wk.y0 y0Var = new wk.y0();
            y0Var.f392716d = new a4(favPostVoiceUI);
            favPostVoiceUI.f94844x = y0Var;
            if (y0Var.a(favPostVoiceUI.f94845y, 3600010)) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                favPostVoiceUI.f94831h = SystemClock.elapsedRealtime();
                favPostVoiceUI.B.c(200L, 200L);
                favPostVoiceUI.f94838r.setVisibility(0);
                favPostVoiceUI.f94846z.c(100L, 100L);
                favPostVoiceUI.f94842v.setText(R.string.cbk);
            } else {
                favPostVoiceUI.f94831h = 0L;
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
