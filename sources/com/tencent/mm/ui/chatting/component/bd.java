package com.tencent.mm.ui.chatting.component;

import android.R;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class bd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f187046d;

    /* renamed from: e */
    public final /* synthetic */ long f187047e;

    /* renamed from: f */
    public final /* synthetic */ cd f187048f;

    public bd(cd cdVar, boolean z16, long j16) {
        this.f187048f = cdVar;
        this.f187046d = z16;
        this.f187047e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HistoryMsgTongueComponent", "show animation! GoBackToHistoryMsgLayout!!!", null);
        cd cdVar = this.f187048f;
        View view = cdVar.f187174e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent$6", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/component/HistoryMsgTongueComponent$6", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        cdVar.f187177h = 1;
        cdVar.v0(5, true);
        TranslateAnimation translateAnimation = new TranslateAnimation(cdVar.f187174e.getWidth(), 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setInterpolator(AnimationUtils.loadInterpolator(cdVar.f186947d.g(), R.anim.accelerate_interpolator));
        translateAnimation.setAnimationListener(new ad(this));
        cdVar.f187174e.startAnimation(translateAnimation);
    }
}
