package com.tencent.mm.ui.chatting.viewitems;

import android.animation.ValueAnimator;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class fq implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ae1.a f191054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SpannableStringBuilder f191055e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f191056f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f191057g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f191058h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f191059i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ChattingItemTranslate f191060m;

    public fq(ChattingItemTranslate chattingItemTranslate, ae1.a aVar, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence, int i16, int i17, long j16) {
        this.f191060m = chattingItemTranslate;
        this.f191054d = aVar;
        this.f191055e = spannableStringBuilder;
        this.f191056f = charSequence;
        this.f191057g = i16;
        this.f191058h = i17;
        this.f191059i = j16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) throws Exception {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(this.f191054d.a(((Float) valueAnimator.getAnimatedValue("ratio")).floatValue()));
        SpannableStringBuilder spannableStringBuilder = this.f191055e;
        spannableStringBuilder.clear();
        CharSequence charSequence = this.f191056f;
        int i16 = this.f191057g;
        spannableStringBuilder.append(charSequence.subSequence(0, i16)).setSpan(foregroundColorSpan, this.f191058h, i16, 33);
        ChattingItemTranslate chattingItemTranslate = this.f191060m;
        chattingItemTranslate.f190446e.c(spannableStringBuilder, TextView.BufferType.SPANNABLE, null);
        if (((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) ((nx4.c) chattingItemTranslate.f190453o.get()).f315255c.a(hx4.y1.class))).k0(this.f191059i)) {
            ChattingItemTranslate.a(chattingItemTranslate);
        }
    }
}
