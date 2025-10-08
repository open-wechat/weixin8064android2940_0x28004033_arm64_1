package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.widget.OverScroller;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes7.dex */
public class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f180324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f180325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChattingScrollLayout f180326f;

    public x4(ChattingScrollLayout chattingScrollLayout, int i16, boolean z16) {
        this.f180326f = chattingScrollLayout;
        this.f180324d = i16;
        this.f180325e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        cy4.m mVar;
        cy4.m mVar2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingScrollLayout", "scrollContentTo: in runnable", null);
        ChattingScrollLayout chattingScrollLayout = this.f180326f;
        chattingScrollLayout.f179813e = null;
        int i16 = chattingScrollLayout.f179815g;
        int i17 = chattingScrollLayout.f179814f;
        int i18 = i16 - i17;
        int i19 = this.f180324d == 0 ? TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE : 175;
        OverScroller overScroller = chattingScrollLayout.f179812d;
        if (!this.f180325e) {
            i19 = 0;
        }
        overScroller.startScroll(0, i17, 0, i18, i19);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.k(chattingScrollLayout);
        int i26 = chattingScrollLayout.f179815g;
        chattingScrollLayout.getClass();
        Iterator it = new ArrayList(chattingScrollLayout.f179824s).iterator();
        while (it.hasNext()) {
            cy4.y yVar = ((cy4.u) ((z4) it.next())).f206899a;
            if (i26 > 0) {
                WeakReference weakReference = yVar.A;
                if (weakReference != null && (mVar = (cy4.m) weakReference.get()) != null && !mVar.f206889v && !mVar.f206888u) {
                    Animator animator = mVar.A;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(mVar.getLayoutParams().height, mVar.f206878h);
                    valueAnimatorOfInt.setInterpolator(mVar.f206891x);
                    valueAnimatorOfInt.addUpdateListener(new cy4.x(mVar.f206893z));
                    valueAnimatorOfInt.addListener(new cy4.j(mVar));
                    ValueAnimator duration = valueAnimatorOfInt.setDuration(200L);
                    kotlin.jvm.internal.o.f(duration, "setDuration(...)");
                    duration.start();
                    mVar.A = duration;
                }
            } else {
                WeakReference weakReference2 = yVar.A;
                if (weakReference2 != null && (mVar2 = (cy4.m) weakReference2.get()) != null && mVar2.f206889v && !mVar2.f206888u) {
                    Animator animator2 = mVar2.A;
                    if (animator2 != null) {
                        animator2.cancel();
                    }
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(mVar2.getLayoutParams().height, mVar2.f206879i);
                    valueAnimatorOfInt2.setInterpolator(mVar2.f206891x);
                    valueAnimatorOfInt2.addListener(new cy4.g(new kotlin.jvm.internal.h0(), mVar2));
                    valueAnimatorOfInt2.addUpdateListener(new cy4.i(mVar2));
                    ValueAnimator duration2 = valueAnimatorOfInt2.setDuration(200L);
                    kotlin.jvm.internal.o.f(duration2, "setDuration(...)");
                    duration2.start();
                    mVar2.A = duration2;
                }
            }
        }
    }
}
