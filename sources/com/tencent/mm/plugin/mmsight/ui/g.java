package com.tencent.mm.plugin.mmsight.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMMSightRecordButton f140535d;

    public g(ImproveMMSightRecordButton improveMMSightRecordButton) {
        this.f140535d = improveMMSightRecordButton;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("playReverseAni record ani >> ani end ");
        ImproveMMSightRecordButton improveMMSightRecordButton = this.f140535d;
        sb6.append(improveMMSightRecordButton.f140359u);
        sb6.append(", ");
        sb6.append(improveMMSightRecordButton.f140344J);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", sb6.toString(), null);
        if (!improveMMSightRecordButton.f140344J) {
            improveMMSightRecordButton.f140359u = false;
            return;
        }
        if (improveMMSightRecordButton.f140359u) {
            r rVar = improveMMSightRecordButton.f140352n;
            if (rVar != null) {
                ((ki3.w2) rVar).a();
            }
            improveMMSightRecordButton.f140359u = false;
            return;
        }
        int i16 = improveMMSightRecordButton.K;
        if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "tap to auto record", null);
            ImproveMMSightRecordButton.a(improveMMSightRecordButton, true);
            return;
        }
        if (i16 != 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "tap to take picture", null);
            u3 u3Var = improveMMSightRecordButton.f140354p;
            if (u3Var != null) {
                ((ki3.v2) u3Var).a();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "tap to delay record RECORD_MODE_DELAY_WAITING", null);
        improveMMSightRecordButton.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "changeToRecordDelayRunning", null);
        improveMMSightRecordButton.K = 4;
        View view = improveMMSightRecordButton.f140350i;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "changeToRecordDelayRunning", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "changeToRecordDelayRunning", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = improveMMSightRecordButton.f140349h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view2 = improveMMSightRecordButton.f140345d;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "changeToRecordDelayRunning", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/mmsight/ui/ImproveMMSightRecordButton", "changeToRecordDelayRunning", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c cVar = improveMMSightRecordButton.f140355q;
        if (cVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordButtonPlugin", "countDownStart", null);
            ui3.z.p(((ki3.y2) cVar).f290323a.f290335e, ui3.y.E2, null, 2, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightRecordButton", "playReverseAni record ani >> ani start", null);
        int i16 = ImproveMMSightRecordButton.L;
        this.f140535d.e();
    }
}
