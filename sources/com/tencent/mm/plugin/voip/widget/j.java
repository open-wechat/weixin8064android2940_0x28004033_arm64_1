package com.tencent.mm.plugin.voip.widget;

import android.animation.Animator;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class j implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f167116d;

    public j(e eVar) {
        this.f167116d = eVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        e eVar = this.f167116d;
        eVar.m();
        m2.j("MicroMsg.Voip.NewVideoTalkingSmallView", "onRemoteReady", null);
        eVar.n();
        eVar.o();
        VoIPRenderTextureView voIPRenderTextureView = eVar.f167095i;
        voIPRenderTextureView.b();
        voIPRenderTextureView.setAlpha(1.0f);
        eVar.f167094h.setAlpha(1.0f);
        eVar.f();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
