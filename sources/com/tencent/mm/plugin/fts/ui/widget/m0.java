package com.tencent.mm.plugin.fts.ui.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public class m0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSVoiceInputLayoutImpl f129957d;

    public m0(FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl) {
        this.f129957d = fTSVoiceInputLayoutImpl;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSVoiceInputLayoutImpl$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl = this.f129957d;
        if (action != 0) {
            if (action == 1) {
                if (fTSVoiceInputLayoutImpl.f129881u) {
                    fTSVoiceInputLayoutImpl.f129881u = false;
                } else {
                    if (fTSVoiceInputLayoutImpl.f129880t) {
                        fTSVoiceInputLayoutImpl.l(true, false);
                        fTSVoiceInputLayoutImpl.f129880t = false;
                        fTSVoiceInputLayoutImpl.getClass();
                    } else {
                        fTSVoiceInputLayoutImpl.l(false, true);
                    }
                    x3.i(new k0(fTSVoiceInputLayoutImpl), 100L);
                    g0 g0Var = (g0) ((r0) fTSVoiceInputLayoutImpl.f129885d);
                    g0Var.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    j0 j0Var = g0Var.f129933c;
                    j0Var.f129946h = jCurrentTimeMillis;
                    if (j0Var.f129941c && !x8.K0(g0Var.f129931a)) {
                        j0Var.f129942d.setVisibility(8);
                    }
                }
            }
        } else if (w4.s(fTSVoiceInputLayoutImpl.getContext())) {
            fTSVoiceInputLayoutImpl.f129881u = false;
            fTSVoiceInputLayoutImpl.f129880t = false;
            boolean z16 = x8.f182599a;
            SystemClock.elapsedRealtime();
            fTSVoiceInputLayoutImpl.getClass();
            g0 g0Var2 = (g0) ((r0) fTSVoiceInputLayoutImpl.f129885d);
            g0Var2.getClass();
            g0Var2.f129933c.f129945g = System.currentTimeMillis();
            f0 f0Var = fTSVoiceInputLayoutImpl.f129879s;
            f0Var.f129927n = 6;
            f0Var.invalidateSelf();
            fTSVoiceInputLayoutImpl.l(false, false);
            fTSVoiceInputLayoutImpl.f129878r.setVisibility(8);
        } else {
            fTSVoiceInputLayoutImpl.f129881u = true;
            ((g0) fTSVoiceInputLayoutImpl.f129885d).a(12, 0, 0);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/fts/ui/widget/FTSVoiceInputLayoutImpl$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
