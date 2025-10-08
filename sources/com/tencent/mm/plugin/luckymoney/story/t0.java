package com.tencent.mm.plugin.luckymoney.story;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class t0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeStoryVideoManager f137224d;

    public t0(EnvelopeStoryVideoManager envelopeStoryVideoManager) {
        this.f137224d = envelopeStoryVideoManager;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/story/EnvelopeStoryVideoManager$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        EnvelopeStoryVideoManager envelopeStoryVideoManager = this.f137224d;
        b1 b1Var = (b1) ((HashMap) envelopeStoryVideoManager.f137119m).get(Integer.valueOf(envelopeStoryVideoManager.f137114e));
        if (motionEvent.getActionMasked() != 0 || b1Var == null) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeStoryVideoManager$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        Rect rect = new Rect();
        b1Var.f137144m.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            m2.j("MicroMsg.EnvelopeStoryVideoManager", "the videoview are under actionbar ", null);
            b1Var.f137145n.callOnClick();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/luckymoney/story/EnvelopeStoryVideoManager$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
