package com.tencent.mm.ui.chatting.viewitems;

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class gq implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f191133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SpannableStringBuilder f191134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f191135f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f191136g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f191137h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ChattingItemTranslate f191138i;

    public gq(ChattingItemTranslate chattingItemTranslate, long j16, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence, int i16, int i17) {
        this.f191138i = chattingItemTranslate;
        this.f191133d = j16;
        this.f191134e = spannableStringBuilder;
        this.f191135f = charSequence;
        this.f191136g = i16;
        this.f191137h = i17;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) throws Exception {
        ChattingItemTranslate chattingItemTranslate = this.f191138i;
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(chattingItemTranslate.getResources().getColor(R.color.a0c));
        SpannableStringBuilder spannableStringBuilder = this.f191134e;
        spannableStringBuilder.clear();
        CharSequence charSequence = this.f191135f;
        int i16 = this.f191136g;
        spannableStringBuilder.append(charSequence.subSequence(0, i16)).setSpan(foregroundColorSpan, this.f191137h, i16, 33);
        chattingItemTranslate.f190446e.c(spannableStringBuilder, TextView.BufferType.SPANNABLE, null);
        if (((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) ((nx4.c) chattingItemTranslate.f190453o.get()).f315255c.a(hx4.y1.class))).k0(this.f191133d)) {
            ChattingItemTranslate.a(chattingItemTranslate);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "renderVoiceTextAppendNew onAnimationCancel!!", null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemTranslate", "renderVoiceTextAppendNew onAnimationEnd!!", null);
        ChattingItemTranslate chattingItemTranslate = this.f191138i;
        if (((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) ((nx4.c) chattingItemTranslate.f190453o.get()).f315255c.a(hx4.y1.class))).k0(this.f191133d)) {
            chattingItemTranslate.postDelayed(new Runnable() { // from class: com.tencent.mm.ui.chatting.viewitems.gq$$a
                @Override // java.lang.Runnable
                public final void run() {
                    ChattingItemTranslate.a(this.f191139d.f191138i);
                }
            }, 200L);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
